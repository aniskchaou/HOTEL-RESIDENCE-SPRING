package com.dev.delta.repositories;

import com.dev.delta.entities.VIPGuest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VIPGuestRepository extends JpaRepository<VIPGuest, Long> {
}
