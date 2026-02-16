package andi.u5d11.controllers;

import andi.gestione_prenotazione_viaggi.entities.Prenotazione;
import andi.gestione_prenotazione_viaggi.payloads.PrenotazionePayload;
import andi.gestione_prenotazione_viaggi.services.PrenotazioneService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("prenotazioni")
public class PrenotazioneController {
    private final PrenotazioneService prenotazioneService;

    @Autowired
    public PrenotazioneController(PrenotazioneService prenotazioneService) {
        this.prenotazioneService = prenotazioneService;
    }

    // 1. POST http://localhost:3001/prenotazioni (+ Payload)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Prenotazione createUser(@RequestBody @Valid PrenotazionePayload payload) {
        return this.prenotazioneService.save(payload);
    }

    // 2. GET http://localhost:3001/prenotazioni
    @GetMapping
    public Page<Prenotazione> findAll(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size,
                                    @RequestParam(defaultValue = "dataRichiesta") String orderBy,
                                    @RequestParam(defaultValue = "asc") String sortCriteria) {

        return this.prenotazioneService.findAll(page, size, orderBy, sortCriteria);
    }

    // 3. GET http://localhost:3001/prenotazioni/{prenotazioneId}
    @GetMapping("/{prenotazioneId}")
    public Prenotazione findById(@PathVariable UUID prenotazioneId) {
        return this.prenotazioneService.findById(prenotazioneId);
    }

    // 5. DELETE http://localhost:3001/prenotazioni/{prenotazioneId}
    @DeleteMapping("/{prenotazioneId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable UUID prenotazioneId) {
        this.prenotazioneService.findByIdAndDelete(prenotazioneId);
    }
}

