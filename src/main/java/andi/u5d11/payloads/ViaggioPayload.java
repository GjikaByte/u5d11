package andi.u5d11.payloads;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
public class ViaggioPayload {
    @NotBlank(message = "La destinazione del viaggio e' un campo obbligatorio")
    @Size(min = 2, max = 30, message = "La destinazione del viaggio deve essere tra i 2 e i 30 caratteri")
    private String destinazione;
    @NotBlank(message = "La data del viaggio e' un campo obbligatorio")
    private LocalDate dataViaggio;
    @NotBlank(message = "Lo stato del viaggio e' un campo obbligatorio")
    private String stato;
}
