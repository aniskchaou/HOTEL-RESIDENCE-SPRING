package com.dev.delta.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dev.delta.entities.Setting;

public interface SettingRepository extends JpaRepository<Setting, Long> {
}
