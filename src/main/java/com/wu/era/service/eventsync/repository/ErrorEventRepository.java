package com.wu.era.service.eventsync.repository;

import com.wu.era.service.eventsync.entity.ErrorEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ErrorEventRepository extends JpaRepository<ErrorEvent, String> {
}
