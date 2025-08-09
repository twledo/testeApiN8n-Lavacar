package dev.botWpp.v1.controller;

import dev.botWpp.v1.model.Schedule;
import dev.botWpp.v1.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for managing Schedule entities.
 */
@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleService scheduleService;

    /**
     * Constructs a ScheduleController with the given ScheduleService.
     *
     * @param scheduleService the service for Schedule operations
     */
    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    /**
     * Creates a new Schedule.
     *
     * @param schedule the Schedule to create
     * @return the created Schedule
     */
    @PostMapping
    public Schedule createSchedule(@RequestBody Schedule schedule) {
        return scheduleService.createSchedule(schedule);
    }

    /**
     * Retrieves a Schedule by its ID.
     *
     * @param id the ID of the Schedule
     * @return the found Schedule
     */
    @GetMapping("/{id}")
    public Schedule getSchedule(@PathVariable Long id) {
        return scheduleService.getScheduleById(id);
    }

    /**
     * Updates an existing Schedule.
     *
     * @param id the ID of the Schedule to update
     * @param schedule the updated Schedule data
     * @return the updated Schedule
     */
    @PutMapping("/{id}")
    public Schedule updateSchedule(@PathVariable Long id, @RequestBody Schedule schedule) {
        return scheduleService.updateSchedule(id, schedule);
    }

    /**
     * Deletes a Schedule by its ID.
     *
     * @param id the ID of the Schedule to delete
     */
    @DeleteMapping("/{id}")
    public void deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
    }
}