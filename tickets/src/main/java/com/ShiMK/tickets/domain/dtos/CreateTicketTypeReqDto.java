package com.ShiMK.tickets.domain.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateTicketTypeReqDto {

    @NotBlank(message = "Ticket Type name is required")
    private String name;

    private Integer totalAvailable;

    @NotNull(message =  "Price is required.")
    @PositiveOrZero(message = "Price must be zero or greater.")
    private Double price;

    private String description;

}
