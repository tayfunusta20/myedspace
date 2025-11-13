package com.myedspace.demo.domain.repository;

import com.myedspace.demo.domain.model.Content;
import jakarta.validation.constraints.NotNull;

import java.util.Optional;

public interface ContentRepository {
    Optional<Content> findByCourseIdAndContentId(@NotNull String courseId, @NotNull String contentId);
}
