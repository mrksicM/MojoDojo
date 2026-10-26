package com.mojodojo.app.event.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mojodojo.app.event.domain.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}