package com.ayush.incident_command_center.incident;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * IncidentRepository gives the IncidentService database access for Incident entities.
 */
public interface IncidentRepository extends JpaRepository<Incident, Long> {
}