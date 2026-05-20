package com.ShiMK.tickets.domain.entities;

import com.ShiMK.tickets.domain.entities.enums.EventStatusEnum;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "events")
public class EventInfo {

    @Id
    @Column(name = "id", updatable = false, nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID) //when id = null, auto generate
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "start_date", nullable = false)
    private LocalDateTime start_date; // Start date of event

    @Column(name = "end_date", nullable = false)
    private LocalDateTime end_date; // End date of event

    @Column(name = "venue", nullable = false)
    private String venue;

    @Column(name = "sales_start")
    private LocalDateTime salesStart;

    @Column(name = "sales_end")
    private LocalDateTime salesEnd;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING) // enum will be stored in String type within database
    private EventStatusEnum status;

    @ManyToOne(fetch = FetchType.LAZY) // One user can create many events, LAZY -> only join when revoked
    @JoinColumn(name = "organizer_id") // FOREIGN KEY (organizer_id) REFERENCES users(id), auto map to primary key
    private UserInfo organizer;

    @ManyToMany(mappedBy = "attendingEvents") // attendees can attend to many events, events can also be attended by many attendees
    private List<UserInfo> attendees = new ArrayList<>();

    @ManyToMany(mappedBy = "staffingEvents")
    private List<UserInfo> staffs = new ArrayList<>();

    @CreatedDate
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updated;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TicketType> ticketTypes = new ArrayList<>();


    // Right click -> generate -> Exclude reference class

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EventInfo eventInfo = (EventInfo) o;
        return Objects.equals(id, eventInfo.id) && Objects.equals(name, eventInfo.name) && Objects.equals(start_date, eventInfo.start_date) && Objects.equals(end_date, eventInfo.end_date) && Objects.equals(venue, eventInfo.venue) && Objects.equals(salesStart, eventInfo.salesStart) && Objects.equals(salesEnd, eventInfo.salesEnd) && status == eventInfo.status && Objects.equals(createdAt, eventInfo.createdAt) && Objects.equals(updated, eventInfo.updated);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, start_date, end_date, venue, salesStart, salesEnd, status, createdAt, updated);
    }
}
