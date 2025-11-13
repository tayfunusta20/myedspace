package com.myedspace.demo.domain.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class Enrolment {
    @NotNull
    private Course course;
    @NotNull
    private LocalDateTime startDate;
    @NotNull
    private LocalDateTime endDate;

    public boolean isActiveAt(@NotNull LocalDateTime checkTime) {
        return !checkTime.isBefore(startDate) && !checkTime.isAfter(endDate);
    }
}
