package com.ShiMK.tickets.repositories;

import com.ShiMK.tickets.domain.entities.EventInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EventRepository extends JpaRepository<EventInfo, UUID> {

    Page<EventInfo> findByOrganizerId(UUID organizerId, Pageable pageable); // 'findBy' is a prefix in JPA, organizer in EventInfo and reference to UserInfo to get 'Id' -> OrganizerId

    Optional<EventInfo> findByIdAndOrganizerId(UUID Id, UUID organizerId); // handle null

}
