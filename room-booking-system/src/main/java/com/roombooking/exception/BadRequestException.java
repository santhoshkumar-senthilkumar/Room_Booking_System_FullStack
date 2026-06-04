package com.roombooking.exception;

/** Thrown when the request is invalid (e.g., email already exists, room unavailable) */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
