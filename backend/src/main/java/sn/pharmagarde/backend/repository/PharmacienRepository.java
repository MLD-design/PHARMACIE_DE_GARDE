package sn.pharmagarde.backend.repository;

import sn.pharmagarde.backend.entity.Pharmacien;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacienRepository extends JpaRepository<Pharmacien, Long> {
}
