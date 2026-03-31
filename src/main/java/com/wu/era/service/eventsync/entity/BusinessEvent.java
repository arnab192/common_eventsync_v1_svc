package com.wu.era.service.eventsync.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "business_event", schema = "public")
public class BusinessEvent {

    @Id
    @Column(name = "correlation_id", nullable = false)
    private String correlationId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "eventdata", columnDefinition = "jsonb")
    private String eventdata;

    @Column(name = "create_date", nullable = false, updatable = false)
    private LocalDateTime createDate;
}
