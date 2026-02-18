package andi.u5d11.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import andi.u5d11.entities.Dipendente;
import andi.u5d11.exceptions.UnauthorizedException;
import andi.u5d11.payloads.LoginDTO;
import andi.u5d11.security.JWTToolsDipendente;

@Service
public class AuthServiceDipendente {

    private final DipendenteService dipendenteService;
    private final JWTToolsDipendente jwtTools;
    private final PasswordEncoder bcrypt;


    @Autowired
    public AuthServiceDipendente(DipendenteService dipendenteService, JWTToolsDipendente jwtTools,PasswordEncoder bcrypt) {

        this.dipendenteService = dipendenteService;
        this.jwtTools = jwtTools;
        this.bcrypt = bcrypt;
    }

    public String checkCredentialsAndGenerateToken(LoginDTO body) {
        // 1. Controllo credenziali
        // 1.1 Controllo se esiste un utente con quell'email
        Dipendente found = this.dipendenteService.findByEmail(body.email());

        // 1.2 Se esiste controllo se la sua password (quella nel DB) è uguale a quella nel body

        if (bcrypt.matches(body.password(), found.getPassword())) {
            // 2. Se credenziali OK
            // 2.1 Genero token
            String accessToken = jwtTools.generateToken(found);

            // 2.2 Ritorno token
            return accessToken;

        } else {
            // 3. Se credenziali non ok --> 401 Unauthorized
            throw new UnauthorizedException("Credenziali errate!");
        }


    }
}
