package com.dev.delta.repositories;

import com.dev.delta.entities.LateCheckout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LateCheckoutRepository extends JpaRepository<LateCheckout, Long> {
}
