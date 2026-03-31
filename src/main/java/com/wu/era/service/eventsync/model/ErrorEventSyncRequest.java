package com.wu.era.service.eventsync.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ErrorEventSyncRequest {

    private KafkaErrorEvent errorEvent;
    private KafkaHeader kafkaHeader;
}
