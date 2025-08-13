package dev.botWpp.v1.repository;

import dev.botWpp.v1.model.RuleSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RuleScheduleRepository extends JpaRepository<RuleSchedule, Long> {
    Optional<RuleSchedule> findByTypeDate(String typeDate);
}
