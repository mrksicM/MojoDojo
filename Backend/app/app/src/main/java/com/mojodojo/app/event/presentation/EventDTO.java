package com.mojodojo.app.event.presentation;

import java.time.LocalDateTime;
import java.util.List;

public record EventDTO(
        String name,
        String info,
        LocalDateTime startDate,
        LocalDateTime endDate,
        List<Integer> eventFees) {

}
