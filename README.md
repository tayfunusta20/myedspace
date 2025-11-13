# Learning Management System - Content Access Control

A Spring Boot backend service that manages student access control to course content in a Learning Management System (LMS).

## Overview

This service implements business rules to determine whether a student can access specific course content (lessons, homework, prep materials) based on their enrollment status, course schedule, and content availability.

## Business Rules

A student can access content only if:
- They are currently enrolled in the course
- The course has already started
- The specific content is available:
    - **Lessons**: Available only from their scheduled datetime
    - **Homework & Prep Materials**: Available from course start onward

## Getting Started

### Prerequisites
- Java 21 or higher
- Gradle (or use the included wrapper)

### Build & Run

```bash
# Build the project
./gradlew build

# Run the application
./gradlew bootRun
```

The service will start on `http://localhost:8080`

## API Endpoints

### Check Content Access

**Endpoint:** `GET /api/v1/content-access/check`

**Query Parameters:**
- `studentId` (required): Student identifier
- `courseId` (required): Course identifier
- `contentId` (required): Content identifier
- `requestTime` (required): Request timestamp (ISO 8601 format: `yyyy-MM-dd'T'HH:mm:ss`)

**Example Request:**
```
GET /api/v1/content-access/check?studentId=student-1&courseId=course-1&contentId=lesson-1&requestTime=2025-05-15T10:00:00
```

**Example Response (Access Allowed):**
```json
{
  "allowed": true,
  "contentId": "lesson-1",
  "contentTitle": "Cell Structure",
  "reason": null
}
```

**Example Response (Access Denied):**
```json
{
  "allowed": false,
  "contentId": "lesson-1",
  "contentTitle": "Cell Structure",
  "reason": "CONTENT_NOT_AVAILABLE"
}
```
