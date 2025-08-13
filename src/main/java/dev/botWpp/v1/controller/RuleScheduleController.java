package dev.botWpp.v1.controller;

import dev.botWpp.v1.model.RuleSchedule;
import dev.botWpp.v1.service.RuleScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;

/**
 * REST controller for managing RuleSchedule entities.
 */
@RestController
@RequestMapping("/api/ruleschedules")
public class RuleScheduleController {

    private final RuleScheduleService ruleScheduleService;

    /*
     * Constructs a RuleScheduleController with the given RuleScheduleService.
     *
     * @param ruleScheduleService the service for RuleSchedule operations
     */
    public RuleScheduleController(RuleScheduleService ruleScheduleService) {
        this.ruleScheduleService = ruleScheduleService;
    }

    /**
     * Creates a new RuleSchedule.
     *
     * @param ruleSchedule the RuleSchedule to create
     * @return the created RuleSchedule
     */
    @PostMapping
    public RuleSchedule createRuleSchedule(@RequestBody RuleSchedule ruleSchedule) {
        return ruleScheduleService.createRuleSchedule(ruleSchedule);
    }

    /**
     * Retrieves a RuleSchedule by its ID.
     *
     * @param id the ID of the RuleSchedule
     * @return the found RuleSchedule
     */
    @GetMapping("/{id}")
    public RuleSchedule getRuleSchedule(@PathVariable Long id) {
        return ruleScheduleService.getRuleScheduleById(id);
    }

    /**
     * Updates an existing RuleSchedule.
     *
     * @param id the ID of the RuleSchedule to update
     * @param ruleSchedule the updated RuleSchedule data
     * @return the updated RuleSchedule
     */
    @PutMapping("/{id}")
    public RuleSchedule updateRuleSchedule(@PathVariable Long id, @RequestBody RuleSchedule ruleSchedule) {
        return ruleScheduleService.updateRuleSchedule(id, ruleSchedule);
    }

    /**
     * Deletes a RuleSchedule by its ID.
     *
     * @param id the ID of the RuleSchedule to delete
     */
    @DeleteMapping("/{id}")
    public void deleteRuleSchedule(@PathVariable Long id) {
        ruleScheduleService.deleteRuleSchedule(id);
    }

    /**
     * Returns the car limit for the current day.
     * Useful for integrations with workflows or agents like n8n.
     *
     * @return the car limit for today
     */
    @GetMapping("/limit-today")
    public ResponseEntity<Integer> getLimitCarForToday() {
        int limit = ruleScheduleService.getLimitCarForToday();
        return ResponseEntity.ok(limit);
    }

    /**
     * Returns the car limit for a specific day of the week.
     * Useful for workflow automations and integrations.
     *
     * @param day the name of the weekday (e.g., "SATURDAY")
     * @return the car limit for the specified day
     */
    @GetMapping("/limit-day/{day}")
    public ResponseEntity<Integer> getLimitCarForDay(@PathVariable String day) {
        DayOfWeek dayOfWeek = DayOfWeek.valueOf(day.toUpperCase());
        int limit = ruleScheduleService.getLimitCarForDay(dayOfWeek);
        return ResponseEntity.ok(limit);
    }
}

