package com.ferrazarrudajose.msbookmanager.domain.exception.handler;

public record ErrorResponse(int status, String message, String timestamp) {
}
