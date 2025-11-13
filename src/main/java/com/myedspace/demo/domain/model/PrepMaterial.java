package com.myedspace.demo.domain.model;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class PrepMaterial extends Content {

    public PrepMaterial(@NotNull String id, @NotNull String title) {
        super(id, title);
    }

    @Override
    public boolean isAvailableAt(@NotNull LocalDateTime checkTime, @NotNull Course course) {
        return !checkTime.isBefore(course.getStartDate());
    }
}
