package com.wu.era.service.eventsync.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BusinessEventSyncResponse {

    private StatusEnum status;
    private String kafkaBusinessEvent;
}
