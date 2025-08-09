package dev.botWpp.v1.service;

    import dev.botWpp.v1.model.Schedule;
    import dev.botWpp.v1.repository.ScheduleRepository;
    import org.springframework.stereotype.Service;
    import org.springframework.beans.factory.annotation.Autowired;

    /**
     * Service class for managing Schedule entities.
     */
    @Service
    public class ScheduleService {

        private final ScheduleRepository scheduleRepository;

        /**
         * Constructs a ScheduleService with the given ScheduleRepository.
         *
         * @param scheduleRepository the repository for Schedule entities
         */
        @Autowired
        public ScheduleService(ScheduleRepository scheduleRepository) {
            this.scheduleRepository = scheduleRepository;
        }

        /**
         * Creates and saves a new Schedule.
         *
         * @param schedule the Schedule to create
         * @return the saved Schedule
         */
        public Schedule createSchedule(Schedule schedule) {
            return scheduleRepository.save(schedule);
        }

        /**
         * Updates an existing Schedule by its ID.
         *
         * @param id the ID of the Schedule to update
         * @param updatedSchedule the Schedule data to update
         * @return the updated Schedule
         * @throws IllegalArgumentException if the Schedule is not found
         */
        public Schedule updateSchedule(Long id, Schedule updatedSchedule) {
            Schedule existingSchedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Schedule not found with id: " + id));
            existingSchedule.setDate(updatedSchedule.getDate());
            existingSchedule.setToTurn(updatedSchedule.getToTurn());
            // Update other fields as needed
            return scheduleRepository.save(existingSchedule);
        }

        /**
         * Deletes a Schedule by its ID.
         *
         * @param scheduleId the ID of the Schedule to delete
         * @throws IllegalArgumentException if the Schedule is not found
         */
        public void deleteSchedule(Long scheduleId) {
            if (!scheduleRepository.existsById(scheduleId)) {
                throw new IllegalArgumentException("Schedule not found with id: " + scheduleId);
            }
            scheduleRepository.deleteById(scheduleId);
        }

        /**
         * Retrieves a Schedule by its ID.
         *
         * @param scheduleId the ID of the Schedule to retrieve
         * @return the found Schedule
         * @throws IllegalArgumentException if the Schedule is not found
         */
        public Schedule getScheduleById(Long scheduleId) {
            return scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new IllegalArgumentException("Schedule not found with id: " + scheduleId));
        }
    }