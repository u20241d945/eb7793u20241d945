package com.coldchain.storage.platform.u20241d945.storage.interfaces.rest;


import com.coldchain.storage.platform.u20241d945.shared.interfaces.rest.LocalizedProblems;
import com.coldchain.storage.platform.u20241d945.storage.application.exceptions.RoomNotFoundException;
import com.coldchain.storage.platform.u20241d945.storage.domain.exceptions.InvalidBookingException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

/** Maps booking validation and storage lookup failures to localized HTTP responses. */
@RestControllerAdvice(assignableTypes = BookingsController.class)
@Order(Ordered.HIGHEST_PRECEDENCE)
@RequiredArgsConstructor
public class BookingsExceptionHandler {
    private final LocalizedProblems problems;

    @ExceptionHandler(RoomNotFoundException.class)
    public ProblemDetail handleMissingProduct(RoomNotFoundException exception) {
        return problems.create(HttpStatus.NOT_FOUND, "problem.roomNotFound", exception.getRoomCode());
    }

    @ExceptionHandler(InvalidBookingException.class)
    public ProblemDetail handleInvalidOperation(InvalidBookingException exception) {
        var violation = new LocalizedProblems.FieldViolation(exception.getField(), problems.message(exception.getMessageCode()));
        return problems.validation(List.of(violation));
    }
}
