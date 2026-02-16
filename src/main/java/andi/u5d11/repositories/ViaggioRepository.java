package andi.u5d11.repositories;

import andi.gestione_prenotazione_viaggi.entities.Viaggio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ViaggioRepository extends JpaRepository<Viaggio, UUID> {
    @Query("SELECT v FROM Viaggio v WHERE v.destinazione = :destinazione AND v.dataViaggio = :dataViaggio")
    Optional<Viaggio> findViaggioByDestinazioneAndDataViaggio(
            @Param("destinazione") String destinazione,
            @Param("dataViaggio") LocalDate dataViaggio
    );
}
