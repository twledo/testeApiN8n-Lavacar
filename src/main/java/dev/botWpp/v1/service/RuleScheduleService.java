package dev.botWpp.v1.service;

import dev.botWpp.v1.model.RuleSchedule;
import dev.botWpp.v1.repository.RuleScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Service class for managing RuleSchedule entities.
 */
@Service
public class RuleScheduleService {

    private final RuleScheduleRepository ruleScheduleRepository;

    /**
     * Constructs a RuleScheduleService with the given RuleScheduleRepository.
     *
     * @param ruleScheduleRepository the repository for RuleSchedule entities
     */
    @Autowired
    public RuleScheduleService(RuleScheduleRepository ruleScheduleRepository) {
        this.ruleScheduleRepository = ruleScheduleRepository;
    }

    /**
     * Creates and saves a new RuleSchedule.
     *
     * @param ruleSchedule the RuleSchedule to create
     * @return the saved RuleSchedule
     */
    public RuleSchedule createRuleSchedule(RuleSchedule ruleSchedule) {
        return ruleScheduleRepository.save(ruleSchedule);
    }

    /**
     * Updates an existing RuleSchedule by its ID.
     *
     * @param id the ID of the RuleSchedule to update
     * @param updatedRuleSchedule the RuleSchedule data to update
     * @return the updated RuleSchedule
     * @throws IllegalArgumentException if the RuleSchedule is not found
     */
    public RuleSchedule updateRuleSchedule(Long id, RuleSchedule updatedRuleSchedule) {
        RuleSchedule existingRuleSchedule = ruleScheduleRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("RuleSchedule not found with id: " + id));
        existingRuleSchedule.setTypeDate(updatedRuleSchedule.getTypeDate());
        existingRuleSchedule.setToTurn(updatedRuleSchedule.getToTurn());
        existingRuleSchedule.setLimitCarPerDay(updatedRuleSchedule.getLimitCarPerDay());
        return ruleScheduleRepository.save(existingRuleSchedule);
    }

    /**
     * Deletes a RuleSchedule by its ID.
     *
     * @param id the ID of the RuleSchedule to delete
     * @throws IllegalArgumentException if the RuleSchedule is not found
     */
    public void deleteRuleSchedule(Long id) {
        if (!ruleScheduleRepository.existsById(id)) {
            throw new IllegalArgumentException("RuleSchedule not found with id: " + id);
        }
        ruleScheduleRepository.deleteById(id);
    }

    /**
     * Retrieves a RuleSchedule by its ID.
     *
     * @param id the ID of the RuleSchedule to retrieve
     * @return the found RuleSchedule
     * @throws IllegalArgumentException if the RuleSchedule is not found
     */
    public RuleSchedule getRuleScheduleById(Long id) {
        return ruleScheduleRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("RuleSchedule not found with id: " + id));
    }
}