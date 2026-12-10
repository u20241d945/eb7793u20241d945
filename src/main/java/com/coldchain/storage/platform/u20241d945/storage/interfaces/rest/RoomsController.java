package com.coldchain.storage.platform.u20241d945.storage.interfaces.rest;


import com.coldchain.storage.platform.u20241d945.storage.application.queries.GetAllRoomsQuery;
import com.coldchain.storage.platform.u20241d945.storage.application.queryservices.RoomQueryService;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.resources.RoomResource;
import com.coldchain.storage.platform.u20241d945.storage.interfaces.rest.transform.RoomResourceFromAggregateAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Exposes the cold rooms. */
@RestController
@RequestMapping("/api/v1/cold-rooms")
@RequiredArgsConstructor
@Tag(name = "Rooms", description = "Cold Rooms")
public class RoomsController {
    private final RoomQueryService queryService;

    /** @return coold rooms ordered by identifier */
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "List rooms", description = "Returns in order")
    @Parameter(name = "Accept-Language", in = ParameterIn.HEADER, description = "Language for problem responses",
            schema = @Schema(defaultValue = "en", allowableValues = {"en", "en-US", "es", "es-PE"}))
    @ApiResponse(responseCode = "200", description = "Room collection", useReturnTypeSchema = true)
    @ApiResponse(responseCode = "500", description = "Unexpected server error",
            content = @Content(mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                    schema = @Schema(implementation = ProblemDetail.class)))
    public List<RoomResource> getAllRooms() {
        return queryService.handle(new GetAllRoomsQuery()).stream()
                .map(RoomResourceFromAggregateAssembler::toResource)
                .toList();
    }
}
