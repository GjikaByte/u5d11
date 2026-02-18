package andi.u5d11.services;

import andi.u5d11.entities.Dipendente;
import andi.u5d11.exceptions.BadRequestException;
import andi.u5d11.exceptions.NotFoundEmailException;
import andi.u5d11.exceptions.NotFoundException;
import andi.u5d11.payloads.DipendentePayload;
import andi.u5d11.repositories.DipendenteRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class DipendenteService {

    private final DipendenteRepository dipendenteRepository;
    private final PasswordEncoder bcrypt;


    @Autowired
    public DipendenteService(DipendenteRepository dipendenteRepository,PasswordEncoder bcrypt) {
        this.dipendenteRepository = dipendenteRepository;
        this.bcrypt = bcrypt;
    }

    public Dipendente save(DipendentePayload payload) {

        this.dipendenteRepository.findByEmail(payload.getEmail()).ifPresent(autore -> {
            throw new BadRequestException("L'email " + autore.getEmail() + " è già in uso!");
        });
        Dipendente newDipendente = new Dipendente(payload.getUsername(), payload.getNome(), payload.getCognome(), payload.getEmail(), bcrypt.encode(payload.getPassword()));
        Dipendente savedDipendente = this.dipendenteRepository.save(newDipendente);
        log.info("Il dipendente con Cognome " + savedDipendente.getCognome() + " è stato salvato correttamente!");
        return savedDipendente;
    }

    public Page<Dipendente> findAll(int page, int size, String orderBy, String sortCriteria) {
        if (size > 100 || size < 0) size = 10;
        if (page < 0) page = 0;

        Pageable pageable = PageRequest.of(page, size,
                sortCriteria.equals("desc") ? Sort.by(orderBy).descending() : Sort.by(orderBy));
        return this.dipendenteRepository.findAll(pageable);
    }

    public Dipendente findById(UUID dipendenteId) {
        return this.dipendenteRepository.findById(dipendenteId)
                .orElseThrow(() -> new NotFoundException(dipendenteId));
    }

    public Dipendente findByIdAndUpdate(UUID dipendenteId, DipendentePayload payload) {
        Dipendente found = this.findById(dipendenteId);
        if (!found.getEmail().equals(payload.getEmail())) this.dipendenteRepository.findByEmail(payload.getEmail()).ifPresent(dipendente -> {
            throw new BadRequestException("L'email " + dipendente.getEmail() + " è già in uso!");
        });

        found.setNome(payload.getNome());
        found.setCognome(payload.getCognome());
        found.setUsername(payload.getUsername());
        found.setEmail(payload.getEmail());

        Dipendente modifiedDipendente = this.dipendenteRepository.save(found);

        log.info("Il dipendente con id " + modifiedDipendente.getId_dipendente() + " è stato modificato correttamente");

        return modifiedDipendente;
    }

    public void findByIdAndDelete(UUID dipendenteId) {
        Dipendente found = this.findById(dipendenteId);
        this.dipendenteRepository.delete(found);
        log.info("Il dipendente con id " + dipendenteId + " è stato eliminato correttamente");
    }
    public Dipendente findByEmail(String email) {
        return this.dipendenteRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundEmailException(email));
    }
}

