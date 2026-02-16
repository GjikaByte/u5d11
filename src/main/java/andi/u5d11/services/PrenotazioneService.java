package andi.u5d11.services;

import andi.gestione_prenotazione_viaggi.entities.Dipendente;
import andi.gestione_prenotazione_viaggi.entities.Prenotazione;
import andi.gestione_prenotazione_viaggi.entities.Viaggio;
import andi.gestione_prenotazione_viaggi.exceptions.BadRequestException;
import andi.gestione_prenotazione_viaggi.exceptions.NotFoundException;
import andi.gestione_prenotazione_viaggi.payloads.PrenotazionePayload;
import andi.gestione_prenotazione_viaggi.repositories.DipendenteRepository;
import andi.gestione_prenotazione_viaggi.repositories.PrenotazioneRepository;
import andi.gestione_prenotazione_viaggi.repositories.ViaggioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class PrenotazioneService {

    private final PrenotazioneRepository prenotazioneRepository;
    private final DipendenteRepository dipendenteRepository;
    private final ViaggioRepository viaggioRepository;

    @Autowired
    public PrenotazioneService(PrenotazioneRepository prenotazioneRepository, DipendenteRepository dipendenteRepository, ViaggioRepository viaggioRepository) {
        this.prenotazioneRepository = prenotazioneRepository;
        this.dipendenteRepository = dipendenteRepository;
        this.viaggioRepository = viaggioRepository;
    }

    public Prenotazione save(PrenotazionePayload payload) {

        this.prenotazioneRepository
                .findPrenotazioneByIdViaggioAndIdDipendente(payload.getId_viaggio(),payload.getId_dipendente())
                .ifPresent(prenotazione -> {
                    throw new BadRequestException(
                            "La prenotazione per la destinazione con id " + prenotazione.getViaggio() +
                                    " per il dipendente " + prenotazione.getDipendente() + " esiste già!"
                    );
                });

        Viaggio viaggioFound = viaggioRepository
                .findById(payload.getId_viaggio())
                .orElseThrow(() -> new RuntimeException("Viaggio non trovato con id: " + payload.getId_viaggio()));

        this.prenotazioneRepository
                .findPrenotazioneByDataAndIdDipendente(viaggioFound.getDataViaggio(),payload.getId_dipendente())
                .ifPresent(prenotazione -> {
                    throw new BadRequestException(
                            "Una prenotazione in data" + viaggioFound.getDataViaggio() +
                                    " per il dipendente " + prenotazione.getDipendente() + " esiste già!"
                    );
                });
        Dipendente dipendenteFound = dipendenteRepository.
                findById(payload.getId_dipendente()).
                orElseThrow(() -> new RuntimeException("Dipendente non trovato con id: " + payload.getId_dipendente()));

        Prenotazione newPrenotazione = new Prenotazione(viaggioFound,dipendenteFound,payload.getData_richiesta(),payload.getPreferenze());
        Prenotazione savedPrenotazione = this.prenotazioneRepository.save(newPrenotazione);
        log.info("la prenotazione con destinazione " + savedPrenotazione.getViaggio() + " e dipendente "  +savedPrenotazione.getDipendente() + " è stata salvata correttamente!");
        return savedPrenotazione;
    }

    public Page<Prenotazione> findAll(int page, int size, String orderBy, String sortCriteria) {
        if (size > 100 || size < 0) size = 10;
        if (page < 0) page = 0;

        Pageable pageable = PageRequest.of(page, size,
                sortCriteria.equals("desc") ? Sort.by(orderBy).descending() : Sort.by(orderBy));
        return this.prenotazioneRepository.findAll(pageable);
    }

    public Prenotazione findById(UUID prenotazioneId) {
        return this.prenotazioneRepository.findById(prenotazioneId)
                .orElseThrow(() -> new NotFoundException(prenotazioneId));
    }

    public void findByIdAndDelete(UUID prenotazioneId) {
        Prenotazione found = this.findById(prenotazioneId);
        this.prenotazioneRepository.delete(found);
        log.info("La prenotazione con id " + prenotazioneId + " è stata eliminata correttamente");

    }
}
