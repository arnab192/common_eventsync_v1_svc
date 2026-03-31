package com.wu.era.service.eventsync.controller;

import com.wu.era.service.eventsync.model.ErrorEventSyncRequest;
import com.wu.era.service.eventsync.model.ErrorEventSyncResponse;
import com.wu.era.service.eventsync.model.StatusEnum;
import com.wu.era.service.eventsync.service.EventSyncService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v1/com")
@RequiredArgsConstructor
@Tag(name = "Error Events", description = "Publish error events to Kafka")
public class ErrorEventController {

    private final EventSyncService eventSyncService;

    @PostMapping("/errorevents")
    @Operation(summary = "Publish an error event",
               description = "Accepts an error event payload and publishes it to the Kafka error events topic.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK - Error event published successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request - Invalid request body or validation failure"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    public ResponseEntity<ErrorEventSyncResponse> publishErrorEvent(
            @RequestBody ErrorEventSyncRequest request) {

        log.info("Received error event request: {}", request);

        eventSyncService.saveErrorEvent(request);

        ErrorEventSyncResponse response = new ErrorEventSyncResponse();
        response.setErrorEvent(request.getErrorEvent());
        response.setKafkaHeader(StatusEnum.SUCCESS);

        return ResponseEntity.ok(response);
    }
}
