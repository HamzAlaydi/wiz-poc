package com.wizjobs.aipoc.exception;

import java.io.Serial;

public class NotFoundException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = -4622725195000171689L;

    public NotFoundException(String message) {
        super(message);
    }
}