package com.myedspace.demo.api.controller;

import com.myedspace.demo.api.dto.ContentAccessRequest;
import com.myedspace.demo.api.dto.ContentAccessResponse;
import com.myedspace.demo.application.usecase.CheckContentAccessUseCase;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/content-access")
@Validated
public class ContentAccessController {

    private final CheckContentAccessUseCase checkContentAccessUseCase;

    public ContentAccessController(CheckContentAccessUseCase checkContentAccessUseCase) {
        this.checkContentAccessUseCase = checkContentAccessUseCase;
    }

    @GetMapping("/check")
    public ContentAccessResponse checkAccess(
            @RequestParam @NotBlank(message = "Student ID is required") String studentId,
            @RequestParam @NotBlank(message = "Course ID is required") String courseId,
            @RequestParam @NotBlank(message = "Content ID is required") String contentId,
            @RequestParam @NotNull(message = "Request time is required") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime requestTime) {

        final var request = new ContentAccessRequest(studentId, courseId, contentId, requestTime);
        return checkContentAccessUseCase.execute(request);
    }
}
