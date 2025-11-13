package com.myedspace.demo.application.usecase;

import com.myedspace.demo.api.dto.ContentAccessRequest;
import com.myedspace.demo.api.dto.ContentAccessResponse;
import com.myedspace.demo.domain.repository.ContentRepository;
import com.myedspace.demo.domain.repository.CourseRepository;
import com.myedspace.demo.domain.repository.StudentRepository;
import com.myedspace.demo.exception.ResourceNotFoundException;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;

@Service
public class CheckContentAccessUseCase {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final ContentRepository contentRepository;

    public CheckContentAccessUseCase(
            @NotNull StudentRepository studentRepository,
            @NotNull CourseRepository courseRepository,
            @NotNull ContentRepository contentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.contentRepository = contentRepository;
    }

    /**
     * Check if student can access content.
     */
    public ContentAccessResponse execute(@NotNull ContentAccessRequest request) {
        final var student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", request.getStudentId()));

        final var course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course", request.getCourseId()));

        final var content = contentRepository.findByCourseIdAndContentId(
                request.getCourseId(),
                request.getContentId())
                .orElseThrow(() -> new ResourceNotFoundException("Content", request.getContentId()));

        final var result = student.canAccessContent(content, course, request.getRequestTime());

        return ContentAccessResponse.fromAccessResultAndContent(result, content);
    }
}
