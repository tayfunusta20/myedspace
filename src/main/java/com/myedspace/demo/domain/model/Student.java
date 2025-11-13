package com.myedspace.demo.domain.model;

import com.myedspace.demo.api.dto.AccessDeniedReason;
import com.myedspace.demo.domain.service.AccessResult;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
@EqualsAndHashCode(of = "id")
public class Student {
    private final String id;
    private final String name;
    private final List<Enrolment> enrolments;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.enrolments = new ArrayList<>();
    }

    public void addEnrolment(@NotNull Enrolment enrolment) {
        this.enrolments.add(enrolment);
    }

    public AccessResult canAccessContent(
            @NotNull Content content,
            @NotNull Course course,
            @NotNull LocalDateTime currentTime) {
        final var activeEnrolment = getActiveEnrolmentForCourse(course, currentTime);

        if (activeEnrolment.isEmpty()) {
            if (!hasEnrolmentForCourse(course)) {
                return AccessResult.denied(AccessDeniedReason.NOT_ENROLLED);
            }

            final var enrolment = enrolments.stream()
                    .filter(e -> e.getCourse().equals(course))
                    .findFirst()
                    .get();

            if (currentTime.isBefore(enrolment.getStartDate())) {
                return AccessResult.denied(AccessDeniedReason.ENROLMENT_NOT_STARTED);
            }

            return AccessResult.denied(AccessDeniedReason.ENROLMENT_EXPIRED);
        }

        if (!course.hasStartedAt(currentTime)) {
            return AccessResult.denied(AccessDeniedReason.COURSE_NOT_STARTED);
        }

        if (!content.isAvailableAt(currentTime, course)) {
            return AccessResult
                    .denied(AccessDeniedReason.CONTENT_NOT_AVAILABLE);
        }

        return AccessResult.allowed();
    }

    private Optional<Enrolment> getActiveEnrolmentForCourse(Course course, LocalDateTime currentTime) {
        return enrolments.stream()
                .filter(enrolment -> enrolment.getCourse().equals(course))
                .filter(enrolment -> enrolment.isActiveAt(currentTime))
                .findFirst();
    }

    private boolean hasEnrolmentForCourse(Course course) {
        return enrolments.stream()
                .anyMatch(enrolment -> enrolment.getCourse().equals(course));
    }
}
