package com.ShiMK.tickets.domain.dtos;

import com.ShiMK.tickets.domain.entities.enums.EventStatusEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// presentation layer
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateEventReqDto {

    @NotBlank(message = "Event name is required.")
    private String name;
    @NotBlank(message = "Venue information is required")
    private String venue;
    @NotNull(message = "Event status must be provided")
    private EventStatusEnum status;
    private LocalDateTime salesStart;
    private LocalDateTime salesEnd;
    private LocalDateTime start_date;
    private LocalDateTime end_date;
    @NotNull(message = "At least one ticket type is required")
    @Valid
    private List<CreateTicketTypeReqDto> ticketTypes;

}
