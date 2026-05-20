package com.ShiMK.tickets.domain.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateTicketTypeResDto {

    private UUID id;
    private String name;
    private Integer TotalAvailable;
    private Double price;
    private String description;

}
