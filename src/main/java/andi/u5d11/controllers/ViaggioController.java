package andi.u5d11.controllers;

import andi.gestione_prenotazione_viaggi.entities.Viaggio;
import andi.gestione_prenotazione_viaggi.payloads.ViaggioPayload;
import andi.gestione_prenotazione_viaggi.payloads.ViaggioStatoPayload;
import andi.gestione_prenotazione_viaggi.services.ViaggioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("viaggi")
public class ViaggioController {

    private final ViaggioService viaggioService;

    @Autowired
    public ViaggioController(ViaggioService viaggioService) {

        this.viaggioService = viaggioService;
    }

    // 1. POST http://localhost:3001/viaggi (+ Payload)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Viaggio createUser(@RequestBody @Valid ViaggioPayload payload) {
        return this.viaggioService.save(payload);
    }

    // 2. GET http://localhost:3001/viaggi
    @GetMapping
    public Page<Viaggio> findAll(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size,
                                    @RequestParam(defaultValue = "destinazione") String orderBy,
                                    @RequestParam(defaultValue = "asc") String sortCriteria) {

        return this.viaggioService.findAll(page, size, orderBy, sortCriteria);
    }

    // 3. GET http://localhost:3001/viaggi/{viaggioId}
    @GetMapping("/{viaggioId}")
    public Viaggio findById(@PathVariable UUID viaggioId) {
        return this.viaggioService.findById(viaggioId);
    }


    // 4. DELETE http://localhost:3001/viaggi/{viaggioId}
    @DeleteMapping("/{viaggioId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable UUID viaggioId) {
        this.viaggioService.findByIdAndDelete(viaggioId);
    }

    // 5. PUT http://localhost:3001/viaggi/{viaggioId}
    @PutMapping("/{viaggioId}")
    public Viaggio findByIdAndUpdateStato(@PathVariable UUID viaggioId, @RequestBody ViaggioStatoPayload payload) {
        return this.viaggioService.findByIdAndUpdateStato(viaggioId, payload);
    }
}

