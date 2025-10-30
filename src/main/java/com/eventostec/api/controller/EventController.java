package com.eventostec.api.controller;

import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventRequestDTO;
import com.eventostec.api.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Event> create(
            @RequestParam("title") String title,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("date") Long date,
            @RequestParam("city") String city,
            @RequestParam(value = "state", required = false) String state, // pode vir vazio
            @RequestParam(value = "uf", required = false) String uf,       // alias aceito
            @RequestParam("remote") Boolean remote,
            @RequestParam("eventUrl") String eventUrl,
            @RequestParam(value = "image", required = false) MultipartFile image
    ) {
        String resolvedState = (state != null && !state.isBlank()) ? state : uf; // usa o que vier
        if (resolvedState == null || resolvedState.isBlank()) {
            return ResponseEntity.badRequest().build(); // ou lance uma exceção customizada
        }

        EventRequestDTO dto = new EventRequestDTO(
                title, description, date, city, resolvedState, remote, eventUrl, image
        );
        Event newEvent = eventService.createEvent(dto);
        return ResponseEntity.ok(newEvent);
    }
}

