package com.ShiMK.tickets.services;


import com.ShiMK.tickets.domain.CreateEventByUserReqVo;
import com.ShiMK.tickets.domain.UpdateEventByUserReqVo;
import com.ShiMK.tickets.domain.entities.EventInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;


public interface EventService {
    EventInfo createEvent(UUID organizerId, CreateEventByUserReqVo createEventByUserReqVo);
    Page<EventInfo> listEventsForOrganizer(UUID organizerId, Pageable pageable);
    Optional<EventInfo> getEventForOrganizer(UUID Id, UUID organizerId);
    EventInfo updateEvent(UUID organizerId, UUID id, UpdateEventByUserReqVo updateEventByUserReqVo);
}
