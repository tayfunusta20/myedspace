package com.myedspace.demo.domain.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class Lesson extends Content {
    private final LocalDateTime scheduledDateTime;

    public Lesson(@NotNull String id, @NotNull String title, @NotNull LocalDateTime scheduledDateTime) {
        super(id, title);
        this.scheduledDateTime = scheduledDateTime;
    }

    /**
     * Lesson is available only after its scheduled time has passed.
     */
    @Override
    public boolean isAvailableAt(@NotNull LocalDateTime checkTime, @NotNull Course course) {
        return !checkTime.isBefore(scheduledDateTime);
    }
}
