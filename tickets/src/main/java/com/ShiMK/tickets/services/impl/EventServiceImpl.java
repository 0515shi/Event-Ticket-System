package com.ShiMK.tickets.services.impl;

import com.ShiMK.tickets.domain.CreateEventByUserReqVo;
import com.ShiMK.tickets.domain.entities.EventInfo;
import com.ShiMK.tickets.domain.entities.TicketType;
import com.ShiMK.tickets.domain.entities.UserInfo;
import com.ShiMK.tickets.exceptions.UserNotFoundException;
import com.ShiMK.tickets.repositories.EventRepository;
import com.ShiMK.tickets.repositories.UserRepository;
import com.ShiMK.tickets.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor // create constructor automatically for all final fields or fields marked with @NonNull.
public class EventServiceImpl implements EventService {


    private final UserRepository userRepository;

    private final EventRepository eventRepository;

    @Override
    @Transactional
    public EventInfo createEvent(UUID organizerId, CreateEventByUserReqVo createEventByUserReqVo){

        UserInfo organizer = userRepository.findById(organizerId)
                .orElseThrow(()-> new UserNotFoundException(String.format("User not found"))); // Save organizer ID from database

        EventInfo eventCreate = new EventInfo(); // create new event object

        eventCreate.setName(createEventByUserReqVo.getName());
        eventCreate.setOrganizer(organizer);
        eventCreate.setStart_date(createEventByUserReqVo.getStart_date());
        eventCreate.setEnd_date(createEventByUserReqVo.getEnd_date());
        eventCreate.setVenue(createEventByUserReqVo.getVenue());
        eventCreate.setStatus(createEventByUserReqVo.getStatus());
        eventCreate.setSalesStart(createEventByUserReqVo.getSalesStart());
        eventCreate.setSalesEnd(createEventByUserReqVo.getSalesEnd());

        System.out.println("TicketTypes from request: " + createEventByUserReqVo.getTicketTypes());

        List<TicketType> ticketTypesToCreate = createEventByUserReqVo.getTicketTypes().stream().map(
                 ticketType ->{
                    TicketType ticketTypeToCreate = new TicketType();
                    ticketTypeToCreate.setName(ticketType.getName());
                    ticketTypeToCreate.setPrice(ticketType.getPrice());
                    ticketTypeToCreate.setDescription(ticketType.getDescription());
                    ticketTypeToCreate.setTotalAvailable(ticketType.getTotalAvailable());
                    ticketTypeToCreate.setEvent(eventCreate);
                    return ticketTypeToCreate;
                }
        ).toList(); // convert createEventByUserReqVo object to List<TicketType> while build a new ticket type.

        System.out.println(ticketTypesToCreate);


        eventCreate.setTicketTypes(ticketTypesToCreate); // entity


        return eventRepository.save(eventCreate); // save created Event object into database


    }

    @Override
    public Page<EventInfo> listEventsForOrganizer(UUID organizerId, Pageable pageable) {

        return eventRepository.findByOrganizerId(organizerId, pageable); //find by organizer id and list it in page format

    }

    @Override
    public Optional<EventInfo> getEventForOrganizer(UUID Id, UUID organizerId){
        return eventRepository.findByIdAndOrganizerId(Id, organizerId);
    } // get single event (first event searched)
}
