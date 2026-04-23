package com.ShiMK.tickets.domain.dtos;

import lombok.*;

import java.util.UUID;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ListTicketTypeResDto {

    private UUID id;

    private String name;

    private String totalAvailable;

    private Double price;

    private String description;



}
