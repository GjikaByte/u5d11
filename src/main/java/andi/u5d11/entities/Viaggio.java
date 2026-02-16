package andi.u5d11.entities;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "viaggi")
public class Viaggio {
    @Id
    @GeneratedValue
    @Setter(AccessLevel.NONE)
    private UUID id_viaggio;
    private String destinazione;
    @Column(name="data_viaggio", nullable = false)
    private LocalDate dataViaggio;
    @Enumerated(EnumType.STRING)
    private Stato stato;

    public Viaggio(String destinazione, LocalDate dataViaggio, Stato stato) {
        this.destinazione = destinazione;
        this.dataViaggio = dataViaggio;
        this.stato = stato;
    }
}
