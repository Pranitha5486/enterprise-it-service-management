
package com.enterprise.itsm.service;

import com.enterprise.itsm.entity.Incident;
import com.enterprise.itsm.entity.IncidentStatus;
import com.enterprise.itsm.entity.Priority;
import com.enterprise.itsm.repository.IncidentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class IncidentService {

    private final IncidentRepository repository;

    public IncidentService(IncidentRepository repository) {
        this.repository = repository;
    }

    public Incident createIncident(Incident incident) {
        incident.setStatus(IncidentStatus.OPEN);
        return repository.save(incident);
    }

    public List<Incident> getAllIncidents() {
        return repository.findAll();
    }

    public Incident getIncidentById(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Incident not found: " + id)
            );
    }

    public Incident updateIncident(Long id, Incident updated) {
        Incident existing = getIncidentById(id);

        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setCategory(updated.getCategory());
        existing.setPriority(updated.getPriority());

        return repository.save(existing);
    }

    public Incident assignIncident(Long id, String engineer) {
        Incident incident = getIncidentById(id);
        incident.setAssignedTo(engineer);

        return repository.save(incident);
    }

    public Incident updateStatus(Long id, IncidentStatus status) {
        Incident incident = getIncidentById(id);
        incident.setStatus(status);

        return repository.save(incident);
    }

    public Incident changePriority(Long id, Priority priority) {
        Incident incident = getIncidentById(id);

        incident.setPriority(priority);
        incident.setSlaDeadline(
            incident.getCreatedAt().plusHours(
                priority.getSlaHours()
            )
        );

        return repository.save(incident);
    }

    public void deleteIncident(Long id) {
        Incident incident = getIncidentById(id);
        repository.delete(incident);
    }

    public List<Incident> search(String keyword) {
        return repository.searchIncidents(keyword);
    }

    public List<Incident> getByStatus(IncidentStatus status) {
        return repository.findByStatus(status);
    }

    public List<Incident> getByPriority(Priority priority) {
        return repository.findByPriority(priority);
    }

    public List<Incident> getAssignedTo(String engineer) {
        return repository.findByAssignedTo(engineer);
    }

    public List<Incident> getReportedBy(String employee) {
        return repository.findByReportedBy(employee);
    }

    public long getSlaBreachedCount() {
        return repository.findAll().stream()
            .filter(i ->
                i.getStatus() != IncidentStatus.RESOLVED &&
                i.getStatus() != IncidentStatus.CLOSED &&
                i.getSlaDeadline() != null &&
                i.getSlaDeadline().isBefore(LocalDateTime.now())
            )
            .count();
    }

    public long getTotalIncidents() {
        return repository.count();
    }

    public long getOpenIncidents() {
        return repository.countByStatus(IncidentStatus.OPEN);
    }
}
