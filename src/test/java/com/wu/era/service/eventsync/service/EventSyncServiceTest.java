package com.wu.era.service.eventsync.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wu.era.service.eventsync.entity.BusinessEvent;
import com.wu.era.service.eventsync.entity.ErrorEvent;
import com.wu.era.service.eventsync.model.*;
import com.wu.era.service.eventsync.repository.BusinessEventRepository;
import com.wu.era.service.eventsync.repository.ErrorEventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventSyncServiceTest {

    @Mock
    private BusinessEventRepository businessEventRepository;

    @Mock
    private ErrorEventRepository errorEventRepository;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private EventSyncService eventSyncService;

    private BusinessEventSyncRequest businessRequest;
    private ErrorEventSyncRequest errorRequest;

    @BeforeEach
    void setUp() {
        KafkaHeader header = new KafkaHeader();
        header.setCorrelationId("test-correlation-123");
        header.setEventType("ORDER_CREATED");
        header.setServiceId("order-service");
        header.setServiceAction("CREATE");
        header.setExternalRefId("EXT-789");
        header.setTenantId("TENANT-001");
        header.setApiKey("api-key-value");
        header.setAuthPrincipal("user@example.com");

        businessRequest = new BusinessEventSyncRequest();
        businessRequest.setBusinessEvent("{\"orderId\":\"12345\"}");
        businessRequest.setKafkaHeader(header);

        KafkaErrorEvent kafkaErrorEvent = new KafkaErrorEvent();
        kafkaErrorEvent.setErrorCode("ERR-001");
        kafkaErrorEvent.setErrorMessage("Null pointer exception");
        kafkaErrorEvent.setStackTrace("java.lang.NullPointerException");
        kafkaErrorEvent.setPriority("P1");
        kafkaErrorEvent.setEmailTo("alerts@example.com");
        kafkaErrorEvent.setErrorName("PaymentProcessingError");
        kafkaErrorEvent.setErrorType("RUNTIME");
        kafkaErrorEvent.setHttpStatusCode("500");

        KafkaHeader errorHeader = new KafkaHeader();
        errorHeader.setCorrelationId("error-correlation-456");
        errorHeader.setEventType("ERROR_EVENT");
        errorHeader.setServiceId("payment-service");
        errorHeader.setServiceAction("PROCESS_PAYMENT");

        errorRequest = new ErrorEventSyncRequest();
        errorRequest.setErrorEvent(kafkaErrorEvent);
        errorRequest.setKafkaHeader(errorHeader);
    }

    @Test
    void saveBusinessEvent_shouldSaveEntityWithCorrectFields() throws JsonProcessingException {
        when(objectMapper.writeValueAsString(any())).thenReturn("{\"businessEvent\":\"test\"}");
        when(businessEventRepository.save(any(BusinessEvent.class))).thenAnswer(i -> i.getArgument(0));

        eventSyncService.saveBusinessEvent(businessRequest);

        ArgumentCaptor<BusinessEvent> captor = ArgumentCaptor.forClass(BusinessEvent.class);
        verify(businessEventRepository, times(1)).save(captor.capture());

        BusinessEvent saved = captor.getValue();
        assertEquals("test-correlation-123", saved.getCorrelationId());
        assertEquals("{\"businessEvent\":\"test\"}", saved.getEventdata());
        assertNotNull(saved.getCreateDate());
    }

    @Test
    void saveErrorEvent_shouldSaveEntityWithCorrectFields() throws JsonProcessingException {
        when(objectMapper.writeValueAsString(any())).thenReturn("{\"errorEvent\":\"test\"}");
        when(errorEventRepository.save(any(ErrorEvent.class))).thenAnswer(i -> i.getArgument(0));

        eventSyncService.saveErrorEvent(errorRequest);

        ArgumentCaptor<ErrorEvent> captor = ArgumentCaptor.forClass(ErrorEvent.class);
        verify(errorEventRepository, times(1)).save(captor.capture());

        ErrorEvent saved = captor.getValue();
        assertEquals("error-correlation-456", saved.getCorrelationId());
        assertEquals("{\"errorEvent\":\"test\"}", saved.getEventdata());
        assertNotNull(saved.getCreateDate());
    }

    @Test
    void saveBusinessEvent_shouldThrowRuntimeExceptionOnJsonError() throws JsonProcessingException {
        when(objectMapper.writeValueAsString(any())).thenThrow(new JsonProcessingException("error") {});

        assertThrows(RuntimeException.class, () -> eventSyncService.saveBusinessEvent(businessRequest));
        verify(businessEventRepository, never()).save(any());
    }

    @Test
    void saveErrorEvent_shouldThrowRuntimeExceptionOnJsonError() throws JsonProcessingException {
        when(objectMapper.writeValueAsString(any())).thenThrow(new JsonProcessingException("error") {});

        assertThrows(RuntimeException.class, () -> eventSyncService.saveErrorEvent(errorRequest));
        verify(errorEventRepository, never()).save(any());
    }
}
