
package com.enterprise.itsm.service;

import com.enterprise.itsm.entity.Incident;
import com.enterprise.itsm.entity.IncidentStatus;
import com.enterprise.itsm.entity.Priority;
import com.enterprise.itsm.repository.IncidentRepository;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SlaMonitoringService {

    private final IncidentRepository repository;

    public SlaMonitoringService(IncidentRepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedRate = 60000)
    public void monitorSlaDeadlines() {

        List<Incident> incidents = repository.findAll();

        for (Incident incident : incidents) {

            boolean active =
                incident.getStatus() != IncidentStatus.RESOLVED &&
                incident.getStatus() != IncidentStatus.CLOSED;

            boolean deadlinePassed =
                incident.getSlaDeadline() != null &&
                incident.getSlaDeadline().isBefore(LocalDateTime.now());

            if (active && deadlinePassed) {
                System.out.println(
                    "SLA BREACH DETECTED | Incident ID: "
                    + incident.getId()
                    + " | Priority: "
                    + incident.getPriority()
                );
            }
        }
    }

    public List<Incident> getBreachedIncidents() {

        return repository.findAll().stream()
            .filter(i ->
                i.getStatus() != IncidentStatus.RESOLVED &&
                i.getStatus() != IncidentStatus.CLOSED &&
                i.getSlaDeadline() != null &&
                i.getSlaDeadline().isBefore(LocalDateTime.now())
            )
            .toList();
    }

    public List<Incident> getCriticalIncidents() {

        return repository.findByPriority(Priority.CRITICAL)
            .stream()
            .filter(i ->
                i.getStatus() != IncidentStatus.RESOLVED &&
                i.getStatus() != IncidentStatus.CLOSED
            )
            .toList();
    }
}
