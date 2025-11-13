package com.myedspace.demo.api.dto;

/**
 * Enumeration of reasons why content access might be denied.
 */
public enum AccessDeniedReason {
    NOT_ENROLLED("Student is not enrolled in the course"),
    ENROLMENT_NOT_STARTED("Enrolment has not started yet"),
    ENROLMENT_EXPIRED("Enrolment has expired"),
    COURSE_NOT_STARTED("Course has not started yet"),
    CONTENT_NOT_AVAILABLE("Content is not yet available");

    private final String description;

    AccessDeniedReason(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
