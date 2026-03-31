package com.wu.era.service.eventsync.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class KafkaHeader {

    private String eventType;
    private String serviceId;
    private String serviceAction;
    private String correlationId;
    private String externalRefId;
    private String tenantId;
    private String apiKey;
    private String authPrincipal;
}
