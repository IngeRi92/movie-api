package com.example.movies_api.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public static ResourceNotFoundException forId(String resourceName, Object id) {
        return new ResourceNotFoundException(
            resourceName + " not found with id: " + id
        );
    }
}
