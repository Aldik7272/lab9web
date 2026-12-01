package kz.iitu.event_registration_api.repository;

import kz.iitu.event_registration_api.model.EventInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventInfo, Long> {
}