package com.wu.era.service.eventsync.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorEventSyncResponse {

    private KafkaErrorEvent errorEvent;
    private StatusEnum kafkaHeader;
}
