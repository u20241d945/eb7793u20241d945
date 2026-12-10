package com.coldchain.storage.platform.u20241d945.storage.interfaces.rest;



import com.coldchain.storage.platform.u20241d945.storage.application.commandservices.BookingCommandService;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.resources.CreateBookingResource;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.resources.BookingResource;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.transform.CreateBookingCommandFromResourceAssembler;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.transform.BookingResourceFromAggregateAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;

/** Exposes booking registration as an HTTP write. */
@RestController
@RequestMapping("/api/v1/storage-bookings")
@RequiredArgsConstructor
@Tag(name = "Bookings", description = "Bookings registered for storage bookings rooms")
public class BookingsController {
    private final BookingCommandService commandService;

    /**
     * Registers a booking and returns its persisted representation.
     *
     * @param resource the requested booking
     * @return the registered booking with its ID and audit timestamps
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Register an booking", description = "Records an booking")
    @Parameter(name = "Accept-Language", in = ParameterIn.HEADER, description = "Language for problem responses",
            schema = @Schema(defaultValue = "en", allowableValues = {"en", "en-US", "es", "es-PE"}))
    @ApiResponse(responseCode = "201", description = "Operation registered", useReturnTypeSchema = true)
    @ApiResponse(responseCode = "400", description = "Malformed JSON or invalid field values",
            content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "404", description = "Room code does not exist",
            content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "500", description = "Unexpected server error",
            content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)))
    public BookingResource createOperation(@Valid @RequestBody CreateBookingResource resource) {
        var command = CreateBookingCommandFromResourceAssembler.toCommand(resource);
        return BookingResourceFromAggregateAssembler.toResource(commandService.handle(command));
    }
}
