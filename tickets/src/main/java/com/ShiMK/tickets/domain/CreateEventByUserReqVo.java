package com.ShiMK.tickets.domain;

import com.ShiMK.tickets.domain.entities.TicketType;
import com.ShiMK.tickets.domain.entities.UserInfo;
import com.ShiMK.tickets.domain.entities.enums.EventStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//Create Event By User
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateEventByUserReqVo {

    private String name;
    private String venue;
    private EventStatusEnum status;
    private LocalDateTime salesStart;
    private LocalDateTime salesEnd;
    private LocalDateTime start_date;
    private LocalDateTime end_date;
    private List<CreateTicketTypeByUserReqVo> ticketTypes = new ArrayList<>();

}
