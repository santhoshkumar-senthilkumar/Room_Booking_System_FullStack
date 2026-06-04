package com.roombooking.exception;

/**
 * Custom exception thrown when a resource (User, Room, Booking) is not found.
 * Extends RuntimeException so we don't have to declare it in method signatures.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
