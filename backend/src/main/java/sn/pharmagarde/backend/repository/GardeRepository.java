package sn.pharmagarde.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import sn.pharmagarde.backend.entity.Garde;
import sn.pharmagarde.backend.entity.StatutGarde;

public interface GardeRepository extends JpaRepository<Garde, Long> {

    @Query("""
        SELECT g
        FROM Garde g
        JOIN FETCH g.pharmacie
        WHERE g.statut = :statut
        """)
    List<Garde> trouverParStatutAvecPharmacie(
        @Param("statut") StatutGarde statut
    );
}
