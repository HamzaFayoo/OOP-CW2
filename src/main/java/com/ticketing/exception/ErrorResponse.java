package com.ticketing.exception;

public record ErrorResponse(int status, String message) {
}