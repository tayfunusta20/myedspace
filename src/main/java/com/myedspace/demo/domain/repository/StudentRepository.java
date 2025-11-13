package com.myedspace.demo.domain.repository;

import com.myedspace.demo.domain.model.Student;
import jakarta.validation.constraints.NotNull;

import java.util.Optional;

public interface StudentRepository {
    Optional<Student> findById(@NotNull String id);
}
