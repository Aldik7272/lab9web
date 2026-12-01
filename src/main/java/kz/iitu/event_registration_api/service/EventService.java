package kz.iitu.event_registration_api.service;

import kz.iitu.event_registration_api.model.EventInfo;
import kz.iitu.event_registration_api.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public String getWelcomeMessage() {
        return "Welcome to the Event Registration API";
    }

    public List<EventInfo> getAllEvents() {
        return eventRepository.findAll();
    }

    public Optional<EventInfo> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    public EventInfo createEvent(EventInfo event) {
        validate(event);
        EventInfo toSave = new EventInfo(null, event.getTitle().trim(), event.getLocation().trim());
        return eventRepository.save(toSave);
    }

    public Optional<EventInfo> updateEvent(Long id, EventInfo updated) {
        validate(updated);
        return eventRepository.findById(id).map(existing -> {
            existing.setTitle(updated.getTitle().trim());
            existing.setLocation(updated.getLocation().trim());
            return eventRepository.save(existing);
        });
    }

    public boolean deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            return false;
        }
        eventRepository.deleteById(id);
        return true;
    }

    private void validate(EventInfo event) {
        if (event == null
                || event.getTitle() == null || event.getTitle().trim().isEmpty()
                || event.getLocation() == null || event.getLocation().trim().isEmpty()) {
            throw new IllegalArgumentException("Title and location must not be blank");
        }
    }
}