package com.wu.era.service.eventsync.repository;

import com.wu.era.service.eventsync.entity.BusinessEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusinessEventRepository extends JpaRepository<BusinessEvent, String> {
}
