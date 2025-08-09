package dev.botWpp.v1.controller;

import dev.botWpp.v1.model.RuleSchedule;
import dev.botWpp.v1.service.RuleScheduleService;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for managing RuleSchedule entities.
 */
@RestController
@RequestMapping("/api/ruleschedules")
public class RuleScheduleController {

    private final RuleScheduleService ruleScheduleService;

    /**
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
}

