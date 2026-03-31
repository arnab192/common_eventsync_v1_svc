package com.wu.era.service.eventsync.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wu.era.service.eventsync.entity.BusinessEvent;
import com.wu.era.service.eventsync.entity.ErrorEvent;
import com.wu.era.service.eventsync.model.BusinessEventSyncRequest;
import com.wu.era.service.eventsync.model.ErrorEventSyncRequest;
import com.wu.era.service.eventsync.repository.BusinessEventRepository;
import com.wu.era.service.eventsync.repository.ErrorEventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventSyncService {

    private final BusinessEventRepository businessEventRepository;
    private final ErrorEventRepository errorEventRepository;
    private final ObjectMapper objectMapper;

    public void saveBusinessEvent(BusinessEventSyncRequest request) {
        log.info("Saving business event to database for correlationId: {}",
                request.getKafkaHeader().getCorrelationId());

        BusinessEvent entity = new BusinessEvent();
        entity.setCorrelationId(request.getKafkaHeader().getCorrelationId());
        entity.setEventdata(toJson(request));
        entity.setCreateDate(LocalDateTime.now());

        businessEventRepository.save(entity);

        log.info("Business event saved successfully for correlationId: {}",
                request.getKafkaHeader().getCorrelationId());
    }

    public void saveErrorEvent(ErrorEventSyncRequest request) {
        log.info("Saving error event to database for correlationId: {}",
                request.getKafkaHeader().getCorrelationId());

        ErrorEvent entity = new ErrorEvent();
        entity.setCorrelationId(request.getKafkaHeader().getCorrelationId());
        entity.setEventdata(toJson(request));
        entity.setCreateDate(LocalDateTime.now());

        errorEventRepository.save(entity);

        log.info("Error event saved successfully for correlationId: {}",
                request.getKafkaHeader().getCorrelationId());
    }

    private String toJson(Object object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            log.error("Failed to convert object to JSON", e);
            throw new RuntimeException("Failed to convert object to JSON", e);
        }
    }
}
