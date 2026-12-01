package sn.pharmagarde.backend.repository;

import sn.pharmagarde.backend.entity.Signalement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SignalementRepository extends JpaRepository<Signalement, Long> {
}
