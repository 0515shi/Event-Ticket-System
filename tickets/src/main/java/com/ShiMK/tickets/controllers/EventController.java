package com.ShiMK.tickets.controllers;

import com.ShiMK.tickets.domain.CreateEventByUserReqVo;
import com.ShiMK.tickets.domain.dtos.*;
import com.ShiMK.tickets.domain.entities.EventInfo;
import com.ShiMK.tickets.mappers.EventMapper;
import com.ShiMK.tickets.services.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    @Autowired
    private final EventMapper eventMapper;

    @Autowired
    private final EventService eventService;

    @PostMapping(value = "createEvent")
    public ResponseEntity<CreateEventResDto> createEvent(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateEventReqDto createEventReqDto
            ){

        CreateEventByUserReqVo createEventByUserReqVo = eventMapper.fromDto(createEventReqDto); // map to Vo for service layer
        UUID userId = UUID.fromString(jwt.getSubject());

        EventInfo createdEvent = eventService.createEvent(userId,createEventByUserReqVo);
        CreateEventResDto createEventResDto = eventMapper.toDto(createdEvent);

        return new ResponseEntity<>(createEventResDto, HttpStatus.CREATED); // return response body of createEventResDto, and a status of 201
    }

    @GetMapping(value = "listEvent")
    public ResponseEntity<Page<ListEventResDto>> listEvent(
            @AuthenticationPrincipal Jwt jwt,
            Pageable pageable
    ){

        UUID userId = UUID.fromString(jwt.getSubject()); // get organizerId

        Page<EventInfo> events = eventService.listEventsForOrganizer(userId, pageable);

        return ResponseEntity.ok(
                events.map(event -> eventMapper.toListEventResDto(event))
        );

    }

    @GetMapping(value = "/{eventId}")
    public ResponseEntity<GetEventResDto> getEvent(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable String eventId
    ){
        UUID userId = UUID.fromString(jwt.getSubject()); // get organizerId
        UUID eId = UUID.fromString(eventId);
        System.out.println(eId); // ok

        return eventService.getEventForOrganizer(eId, userId)
                .map(eventInfo -> eventMapper.toGetEventResDto(eventInfo))
                .map(dto -> ResponseEntity.ok(dto))
                .orElse(ResponseEntity.notFound().build());

    }








}
