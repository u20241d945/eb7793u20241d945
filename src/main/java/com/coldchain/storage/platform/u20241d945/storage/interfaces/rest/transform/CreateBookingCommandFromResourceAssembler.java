package com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.transform;



import com.coldchain.storage.platform.u20241d945.storage.application.commands.CreateBookingCommand;
import com.coldchain.storage.platform.u20241d945.storage.domain.exceptions.InvalidBookingException;
import com.coldchain.storage.platform.u20241d945.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.resources.CreateBookingResource;

import java.time.LocalDateTime;
import java.time.chrono.IsoEra;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoField;
import java.util.Locale;

/** Converts HTTP strings to the command's enum and strict local date-time. */
public final class CreateBookingCommandFromResourceAssembler {
    static final DateTimeFormatter TIMESTAMP_FORMAT = new DateTimeFormatterBuilder()
            .appendValue(ChronoField.YEAR_OF_ERA, 4)
            .appendPattern("-MM-dd HH:mm:ss")
            .parseDefaulting(ChronoField.ERA, IsoEra.CE.getValue())
            .toFormatter(Locale.ROOT)
            .withResolverStyle(ResolverStyle.STRICT);

    private CreateBookingCommandFromResourceAssembler() {
    }

    public static CreateBookingCommand toCommand(CreateBookingResource resource) {
        return new CreateBookingCommand(resource.roomCode(), resource.amount(), parseType(resource.bookingStatus()),
                parseGeneratedAt(resource.generatedAt()));
    }

    private static BookingStatus parseType(String value) {
        try {
            return BookingStatus.valueOf(value);
        } catch (IllegalArgumentException invalidType) {
            throw new InvalidBookingException("bookingStatus", "validation.bookingStatus.value");
        }
    }

    private static LocalDateTime parseGeneratedAt(String value) {
        try {
            return LocalDateTime.parse(value, TIMESTAMP_FORMAT);
        } catch (DateTimeParseException invalidDate) {
            throw new InvalidBookingException("generatedAt", "validation.generatedAt.format");
        }
    }
}
