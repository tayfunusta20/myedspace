package com.myedspace.demo.domain.service;

import com.myedspace.demo.api.dto.AccessDeniedReason;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class AccessResult {
    private final boolean allowed;
    private final AccessDeniedReason deniedReason;

    public static AccessResult allowed() {
        return new AccessResult(true, null);
    }

    public static AccessResult denied(AccessDeniedReason reason) {
        return new AccessResult(false, reason);
    }
}
