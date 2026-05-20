package com.ShiMK.tickets.domain.dtos;


import com.ShiMK.tickets.domain.entities.enums.EventStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateEventResDto {

    private UUID id;
    private String name;
    private String venue;
    private EventStatusEnum status;
    private LocalDateTime start_date;
    private LocalDateTime end_date;
    private LocalDateTime salesStart;
    private LocalDateTime salesEnd;
    private List<UpdateTicketTypeResDto> ticketTypes;
}
