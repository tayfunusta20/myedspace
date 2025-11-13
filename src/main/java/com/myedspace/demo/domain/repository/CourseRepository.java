package com.myedspace.demo.domain.repository;

import com.myedspace.demo.domain.model.Course;
import jakarta.validation.constraints.NotNull;

import java.util.Optional;

public interface CourseRepository {
    Optional<Course> findById(@NotNull String id);
}
