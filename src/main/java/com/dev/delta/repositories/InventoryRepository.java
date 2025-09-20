package com.dev.delta.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dev.delta.entities.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}
