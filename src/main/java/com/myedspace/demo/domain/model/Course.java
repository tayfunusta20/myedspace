package com.myedspace.demo.domain.model;

import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
@EqualsAndHashCode(of = "id")
public class Course {
    private final String id;
    private final String name;
    private final LocalDateTime startDate;
    private final LocalDateTime endDate;
    private final List<Content> contents;

    public Course(@NotNull String id, @NotNull String name, @NotNull LocalDateTime startDate,
            @NotNull LocalDateTime endDate) {
        this.id = id;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.contents = new ArrayList<>();
    }

    public boolean hasStartedAt(@NotNull LocalDateTime checkTime) {
        return !checkTime.isBefore(startDate);
    }

    public void addContent(@NotNull Content content) {
        this.contents.add(content);
    }

    public Optional<Content> findContentById(@NotNull String contentId) {
        return contents.stream()
                .filter(content -> content.getId().equals(contentId))
                .findFirst();
    }
}
