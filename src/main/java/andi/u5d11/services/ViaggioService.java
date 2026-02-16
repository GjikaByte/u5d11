package andi.u5d11.services;

import andi.gestione_prenotazione_viaggi.entities.Stato;
import andi.gestione_prenotazione_viaggi.entities.Viaggio;
import andi.gestione_prenotazione_viaggi.exceptions.BadRequestException;
import andi.gestione_prenotazione_viaggi.exceptions.NotFoundException;
import andi.gestione_prenotazione_viaggi.payloads.ViaggioPayload;
import andi.gestione_prenotazione_viaggi.payloads.ViaggioStatoPayload;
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
public class ViaggioService {

    private final ViaggioRepository viaggioRepository;

    @Autowired
    public ViaggioService(ViaggioRepository viaggioRepository) {
        this.viaggioRepository = viaggioRepository;
    }

    public Viaggio save(ViaggioPayload payload) {

        this.viaggioRepository
                .findViaggioByDestinazioneAndDataViaggio(payload.getDestinazione(), payload.getDataViaggio())
                .ifPresent(viaggio -> {
                    throw new BadRequestException(
                            "Il viaggio per la destinazione " + viaggio.getDestinazione() +
                                    " nella data " + viaggio.getDataViaggio() + " esiste già!"
                    );
                });

        String stato = payload.getStato();
        Stato statoEnum;

        try {
            statoEnum = Stato.valueOf(stato);
        } catch (Exception e) {
            throw new BadRequestException("Stato non valido: " + stato + ". Lo stato puo' solo essere: IN_PROGRAMMA o COMPLEATATO");
        }

        Viaggio newViaggio = new Viaggio(payload.getDestinazione() ,payload.getDataViaggio(),statoEnum);
        Viaggio savedviaggio = this.viaggioRepository.save(newViaggio);
        log.info("Il viaggio con destinazione " + newViaggio.getDestinazione() + " del " + newViaggio.getDataViaggio() + " è stato salvato correttamente con id:" + newViaggio.getId_viaggio());
        return savedviaggio;
    }

    public Page<Viaggio> findAll(int page, int size, String orderBy, String sortCriteria) {
        if (size > 100 || size < 0) size = 10;
        if (page < 0) page = 0;

        Pageable pageable = PageRequest.of(page, size,
                sortCriteria.equals("desc") ? Sort.by(orderBy).descending() : Sort.by(orderBy));
        return this.viaggioRepository.findAll(pageable);
    }

    public Viaggio findById(UUID viaggioId) {
        return this.viaggioRepository.findById(viaggioId)
                .orElseThrow(() -> new NotFoundException(viaggioId));
    }

    public Viaggio findByIdAndUpdateStato(UUID ViaggioId, ViaggioStatoPayload payload) {
        Viaggio found = this.findById(ViaggioId);

        found.setStato(Stato.valueOf(payload.getStato()));

        Viaggio modifiedViaggio = this.viaggioRepository.save(found);

        log.info("Il viaggio con id " + modifiedViaggio.getId_viaggio() + " è stato modificato correttamente a stato " + modifiedViaggio.getStato());

        return modifiedViaggio;
    }

    public void findByIdAndDelete(UUID viaggioId) {
        Viaggio found = this.findById(viaggioId);
        this.viaggioRepository.delete(found);
        log.info("Il viaggio con id " + viaggioId + " è stato eliminato correttamente");
    }
}
