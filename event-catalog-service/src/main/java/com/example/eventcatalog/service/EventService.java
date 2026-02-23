package com.example.eventcatalog.service;

import com.example.eventcatalog.dto.EventRequestDTO;
import com.example.eventcatalog.dto.EventResponseDTO;
import com.example.eventcatalog.model.Event;
import com.example.eventcatalog.repository.EventRepository;
import lombok.extern.slf4j.Slf4j; // Importação para o sistema de logs
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Transactional(readOnly = true)
    public Page<EventResponseDTO> findAll(Pageable pageable) {
        log.info("Buscando página de eventos: {}", pageable);
        return eventRepository.findAll(pageable)
                .map(EventResponseDTO::new);
    }

    @Transactional(readOnly = true)
    public EventResponseDTO findById(Long id) {
        log.info("Buscando evento por ID: {}", id);
        return eventRepository.findById(id)
                .map(EventResponseDTO::new)
                .orElseThrow(() -> {
                    log.error("Evento não encontrado com o ID: {}", id);
                    return new RuntimeException("Evento não encontrado com o ID: " + id);
                });
    }

    @Transactional
    public EventResponseDTO create(EventRequestDTO dto) {
        log.info("Iniciando criação de novo evento: {}", dto.name());

        Event event = new Event();
        convertToEntity(dto, event);

        Event savedEvent = eventRepository.save(event);
        log.info("Evento criado com sucesso! ID gerado: {}", savedEvent.getId());

        return new EventResponseDTO(savedEvent);
    }

    @Transactional
    public EventResponseDTO update(Long id, EventRequestDTO dto) {
        log.info("Atualizando evento ID: {}", id);

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Falha na atualização: ID {} não existe.", id);
                    return new RuntimeException("Evento não encontrado com o ID: " + id);
                });

        convertToEntity(dto, event);
        Event updatedEvent = eventRepository.save(event);
        log.info("Evento ID {} atualizado com sucesso.", id);

        return new EventResponseDTO(updatedEvent);
    }

    @Transactional
    public void delete(Long id) {
        log.warn("Tentativa de exclusão do evento ID: {}", id);

        if (!eventRepository.existsById(id)) {
            log.error("Exclusão abortada: Evento ID {} não encontrado.", id);
            throw new RuntimeException("Evento não encontrado com o ID: " + id);
        }

        eventRepository.deleteById(id);
        log.info("Evento ID {} removido com sucesso.", id);
    }

    private void convertToEntity(EventRequestDTO dto, Event event) {
        event.setName(dto.name());
        event.setLocation(dto.location());
        event.setDate(dto.date());
        event.setPrice(dto.price());
        event.setCapacity(dto.capacity());
        event.setDescription(dto.description());
    }
}