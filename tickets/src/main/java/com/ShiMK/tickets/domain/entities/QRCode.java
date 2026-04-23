package com.ShiMK.tickets.domain.entities;

import com.ShiMK.tickets.domain.entities.enums.QrCodeStatusEnum;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "QRCode")
public class QRCode {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "value", nullable = false)
    private String value; // value of QR code

    @Column(name = "status" , nullable = false)
    @Enumerated(EnumType.STRING)
    private QrCodeStatusEnum status;

    @ManyToOne(fetch = FetchType.LAZY) // might need generate new one if user lost his tickets, one to one can also work
    @JoinColumn(name = "ticket_id")
    private TicketInfo ticket;

    @CreatedDate
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updated;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        QRCode qrCode = (QRCode) o;
        return Objects.equals(id, qrCode.id) && Objects.equals(value, qrCode.value) && status == qrCode.status && Objects.equals(createdAt, qrCode.createdAt) && Objects.equals(updated, qrCode.updated);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, value, status, createdAt, updated);
    }
}
