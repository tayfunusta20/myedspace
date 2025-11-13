package com.myedspace.demo.infrastructure.repository;

import com.myedspace.demo.domain.model.Enrolment;
import com.myedspace.demo.domain.model.Student;
import com.myedspace.demo.domain.repository.CourseRepository;
import com.myedspace.demo.domain.repository.StudentRepository;
import jakarta.annotation.PostConstruct;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private static final Map<String, Student> STUDENTS = new HashMap<>();

    private final CourseRepository courseRepository;

    public InMemoryStudentRepository(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @PostConstruct
    public void initializeTestData() {
        if (!STUDENTS.isEmpty()) {
            return;
        }

        final var biology = courseRepository.findById("course-1")
                .orElseThrow(() -> new IllegalStateException("Course must be initialized first"));

        final var emma = new Student("student-1", "Emma");
        final var enrolment = new Enrolment(
                biology,
                LocalDateTime.of(2025, 5, 1, 0, 0),
                LocalDateTime.of(2025, 5, 30, 23, 59));
        emma.addEnrolment(enrolment);

        STUDENTS.put(emma.getId(), emma);

        final var john = new Student("student-2", "John");
        STUDENTS.put(john.getId(), john);
    }

    @Override
    public Optional<Student> findById(@NotNull String id) {
        return Optional.ofNullable(STUDENTS.get(id));
    }
}
