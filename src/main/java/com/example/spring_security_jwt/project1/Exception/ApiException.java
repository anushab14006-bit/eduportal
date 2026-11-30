package com.example.spring_security_jwt.project1.Exception;

import org.springframework.http.HttpStatus;

/** An error we expect and want to show to the client with a specific HTTP status. */
public class ApiException extends RuntimeException {

    private final HttpStatus status;

    public ApiException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
