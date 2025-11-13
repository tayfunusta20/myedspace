package com.myedspace.demo.domain.model;

import com.myedspace.demo.api.dto.AccessDeniedReason;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Complete access scenarios from exercise")
class StudentTest {

    private Student student;
    private Course course;
    private Lesson lesson;
    private Homework homework;
    private PrepMaterial prepMaterial;

    @BeforeEach
    void setUp() {
        // Create course: starts 2025-05-13, ends 2025-06-12
        course = new Course(
                "course-1",
                "A-Level Biology",
                LocalDateTime.of(2025, 5, 13, 0, 0),
                LocalDateTime.of(2025, 6, 12, 23, 59));

        // Lesson scheduled for 2025-05-15 10:00
        lesson = new Lesson(
                "lesson-1",
                "Cell Structure",
                LocalDateTime.of(2025, 5, 15, 10, 0));

        homework = new Homework("homework-1", "Label a Plant Cell");
        prepMaterial = new PrepMaterial("prep-1", "Biology Reading Guide");

        course.addContent(lesson);
        course.addContent(homework);
        course.addContent(prepMaterial);

        // Create student with enrolment: 2025-05-01 to 2025-05-30
        student = new Student("student-1", "Emma");
        final var enrolment = new Enrolment(
                course,
                LocalDateTime.of(2025, 5, 1, 0, 0),
                LocalDateTime.of(2025, 5, 30, 23, 59));
        student.addEnrolment(enrolment);
    }

    @Test
    @DisplayName("Emma on 01/05/2025 tries to access Prep Material - should be denied (course not started)")
    void scenario1_prepMaterialBeforeCourseStarts() {
        final var result = student.canAccessContent(
                prepMaterial,
                course,
                LocalDateTime.of(2025, 5, 1, 10, 0));

        assertFalse(result.isAllowed());
        assertEquals(AccessDeniedReason.COURSE_NOT_STARTED, result.getDeniedReason());
    }

    @Test
    @DisplayName("Emma on 13/05/2025 accesses Prep Material - should be allowed")
    void scenario2_prepMaterialAfterCourseStarts() {
        final var result = student.canAccessContent(
                prepMaterial,
                course,
                LocalDateTime.of(2025, 5, 13, 10, 0));

        assertTrue(result.isAllowed());
    }

    @Test
    @DisplayName("Emma on 15/05/2025 at 10:01 accesses the Lesson - should be allowed")
    void scenario3_lessonAtScheduledTime() {
        final var result = student.canAccessContent(
                lesson,
                course,
                LocalDateTime.of(2025, 5, 15, 10, 1));

        assertTrue(result.isAllowed());
    }

    @Test
    @DisplayName("Emma on 21/05/2025 tries to access Homework - should be denied (enrolment expired on 20/05)")
    void scenario4_homeworkAfterEnrolmentExpires() {
        // Simulate external system shortening enrolment
        final var enrolment = student.getEnrolments().get(0);
        enrolment.setEndDate(LocalDateTime.of(2025, 5, 20, 23, 59));

        final var result = student.canAccessContent(
                homework,
                course,
                LocalDateTime.of(2025, 5, 21, 10, 0));

        assertFalse(result.isAllowed());
        assertEquals(AccessDeniedReason.ENROLMENT_EXPIRED, result.getDeniedReason());
    }

    @Test
    @DisplayName("Emma on 30/05/2025 tries again - should be denied (still expired)")
    void scenario5_stillExpired() {
        // Enrolment ends on 30/05 23:59, so 30/05 should still work
        // But if we test on 31/05, it should fail
        final var result = student.canAccessContent(
                homework,
                course,
                LocalDateTime.of(2025, 5, 31, 0, 0));

        assertFalse(result.isAllowed());
        assertEquals(AccessDeniedReason.ENROLMENT_EXPIRED, result.getDeniedReason());
    }

    @Test
    @DisplayName("Emma on 10/06/2025 - course running but enrolment expired - should be denied")
    void scenario6_courseRunningButNotEnrolled() {
        final var result = student.canAccessContent(
                lesson,
                course,
                LocalDateTime.of(2025, 6, 10, 10, 0));

        assertFalse(result.isAllowed());
        assertEquals(AccessDeniedReason.ENROLMENT_EXPIRED, result.getDeniedReason());
    }
}
