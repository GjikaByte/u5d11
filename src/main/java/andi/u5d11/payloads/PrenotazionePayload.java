package andi.u5d11.payloads;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@NoArgsConstructor
public class PrenotazionePayload {
    @NotBlank(message = "L'Id del viaggio e' un campo obbligatorio")
    @Size(min = 20, max = 50, message = "L'Id del viaggio deve essere tra i 20 e i 50 caratteri")
    private UUID id_viaggio;
    @NotBlank(message = "L'Id del dipendente e' un campo obbligatorio")
    @Size(min = 20, max = 50, message = "L'Id del dipendente deve essere tra i 20 e i 50 caratteri")
    private UUID id_dipendente;
    @NotBlank(message = "La data e' un campo obbligatorio")
    private LocalDate data_richiesta;
    private String preferenze;
}
