package com.wu.era.service.eventsync.entity;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class EntityTest {

    @Test
    void testBusinessEventEntity() {
        BusinessEvent entity = new BusinessEvent();
        LocalDateTime now = LocalDateTime.now();

        entity.setCorrelationId("corr-123");
        entity.setEventdata("{\"key\":\"value\"}");
        entity.setCreateDate(now);

        assertEquals("corr-123", entity.getCorrelationId());
        assertEquals("{\"key\":\"value\"}", entity.getEventdata());
        assertEquals(now, entity.getCreateDate());
    }

    @Test
    void testErrorEventEntity() {
        ErrorEvent entity = new ErrorEvent();
        LocalDateTime now = LocalDateTime.now();

        entity.setCorrelationId("err-456");
        entity.setEventdata("{\"error\":\"test\"}");
        entity.setCreateDate(now);

        assertEquals("err-456", entity.getCorrelationId());
        assertEquals("{\"error\":\"test\"}", entity.getEventdata());
        assertEquals(now, entity.getCreateDate());
    }
}
