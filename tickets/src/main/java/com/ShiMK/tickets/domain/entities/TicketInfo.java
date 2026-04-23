package com.ShiMK.tickets.domain.entities;

import com.ShiMK.tickets.domain.entities.enums.TicketStatusEnum;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "tickets")
public class TicketInfo {

    @Id
    @Column(name = "id", updatable = false, nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private TicketStatusEnum status;

    @Column(name = "createDateTime", nullable = false)
    private LocalDateTime createDateTime;

    @ManyToOne(fetch = FetchType.LAZY) // One user can have many tickets
    @JoinColumn(name = "purchaser_id")
    private UserInfo purchaser;

    @ManyToOne(fetch = FetchType.LAZY) // One ticket type can have many tickets
    @JoinColumn(name = "ticket_type_id")
    private TicketType ticketType;

    @CreatedDate
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updated;

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL)
    private List<TicketValidation> ticketValidations = new ArrayList<>();

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL)
    private List<QRCode> qrCodes = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TicketInfo that = (TicketInfo) o;
        return Objects.equals(id, that.id) && status == that.status && Objects.equals(createDateTime, that.createDateTime) && Objects.equals(createdAt, that.createdAt) && Objects.equals(updated, that.updated);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, status, createDateTime, createdAt, updated);
    }
}
