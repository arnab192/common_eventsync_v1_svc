package com.wu.era.service.eventsync.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class KafkaErrorEvent {

    @JsonProperty("ErrorCode")
    private String errorCode;

    @JsonProperty("ErrorMessage")
    private String errorMessage;

    @JsonProperty("StackTrace")
    private String stackTrace;

    @JsonProperty("Priority")
    private String priority;

    @JsonProperty("EmailTo")
    private String emailTo;

    @JsonProperty("ErrorName")
    private String errorName;

    @JsonProperty("ErrorType")
    private String errorType;

    @JsonProperty("HttpStatusCode")
    private String httpStatusCode;
}
