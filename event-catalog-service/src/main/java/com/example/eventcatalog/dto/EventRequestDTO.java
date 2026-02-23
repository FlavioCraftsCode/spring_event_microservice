package com.example.eventcatalog.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EventRequestDTO(
        @NotBlank(message = "O nome não pode estar vazio")
        String name,

        @NotBlank(message = "A localização é obrigatória")
        String location,

        @NotNull(message = "A data é obrigatória")
        @Future(message = "A data deve ser futura")
        LocalDate date,

        @NotNull(message = "O preço é obrigatório")
        @PositiveOrZero(message = "O preço não pode ser negativo")
        BigDecimal price,

        @NotNull(message = "A capacidade é obrigatória")
        @Min(value = 1, message = "A capacidade mínima é 1")
        Integer capacity,

        String description
) {}
