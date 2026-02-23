package com.example.eventcatalog.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal; // IMPORTANTE: Adicionado para compatibilidade
import java.time.LocalDate;

@Entity
@Table(name = "tb_events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    private String name;

    @NotBlank(message = "O local é obrigatório")
    private String location;

    @NotNull(message = "A data é obrigatória")
    @Future(message = "A data deve ser uma data futura")
    private LocalDate date;

    @NotNull(message = "O preço é obrigatório")
    @PositiveOrZero(message = "O preço não pode ser negativo")
    private BigDecimal price; // ALTERADO: De Double para BigDecimal

    @Positive(message = "A capacidade deve ser maior que zero")
    private Integer capacity;

    private String description;
}
