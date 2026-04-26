package com.ShiMK.tickets.domain.dtos;

import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GetTicketTypeResDto {

    private UUID id;

    private String name;

    private String totalAvailable;

    private Double price;

    private String description;

}
