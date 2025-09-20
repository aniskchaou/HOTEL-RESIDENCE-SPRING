package com.dev.delta.service;

import com.dev.delta.dto.AIDashboardDTO;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AIDashboardService {
    private final List<AIDashboardDTO> dashboards = new ArrayList<>();

    public List<AIDashboardDTO> findAll() {
        return dashboards;
    }

    public AIDashboardDTO findById(Long id) {
        return dashboards.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    }

    public void save(AIDashboardDTO dashboard) {
        dashboards.add(dashboard);
    }

    public void update(Long id, AIDashboardDTO dashboard) {
        AIDashboardDTO existing = findById(id);
        if (existing != null) {
            existing.setName(dashboard.getName());
            existing.setType(dashboard.getType());
            existing.setStatus(dashboard.getStatus());
            existing.setCreated(dashboard.getCreated());
            existing.setLastUpdated(dashboard.getLastUpdated());
        }
    }

    public void delete(Long id) {
        dashboards.removeIf(d -> d.getId().equals(id));
    }
}
