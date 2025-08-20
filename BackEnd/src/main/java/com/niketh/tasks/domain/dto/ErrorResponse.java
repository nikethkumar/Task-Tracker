package com.niketh.tasks.domain.dto;

public record ErrorResponse(int status, String message, String details) {

}
