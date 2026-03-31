package com.wu.era.service.eventsync.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wu.era.service.eventsync.model.ErrorEventSyncRequest;
import com.wu.era.service.eventsync.model.KafkaErrorEvent;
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

@WebMvcTest(ErrorEventController.class)
class ErrorEventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EventSyncService eventSyncService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void publishErrorEvent_shouldReturn200AndSuccessStatus() throws Exception {
        doNothing().when(eventSyncService).saveErrorEvent(any(ErrorEventSyncRequest.class));

        KafkaHeader header = new KafkaHeader();
        header.setCorrelationId("err-456");
        header.setEventType("ERROR_EVENT");
        header.setServiceId("payment-service");

        KafkaErrorEvent errorEvent = new KafkaErrorEvent();
        errorEvent.setErrorCode("ERR-001");
        errorEvent.setErrorMessage("Null pointer exception");
        errorEvent.setPriority("P1");
        errorEvent.setErrorName("PaymentProcessingError");
        errorEvent.setErrorType("RUNTIME");
        errorEvent.setHttpStatusCode("500");

        ErrorEventSyncRequest request = new ErrorEventSyncRequest();
        request.setErrorEvent(errorEvent);
        request.setKafkaHeader(header);

        mockMvc.perform(post("/v1/com/errorevents")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.kafkaHeader").value("SUCCESS"))
                .andExpect(jsonPath("$.errorEvent.ErrorCode").value("ERR-001"));

        verify(eventSyncService).saveErrorEvent(any(ErrorEventSyncRequest.class));
    }

    @Test
    void publishErrorEvent_shouldReturn400ForInvalidBody() throws Exception {
        mockMvc.perform(post("/v1/com/errorevents")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(""))
                .andExpect(status().isBadRequest());
    }
}
