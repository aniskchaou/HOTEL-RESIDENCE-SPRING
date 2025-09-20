package com.dev.delta.repositories;

import com.dev.delta.entities.GuestHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestHistoryRepository extends JpaRepository<GuestHistory, Long> {
}
