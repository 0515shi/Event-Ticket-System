package com.ShiMK.tickets.services.impl;

import com.ShiMK.tickets.domain.CreateEventByUserReqVo;
import com.ShiMK.tickets.domain.UpdateEventByUserReqVo;
import com.ShiMK.tickets.domain.UpdateTicketTypeByUserReqVo;
import com.ShiMK.tickets.domain.entities.EventInfo;
import com.ShiMK.tickets.domain.entities.TicketType;
import com.ShiMK.tickets.domain.entities.UserInfo;
import com.ShiMK.tickets.exceptions.EventNotFoundException;
import com.ShiMK.tickets.exceptions.EventUpdateException;
import com.ShiMK.tickets.exceptions.TicketTypeNotFoundException;
import com.ShiMK.tickets.exceptions.UserNotFoundException;
import com.ShiMK.tickets.repositories.EventRepository;
import com.ShiMK.tickets.repositories.UserRepository;
import com.ShiMK.tickets.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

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

    @Override
    @Transactional
    public EventInfo updateEvent(UUID organizerId, UUID id, UpdateEventByUserReqVo updateEventByUserReqVo) {

        if(updateEventByUserReqVo.getId() == null){
            throw new EventUpdateException("Event ID cannot be null.");
        }

        if(!id.equals(updateEventByUserReqVo.getId())){
            throw new EventUpdateException("Cannot update the ID of an event");
        }

        EventInfo existingEvent = eventRepository
                .findByIdAndOrganizerId(id, organizerId) // return 1 specific event
                .orElseThrow(() -> new EventNotFoundException(String.format("Event with ID " + id + "does not exist.")));

        existingEvent.setName(existingEvent.getName());
        existingEvent.setVenue(existingEvent.getVenue());
        existingEvent.setSalesStart(existingEvent.getSalesStart());
        existingEvent.setSalesEnd(existingEvent.getSalesEnd());
        existingEvent.setStatus(existingEvent.getStatus());

        // Extract requested ticket type IDs from user input and store it into a set -> user wants to set/update new ticketType
        // set is used instead of list because elements in set is unique
        Set<UUID> reqTicketTypeIds = updateEventByUserReqVo.getTicketTypes()
                .stream()
                .map(UpdateTicketTypeByUserReqVo::getId) // get the id within the obj UpdateTicketTypeByUserReqVo + change the datatype of the target
                .filter(Objects::nonNull)// Keep only the elements that are not null
                .collect(Collectors.toSet());

        // Filter the ticketType that user does not want
        // checking all ticketType within database one by one and remove those that the ticketType ID does not match the user's provided ticketType ID
        existingEvent.getTicketTypes()
                .removeIf(existingTicketType -> !reqTicketTypeIds.contains(existingTicketType.getId()));

        // create map that id points to TicketType (111 -> {id: 111, name: helo, .....})
        // map is used to store key value pairs.
        Map<UUID, TicketType> existingTicketTypesIndex = existingEvent.getTicketTypes()
                .stream()
                .collect(Collectors.toMap(TicketType::getId, Function.identity()));

        // Function.identity can be replaced by t -> t, which t is an input of an element within existingEvent.getTicketTypes

        for(UpdateTicketTypeByUserReqVo ticketType: updateEventByUserReqVo.getTicketTypes()){
            // when user is requesting to create a new ticket, the id should be null because id is auto generated in database.
            if(ticketType.getId() == null){
                // create
                TicketType ticketTypeCreateByUserUpdate = new TicketType();
                ticketTypeCreateByUserUpdate.setName(ticketType.getName());
                ticketTypeCreateByUserUpdate.setTotalAvailable(ticketType.getTotalAvailable());

                System.out.println(ticketType.getTotalAvailable());//null
                System.out.println(ticketTypeCreateByUserUpdate.getTotalAvailable()); //null

                ticketTypeCreateByUserUpdate.setPrice(ticketType.getPrice());
                ticketTypeCreateByUserUpdate.setDescription(ticketType.getDescription());
                ticketTypeCreateByUserUpdate.setEvent(existingEvent); // make sure bio-relationship is set up correctly

                existingEvent.getTicketTypes().add(ticketTypeCreateByUserUpdate);
            } else if(existingTicketTypesIndex.containsKey(ticketType.getId())) {
                // update
                TicketType existingTicketType = existingTicketTypesIndex.get(ticketType.getId()); // get the existing ticketType
                existingTicketType.setName(ticketType.getName());
                existingTicketType.setTotalAvailable(ticketType.getTotalAvailable());
                existingTicketType.setPrice(ticketType.getPrice());
                existingTicketType.setDescription(ticketType.getDescription());


            }else{
                throw new TicketTypeNotFoundException("TicketType with ID " + ticketType.getId() +" is not found");
            }
        }

        return eventRepository.save(existingEvent);
    }


}
