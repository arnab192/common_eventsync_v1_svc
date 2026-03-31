package com.wu.era.service.eventsync.controller;

import com.wu.era.service.eventsync.model.BusinessEventSyncRequest;
import com.wu.era.service.eventsync.model.BusinessEventSyncResponse;
import com.wu.era.service.eventsync.model.StatusEnum;
import com.wu.era.service.eventsync.service.EventSyncService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v1/com")
@RequiredArgsConstructor
@Tag(name = "Business Events", description = "Publish business events to Kafka")
public class BusinessEventController {

    private final EventSyncService eventSyncService;

    @PostMapping("/businessevents")
    @Operation(summary = "Publish a business event",
               description = "Accepts a business event payload and publishes it to the Kafka business events topic.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Accepted - Business event accepted for publishing"),
            @ApiResponse(responseCode = "400", description = "Bad Request - Invalid request body or validation failure"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    public ResponseEntity<BusinessEventSyncResponse> publishBusinessEvent(
            @RequestBody BusinessEventSyncRequest request) {

        log.info("Received business event request: {}", request);

        eventSyncService.saveBusinessEvent(request);

        BusinessEventSyncResponse response = new BusinessEventSyncResponse();
        response.setStatus(StatusEnum.SUCCESS);
        response.setKafkaBusinessEvent(request.getBusinessEvent());

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }
}
