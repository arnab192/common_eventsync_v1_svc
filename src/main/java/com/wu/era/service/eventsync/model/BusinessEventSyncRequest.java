package com.wu.era.service.eventsync.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BusinessEventSyncRequest {

    private String businessEvent;
    private KafkaHeader kafkaHeader;
}
