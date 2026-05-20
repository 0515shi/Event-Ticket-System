package com.ShiMK.tickets.domain.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateTicketTypeReqDto {

    private UUID id;
    @NotBlank(message = "Ticket Type name is required")
    private String name;
    private Integer totalAvailable;
    @NotNull(message =  "Price is required.")
    @PositiveOrZero(message = "Price must be zero or greater.")
    private Double price;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
