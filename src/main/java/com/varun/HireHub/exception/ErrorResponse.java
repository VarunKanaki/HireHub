package com.varun.HireHub.exception;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Getter
@Builder
public class ErrorResponse {

    private boolean success;

    private int status;

    private String error;

    private String message;
    private String path;
    private LocalDateTime timestamp;
}
