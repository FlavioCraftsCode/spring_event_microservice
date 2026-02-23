package com.example.eventcatalog.dto;

import com.example.eventcatalog.model.Event;
import java.math.BigDecimal; // Importe o BigDecimal
import java.time.LocalDate;

public record EventResponseDTO(
        Long id,
        String name,
        String location,
        LocalDate date,
        BigDecimal price,
        Integer capacity,
        String description
) {
    public EventResponseDTO(Event event) {
        this(
                event.getId(),
                event.getName(),
                event.getLocation(),
                event.getDate(),
                event.getPrice(),
                event.getCapacity(),
                event.getDescription()
        );
    }
}
