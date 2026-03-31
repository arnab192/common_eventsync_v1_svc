package com.wu.era.service.eventsync.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wu.era.service.eventsync.model.BusinessEventSyncRequest;
import com.wu.era.service.eventsync.model.KafkaHeader;
import com.wu.era.service.eventsync.service.EventSyncService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.bean.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BusinessEventController.class)
class BusinessEventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EventSyncService eventSyncService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void publishBusinessEvent_shouldReturn202AndSuccessStatus() throws Exception {
        doNothing().when(eventSyncService).saveBusinessEvent(any(BusinessEventSyncRequest.class));

        KafkaHeader header = new KafkaHeader();
        header.setCorrelationId("abc-123");
        header.setEventType("ORDER_CREATED");
        header.setServiceId("order-service");

        BusinessEventSyncRequest request = new BusinessEventSyncRequest();
        request.setBusinessEvent("{\"orderId\":\"12345\"}");
        request.setKafkaHeader(header);

        mockMvc.perform(post("/v1/com/businessevents")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.kafkaBusinessEvent").value("{\"orderId\":\"12345\"}"));

        verify(eventSyncService).saveBusinessEvent(any(BusinessEventSyncRequest.class));
    }

    @Test
    void publishBusinessEvent_shouldReturn400ForInvalidBody() throws Exception {
        mockMvc.perform(post("/v1/com/businessevents")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(""))
                .andExpect(status().isBadRequest());
    }
}
