package com.mojodojo.app.event.application;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mojodojo.app.event.domain.model.Event;
import com.mojodojo.app.event.infrastructure.repository.EventRepository;
import com.mojodojo.app.event.presentation.EventDTO;

@Service
public class EventApplicationService {
    private final EventRepository repository;

    public EventApplicationService(EventRepository repository) {
        this.repository = repository;
    }

    public Event create(EventDTO request) {
        Event event = new Event(
                request.name(),
                request.info(),
                request.startDate(),
                request.endDate(),
                request.eventFees());

        return repository.save(event);
    }

    public List<Event> getAll() {
        return repository.findAll();
    }

    public Event getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
    }

    public Event update(Long id, EventDTO request) {
        Event event = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));

        event.setName(request.name());
        event.setInfo(request.info());
        event.setStartDate(request.startDate());
        event.setEndDate(request.endDate());
        event.setEventFees(request.eventFees());

        return repository.save(event);
    }

    public void delete(Long id) {
        Event event = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));

        repository.delete(event);
    }

}
