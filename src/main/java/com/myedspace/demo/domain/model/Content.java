package com.myedspace.demo.domain.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public abstract class Content {
    @NotNull
    private String id;
    @NotNull
    private String title;

    /**
     * Determines if this content is available at the given time
     */
    public abstract boolean isAvailableAt(@NotNull LocalDateTime checkTime, @NotNull Course course);
}
