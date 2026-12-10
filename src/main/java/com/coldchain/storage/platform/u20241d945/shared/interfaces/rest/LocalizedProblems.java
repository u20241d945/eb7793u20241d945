package com.coldchain.storage.platform.u20241d945.shared.interfaces.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Component;

import java.util.List;

/** Builds consistent localized problem responses for the API. */
@Component
@RequiredArgsConstructor
public class LocalizedProblems {
    private final MessageSource messages;

    /**
     * Localizes the title and detail of an HTTP problem using the current request locale.
     *
     * @param status the HTTP status
     * @param detailCode the message key for the detail
     * @param arguments values interpolated into the detail message
     * @return the localized problem
     */
    public ProblemDetail create(HttpStatusCode status, String detailCode, Object... arguments) {
        var problem = ProblemDetail.forStatusAndDetail(status, message(detailCode, arguments));
        var titleCode = "problem.title." + status.value();
        var locale = LocaleContextHolder.getLocale();
        problem.setTitle(messages.getMessage(titleCode, null, message("problem.title.default"), locale));
        return problem;
    }

    public ProblemDetail validation(List<FieldViolation> violations) {
        var problem = create(HttpStatus.BAD_REQUEST, "problem.validation");
        problem.setProperty("violations", violations);
        return problem;
    }

    public String message(String code, Object... arguments) {
        return messages.getMessage(code, arguments, LocaleContextHolder.getLocale());
    }

    /** Identifies a request field and the reason it was rejected. */
    public record FieldViolation(String field, String message) {
    }
}
