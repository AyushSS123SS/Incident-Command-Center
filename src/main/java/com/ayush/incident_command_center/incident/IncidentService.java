package com.ayush.incident_command_center.incident;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ayush.incident_command_center.exception.ResourceNotFoundException;

/**
 * IncidentService contains the business logic for incidents.
 * It uses IncidentRepository to persist incidents in PostgreSQL through Spring Data JPA.
 */
@Service
public class IncidentService {

	private final IncidentRepository incidentRepository;

	public IncidentService(IncidentRepository incidentRepository) {
		this.incidentRepository = incidentRepository;
	}

	public List<IncidentResponseDTO> getAllIncidents() {
		return incidentRepository.findAll().stream()
				.map(IncidentResponseDTO::fromIncident)
				.toList();
	}

	public IncidentResponseDTO getIncidentById(Long id) {
		return IncidentResponseDTO.fromIncident(findIncidentById(id));
	}

	public IncidentResponseDTO createIncident(IncidentRequestDTO request) {
		LocalDateTime now = LocalDateTime.now();
		Incident incident = new Incident(
				null,
				request.getTitle(),
				request.getDescription(),
				request.getSeverity(),
				getStatusOrDefault(request),
				request.getAffectedService(),
				request.getAssignedTo(),
				now,
				now);

		Incident savedIncident = incidentRepository.save(incident);

		return IncidentResponseDTO.fromIncident(savedIncident);
	}

	public IncidentResponseDTO updateIncident(Long id, IncidentRequestDTO request) {
		Incident incident = findIncidentById(id);
		incident.setTitle(request.getTitle());
		incident.setDescription(request.getDescription());
		incident.setSeverity(request.getSeverity());
		incident.setStatus(getStatusOrDefault(request));
		incident.setAffectedService(request.getAffectedService());
		incident.setAssignedTo(request.getAssignedTo());
		incident.setUpdatedAt(LocalDateTime.now());

		Incident savedIncident = incidentRepository.save(incident);

		return IncidentResponseDTO.fromIncident(savedIncident);
	}

	public void deleteIncident(Long id) {
		Incident incident = findIncidentById(id);
		incidentRepository.delete(incident);
	}

	private Incident findIncidentById(Long id) {
		return incidentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Incident not found with id: " + id));
	}

	private Status getStatusOrDefault(IncidentRequestDTO request) {
		if (request.getStatus() == null) {
			return Status.OPEN;
		}

		return request.getStatus();
	}
}