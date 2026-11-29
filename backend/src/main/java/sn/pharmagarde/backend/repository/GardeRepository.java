package sn.pharmagarde.backend.repository;

import sn.pharmagarde.backend.entity.Garde;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GardeRepository extends JpaRepository<Garde, Long> {
}
