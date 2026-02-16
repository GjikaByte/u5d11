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
@Table(name = "prenotazioni")
public class Prenotazione {
    @Id
    @GeneratedValue
    @Setter(AccessLevel.NONE)
    private UUID id_prenotazione;
    @ManyToOne
    @JoinColumn(name = "id_viaggio")
    private Viaggio viaggio;
    @ManyToOne
    @JoinColumn(name = "id_dipendente")
    private Dipendente dipendente;
    @Column(name="data_richiesta")
    private LocalDate dataRichiesta;
    private String preferenze;

    public Prenotazione(Viaggio viaggio, Dipendente dipendente, LocalDate dataRichiesta, String preferenze) {
        this.viaggio = viaggio;
        this.dipendente = dipendente;
        this.dataRichiesta = dataRichiesta;
        this.preferenze = preferenze;
    }
}
