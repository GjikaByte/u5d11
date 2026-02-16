package andi.u5d11.controllers;

import andi.gestione_prenotazione_viaggi.entities.Dipendente;
import andi.gestione_prenotazione_viaggi.payloads.DipendentePayload;
import andi.gestione_prenotazione_viaggi.services.DipendenteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("dipendenti")
public class DipendenteController {
    private final DipendenteService dipendenteService;

    @Autowired
    public DipendenteController(DipendenteService dipendenteService) {
        this.dipendenteService = dipendenteService;
    }

    // 1. POST http://localhost:3001/dipendenti (+ Payload)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Dipendente createUser(@RequestBody @Valid DipendentePayload payload) {
        return this.dipendenteService.save(payload);
    }

    // 2. GET http://localhost:3001/dipendenti
    @GetMapping
    public Page<Dipendente> findAll(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(defaultValue = "cognome") String orderBy,
                                @RequestParam(defaultValue = "asc") String sortCriteria) {

        return this.dipendenteService.findAll(page, size, orderBy, sortCriteria);
    }

    // 3. GET http://localhost:3001/dipendenti/{dipendenteId}
    @GetMapping("/{dipendenteId}")
    public Dipendente findById(@PathVariable UUID dipendenteId) {
        return this.dipendenteService.findById(dipendenteId);
    }

    // 4. PUT http://localhost:3001/dipendenti/{dipendenteId}
    @PutMapping("/{dipendenteId}")
    public Dipendente findByIdAndUpdate(@PathVariable UUID dipendenteId, @RequestBody DipendentePayload payload) {
        return this.dipendenteService.findByIdAndUpdate(dipendenteId, payload);
    }

    // 5. DELETE http://localhost:3001/dipendenti/{dipendenteId}
    @DeleteMapping("/{dipendenteId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable UUID dipendenteId) {
        this.dipendenteService.findByIdAndDelete(dipendenteId);
    }
}
