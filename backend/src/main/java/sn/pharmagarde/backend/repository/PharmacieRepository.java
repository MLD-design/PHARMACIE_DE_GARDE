package sn.pharmagarde.backend.repository;

import sn.pharmagarde.backend.entity.Pharmacie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacieRepository extends JpaRepository<Pharmacie, Integer> {
}
