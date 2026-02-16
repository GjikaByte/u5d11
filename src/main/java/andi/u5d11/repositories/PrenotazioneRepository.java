package andi.u5d11.repositories;

import andi.gestione_prenotazione_viaggi.entities.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PrenotazioneRepository extends JpaRepository<Prenotazione, UUID> {
    @Query("SELECT p FROM Prenotazione p WHERE p.viaggio.id_viaggio = :viaggioId AND p.dipendente.id_dipendente = :dipendenteId")
    Optional<Prenotazione> findPrenotazioneByIdViaggioAndIdDipendente(
            @Param("viaggioId") UUID viaggioId,
            @Param("dipendenteId") UUID dipendenteId
    );
    @Query("SELECT p FROM Prenotazione p WHERE p.viaggio.dataViaggio = :dataViaggio AND p.dipendente.id_dipendente = :dipendenteId")
    Optional<Prenotazione> findPrenotazioneByDataAndIdDipendente(
            @Param("dataViaggio") LocalDate dataViaggio,
            @Param("dipendenteId") UUID dipendenteId
    );
}
