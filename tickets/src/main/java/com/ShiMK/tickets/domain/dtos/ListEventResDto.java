package com.ShiMK.tickets.domain.dtos;


import com.ShiMK.tickets.domain.entities.TicketType;
import com.ShiMK.tickets.domain.entities.UserInfo;
import com.ShiMK.tickets.domain.entities.enums.EventStatusEnum;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ListEventResDto {

    private UUID id;

    private String name; // event name

    private String venue;

    private EventStatusEnum status;

    private LocalDateTime start_date;

    private LocalDateTime end_date;

    private LocalDateTime salesStart;

    private LocalDateTime salesEnd;

    private List<ListTicketTypeResDto> ticketTypes = new ArrayList<>();






}
