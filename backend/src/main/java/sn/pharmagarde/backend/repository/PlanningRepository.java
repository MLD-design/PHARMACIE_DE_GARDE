package sn.pharmagarde.backend.repository;

import sn.pharmagarde.backend.entity.Planning;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanningRepository extends JpaRepository<Planning, Long> {
}
