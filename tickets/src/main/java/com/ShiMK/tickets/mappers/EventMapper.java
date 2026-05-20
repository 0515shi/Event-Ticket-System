package com.ShiMK.tickets.mappers;

import com.ShiMK.tickets.domain.CreateEventByUserReqVo;
import com.ShiMK.tickets.domain.CreateTicketTypeByUserReqVo;
import com.ShiMK.tickets.domain.UpdateEventByUserReqVo;
import com.ShiMK.tickets.domain.UpdateTicketTypeByUserReqVo;
import com.ShiMK.tickets.domain.dtos.*;
import com.ShiMK.tickets.domain.entities.EventInfo;
import com.ShiMK.tickets.domain.entities.TicketType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.Optional;

// User API Request → CreateEventReqDto → Mapper → CreateEventByUserReqVo → Service → JPA Entity → Database
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeByUserReqVo fromDto(CreateTicketTypeReqDto dto);

    @Mapping(target = "ticketTypes", source = "ticketTypes")
    CreateEventByUserReqVo fromDto(CreateEventReqDto dto); // Dto -> Vo

    CreateEventResDto toDto(EventInfo event);

    ListTicketTypeResDto toDto(TicketType ticketType);

    ListEventResDto toListEventResDto(EventInfo event); // event object map to ListResDto

    GetEventResDto toGetEventResDto(EventInfo event);

    GetTicketTypeResDto toGetTicketTypeResDto(TicketType ticketType);

    UpdateTicketTypeByUserReqVo fromDto(UpdateTicketTypeReqDto dto);

    @Mapping(target = "ticketTypes", source = "ticketTypes")
    UpdateEventByUserReqVo fromDto(UpdateEventReqDto dto);

    UpdateTicketTypeResDto toUpdateTicketTypeResDto(TicketType ticketType);

    UpdateEventResDto toUpdateEventResDto(EventInfo event);


}
