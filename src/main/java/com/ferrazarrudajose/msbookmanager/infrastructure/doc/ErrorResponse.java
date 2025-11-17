package com.ferrazarrudajose.msbookmanager.infrastructure.doc;

import java.time.Instant;

public record ErrorResponse(
        int status,
        String message,
        Instant timestamp
) {
}
