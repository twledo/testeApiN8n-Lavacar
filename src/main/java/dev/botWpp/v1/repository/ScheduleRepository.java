package dev.botWpp.v1.repository;

import dev.botWpp.v1.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
}
