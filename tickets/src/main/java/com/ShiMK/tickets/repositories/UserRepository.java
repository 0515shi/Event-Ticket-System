package com.ShiMK.tickets.repositories;

import com.ShiMK.tickets.domain.entities.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserInfo, UUID> {
}
