package com.myedspace.demo.api.dto;

import com.myedspace.demo.domain.model.Content;
import com.myedspace.demo.domain.service.AccessResult;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContentAccessResponse {
    private boolean allowed;
    private String contentId;
    private String contentTitle;
    private String reason;

    public static ContentAccessResponse fromAccessResultAndContent(
            @NotNull AccessResult result,
            @NotNull Content content) {
        final var response = new ContentAccessResponse();
        response.setAllowed(result.isAllowed());
        response.setContentId(content.getId());
        response.setContentTitle(content.getTitle());

        if (!result.isAllowed()) {
            response.setReason(result.getDeniedReason().name());
        }
        return response;
    }
}
