
package com.enterprise.itsm.controller;

import com.enterprise.itsm.entity.Incident;
import com.enterprise.itsm.entity.IncidentStatus;
import com.enterprise.itsm.entity.Priority;
import com.enterprise.itsm.service.IncidentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin(origins = "*")
public class IncidentController {

    private final IncidentService service;

    public IncidentController(IncidentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Incident createIncident(
            @Valid @RequestBody Incident incident) {
        return service.createIncident(incident);
    }

    @GetMapping
    public List<Incident> getAllIncidents() {
        return service.getAllIncidents();
    }

    @GetMapping("/{id}")
    public Incident getIncident(@PathVariable Long id) {
        return service.getIncidentById(id);
    }

    @PutMapping("/{id}")
    public Incident updateIncident(
            @PathVariable Long id,
            @Valid @RequestBody Incident incident) {
        return service.updateIncident(id, incident);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteIncident(@PathVariable Long id) {
        service.deleteIncident(id);
    }

    @PutMapping("/{id}/assign")
    public Incident assignIncident(
            @PathVariable Long id,
            @RequestParam String engineer) {
        return service.assignIncident(id, engineer);
    }

    @PutMapping("/{id}/status")
    public Incident updateStatus(
            @PathVariable Long id,
            @RequestParam IncidentStatus status) {
        return service.updateStatus(id, status);
    }

    @PutMapping("/{id}/priority")
    public Incident changePriority(
            @PathVariable Long id,
            @RequestParam Priority priority) {
        return service.changePriority(id, priority);
    }

    @GetMapping("/search")
    public List<Incident> searchIncidents(
            @RequestParam String keyword) {
        return service.search(keyword);
    }

    @GetMapping("/status/{status}")
    public List<Incident> getByStatus(
            @PathVariable IncidentStatus status) {
        return service.getByStatus(status);
    }

    @GetMapping("/priority/{priority}")
    public List<Incident> getByPriority(
            @PathVariable Priority priority) {
        return service.getByPriority(priority);
    }

    @GetMapping("/engineer/{engineer}")
    public List<Incident> getAssignedTo(
            @PathVariable String engineer) {
        return service.getAssignedTo(engineer);
    }
}
