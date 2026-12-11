
package com.enterprise.itsm.controller;

import com.enterprise.itsm.entity.IncidentStatus;
import com.enterprise.itsm.entity.Priority;
import com.enterprise.itsm.repository.IncidentRepository;
import com.enterprise.itsm.service.IncidentService;

import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final IncidentRepository repository;
    private final IncidentService service;

    public DashboardController(
            IncidentRepository repository,
            IncidentService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {

        Map<String, Object> stats = new LinkedHashMap<>();

        stats.put("totalIncidents",
                service.getTotalIncidents());

        stats.put("openIncidents",
                repository.countByStatus(IncidentStatus.OPEN));

        stats.put("inProgressIncidents",
                repository.countByStatus(IncidentStatus.IN_PROGRESS));

        stats.put("resolvedIncidents",
                repository.countByStatus(IncidentStatus.RESOLVED));

        stats.put("closedIncidents",
                repository.countByStatus(IncidentStatus.CLOSED));

        stats.put("criticalIncidents",
                repository.countByPriority(Priority.CRITICAL));

        stats.put("highPriorityIncidents",
                repository.countByPriority(Priority.HIGH));

        stats.put("slaBreachedIncidents",
                service.getSlaBreachedCount());

        return stats;
    }
}
