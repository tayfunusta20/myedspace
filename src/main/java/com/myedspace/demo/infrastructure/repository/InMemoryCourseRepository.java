package com.myedspace.demo.infrastructure.repository;

import com.myedspace.demo.domain.model.*;
import com.myedspace.demo.domain.repository.CourseRepository;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryCourseRepository implements CourseRepository {

    private static final Map<String, Course> COURSES = new HashMap<>();

    static {
        initializeTestData();
    }

    private static void initializeTestData() {
        final var biology = new Course(
                "course-1",
                "A-Level Biology",
                LocalDateTime.of(2025, 5, 13, 0, 0),
                LocalDateTime.of(2025, 6, 12, 23, 59));

        biology.addContent(new Lesson(
                "lesson-1",
                "Cell Structure",
                LocalDateTime.of(2025, 5, 15, 10, 0)));

        biology.addContent(new Homework("homework-1", "Label a Plant Cell"));

        biology.addContent(new PrepMaterial("prep-1", "Biology Reading Guide"));

        COURSES.put(biology.getId(), biology);
    }

    @Override
    public Optional<Course> findById(@NotNull String id) {
        return Optional.ofNullable(COURSES.get(id));
    }
}
