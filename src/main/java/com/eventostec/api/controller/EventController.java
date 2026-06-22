package com.eventostec.api.controller;

import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventDetailsDTO;
import com.eventostec.api.domain.event.EventRequestDTO;
import com.eventostec.api.domain.event.EventResponseDTO;
import com.eventostec.api.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/event")
public class EventController {
    @Autowired
    private EventService eventService;
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Event> create(
            @RequestParam("title") String title,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("date") Long date, // Ou LocalDateTime dependendo de como tratou a data
            @RequestParam("city") String city,
            @RequestParam("state") String state,
            @RequestParam("remote") Boolean remote,
            @RequestParam("eventUrl") String eventUrl,
            @RequestParam(value = "image",required = false) MultipartFile image) {

        // Criamos o DTO manualmente a partir dos parâmetros recebidos
        EventRequestDTO body = new EventRequestDTO(title, description, date,city,state, remote,eventUrl, image);

        Event newEvent = this.eventService.createEvent(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(newEvent);
    }

    @GetMapping("/all")
    public ResponseEntity<List<EventResponseDTO>> getEvents(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
        List<EventResponseDTO> allEvents = this.eventService.getEvents(page,size);
        return  ResponseEntity.ok(allEvents);
    }

    @GetMapping
    public  ResponseEntity<List<EventResponseDTO>> getUpcomingEvents(@RequestParam(defaultValue = "0") int page,
                                                                     @RequestParam(defaultValue = "10") int size){
        List<EventResponseDTO> upcomingEvents = this.eventService.getUpcomingEvents(page,size);
        return ResponseEntity.ok(upcomingEvents);
    }
    @GetMapping("/filter")
    public ResponseEntity<List<EventResponseDTO>> getfiltreadEvents(@RequestParam(defaultValue = "0") int page,
                                                                    @RequestParam(defaultValue = "10") int size,
                                                                    @RequestParam(required = false) String title,
                                                                    @RequestParam(required = false) String city,
                                                                    @RequestParam(required = false) String uf,
                                                                    @RequestParam(required = false)  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date startDate,
                                                                    @RequestParam(required = false)  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date enddate){

        List<EventResponseDTO> events = eventService.getFiltredEvents(page,size,title,city,uf, enddate,startDate);
        return ResponseEntity.ok(events);
    }
    @GetMapping("/{eventid}")
    public ResponseEntity<EventDetailsDTO> getEventDetails(@PathVariable UUID eventid){
        EventDetailsDTO eventDetails = this.eventService.getEventDetails(eventid);

        return ResponseEntity.ok(eventDetails);
    }

}
