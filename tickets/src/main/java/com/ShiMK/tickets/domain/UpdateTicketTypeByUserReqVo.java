package com.ShiMK.tickets.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTicketTypeByUserReqVo {

    private UUID id;
    private String name;
    private Integer totalAvailable;
    private Double price;
    private String description;

}
