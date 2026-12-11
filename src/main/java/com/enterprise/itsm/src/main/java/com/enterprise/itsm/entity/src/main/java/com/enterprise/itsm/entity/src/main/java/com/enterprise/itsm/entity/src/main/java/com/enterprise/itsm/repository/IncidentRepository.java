
package com.enterprise.itsm.repository;

import com.enterprise.itsm.entity.Incident;
import com.enterprise.itsm.entity.IncidentStatus;
import com.enterprise.itsm.entity.Priority;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IncidentRepository
        extends JpaRepository<Incident, Long> {

    List<Incident> findByStatus(IncidentStatus status);

    List<Incident> findByPriority(Priority priority);

    List<Incident> findByAssignedTo(String assignedTo);

    List<Incident> findByReportedBy(String reportedBy);

    List<Incident> findByCategoryIgnoreCase(String category);

    @Query("""
        SELECT i FROM Incident i
        WHERE LOWER(i.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(i.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
        """)
    List<Incident> searchIncidents(
        @Param("keyword") String keyword
    );

    long countByStatus(IncidentStatus status);

    long countByPriority(Priority priority);
}
