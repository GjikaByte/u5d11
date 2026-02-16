package andi.u5d11.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import andi.u5d11.entities.Dipendente;
import andi.u5d11.exceptions.ValidationException;
import andi.u5d11.payloads.LoginDTO;
import andi.u5d11.payloads.LoginResponseDTO;
import andi.u5d11.payloads.DipendentePayload;
import andi.u5d11.services.AuthServiceDipendente;
import andi.u5d11.services.DipendenteService;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthControllerDipendente {
    private final AuthServiceDipendente authService;
    private final DipendenteService dipendeteService;

    public AuthControllerDipendente(AuthServiceDipendente authService, DipendenteService dipendeteService) {
        this.authService = authService;
        this.dipendeteService = dipendeteService;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginDTO body) {

        return new LoginResponseDTO(this.authService.checkCredentialsAndGenerateToken(body));
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Dipendente createDipendente(@RequestBody @Validated DipendentePayload payload, BindingResult validationResult) {
        // @Validated serve per attivare la validazione, se non lo usiamo è come non farla

        if (validationResult.hasErrors()) {

//			String errors = validationResult.getFieldErrors().stream()
//					.map(fieldError -> fieldError.getDefaultMessage())
//					.collect(Collectors.joining(". "));
//
//			throw new ValidationException(errors);
            List<String> errorsList = validationResult.getFieldErrors()
                    .stream()
                    .map(fieldError -> fieldError.getDefaultMessage())
                    .toList();

            throw new ValidationException(errorsList);
        } else {
            return this.dipendeteService.save(payload);
        }

    }
}
