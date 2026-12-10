package com.coldchain.storage.platform.u20241d945.storage.domain.exceptions;

import lombok.Getter;

/** Identifies a rejected field and the message to resolve at the HTTP boundary. */
@Getter
public class InvalidOperationException extends RuntimeException {
    private final String field;
    private final String messageCode;

    public InvalidOperationException(String field, String messageCode) {
        super(messageCode);
        this.field = field;
        this.messageCode = messageCode;
    }
}
