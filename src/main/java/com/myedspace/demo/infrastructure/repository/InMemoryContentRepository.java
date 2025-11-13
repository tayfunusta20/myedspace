package com.myedspace.demo.infrastructure.repository;

import com.myedspace.demo.domain.model.Content;
import com.myedspace.demo.domain.repository.ContentRepository;
import com.myedspace.demo.domain.repository.CourseRepository;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class InMemoryContentRepository implements ContentRepository {

    private final CourseRepository courseRepository;

    public InMemoryContentRepository(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Optional<Content> findByCourseIdAndContentId(@NotNull String courseId, @NotNull String contentId) {
        return courseRepository.findById(courseId)
                .flatMap(course -> course.findContentById(contentId));
    }
}
