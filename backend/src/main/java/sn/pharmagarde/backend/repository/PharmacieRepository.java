package sn.pharmagarde.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import sn.pharmagarde.backend.entity.Pharmacie;

public interface PharmacieRepository extends JpaRepository<Pharmacie, Integer> {

    List<Pharmacie> findByAdresseContainingIgnoreCase(String adresse);

    List<Pharmacie> findByAdresseContainingIgnoreCaseOrAdresseContainingIgnoreCase(
        String premiereAdresse,
        String deuxiemeAdresse
    );
}
