package com.wu.era.service.eventsync.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    @Test
    void testBusinessEventSyncRequest() {
        BusinessEventSyncRequest request = new BusinessEventSyncRequest();
        KafkaHeader header = new KafkaHeader();
        header.setCorrelationId("corr-1");

        request.setBusinessEvent("{\"key\":\"value\"}");
        request.setKafkaHeader(header);

        assertEquals("{\"key\":\"value\"}", request.getBusinessEvent());
        assertEquals("corr-1", request.getKafkaHeader().getCorrelationId());
        assertNotNull(request.toString());
    }

    @Test
    void testBusinessEventSyncResponse() {
        BusinessEventSyncResponse response = new BusinessEventSyncResponse();
        response.setStatus(StatusEnum.SUCCESS);
        response.setKafkaBusinessEvent("event-data");

        assertEquals(StatusEnum.SUCCESS, response.getStatus());
        assertEquals("event-data", response.getKafkaBusinessEvent());
    }

    @Test
    void testErrorEventSyncRequest() {
        ErrorEventSyncRequest request = new ErrorEventSyncRequest();
        KafkaErrorEvent errorEvent = new KafkaErrorEvent();
        KafkaHeader header = new KafkaHeader();

        request.setErrorEvent(errorEvent);
        request.setKafkaHeader(header);

        assertNotNull(request.getErrorEvent());
        assertNotNull(request.getKafkaHeader());
        assertNotNull(request.toString());
    }

    @Test
    void testErrorEventSyncResponse() {
        ErrorEventSyncResponse response = new ErrorEventSyncResponse();
        KafkaErrorEvent errorEvent = new KafkaErrorEvent();

        response.setErrorEvent(errorEvent);
        response.setKafkaHeader(StatusEnum.FAILURE);

        assertNotNull(response.getErrorEvent());
        assertEquals(StatusEnum.FAILURE, response.getKafkaHeader());
    }

    @Test
    void testKafkaHeader() {
        KafkaHeader header = new KafkaHeader();
        header.setEventType("ORDER_CREATED");
        header.setServiceId("order-service");
        header.setServiceAction("CREATE");
        header.setCorrelationId("abc-123");
        header.setExternalRefId("EXT-789");
        header.setTenantId("TENANT-001");
        header.setApiKey("api-key");
        header.setAuthPrincipal("user@example.com");

        assertEquals("ORDER_CREATED", header.getEventType());
        assertEquals("order-service", header.getServiceId());
        assertEquals("CREATE", header.getServiceAction());
        assertEquals("abc-123", header.getCorrelationId());
        assertEquals("EXT-789", header.getExternalRefId());
        assertEquals("TENANT-001", header.getTenantId());
        assertEquals("api-key", header.getApiKey());
        assertEquals("user@example.com", header.getAuthPrincipal());
        assertNotNull(header.toString());
    }

    @Test
    void testKafkaErrorEvent() {
        KafkaErrorEvent event = new KafkaErrorEvent();
        event.setErrorCode("ERR-001");
        event.setErrorMessage("Error occurred");
        event.setStackTrace("java.lang.Exception");
        event.setPriority("P1");
        event.setEmailTo("alerts@example.com");
        event.setErrorName("TestError");
        event.setErrorType("RUNTIME");
        event.setHttpStatusCode("500");

        assertEquals("ERR-001", event.getErrorCode());
        assertEquals("Error occurred", event.getErrorMessage());
        assertEquals("java.lang.Exception", event.getStackTrace());
        assertEquals("P1", event.getPriority());
        assertEquals("alerts@example.com", event.getEmailTo());
        assertEquals("TestError", event.getErrorName());
        assertEquals("RUNTIME", event.getErrorType());
        assertEquals("500", event.getHttpStatusCode());
        assertNotNull(event.toString());
    }

    @Test
    void testStatusEnum() {
        assertEquals(3, StatusEnum.values().length);
        assertEquals(StatusEnum.SUCCESS, StatusEnum.valueOf("SUCCESS"));
        assertEquals(StatusEnum.FAILURE, StatusEnum.valueOf("FAILURE"));
        assertEquals(StatusEnum.PENDING, StatusEnum.valueOf("PENDING"));
    }
}
