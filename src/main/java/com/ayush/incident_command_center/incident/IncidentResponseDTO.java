package com.ayush.incident_command_center.incident;

import java.time.LocalDateTime;

/**
 * IncidentResponseDTO represents the JSON returned by the Incident APIs.
 * It includes server-managed values such as id, createdAt, and updatedAt.
 */
public class IncidentResponseDTO {

	private final Long id;
	private final String title;
	private final String description;
	private final Severity severity;
	private final Status status;
	private final String affectedService;
	private final String assignedTo;
	private final LocalDateTime createdAt;
	private final LocalDateTime updatedAt;

	public IncidentResponseDTO(
			Long id,
			String title,
			String description,
			Severity severity,
			Status status,
			String affectedService,
			String assignedTo,
			LocalDateTime createdAt,
			LocalDateTime updatedAt) {
		this.id = id;
		this.title = title;
		this.description = description;
		this.severity = severity;
		this.status = status;
		this.affectedService = affectedService;
		this.assignedTo = assignedTo;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public static IncidentResponseDTO fromIncident(Incident incident) {
		return new IncidentResponseDTO(
				incident.getId(),
				incident.getTitle(),
				incident.getDescription(),
				incident.getSeverity(),
				incident.getStatus(),
				incident.getAffectedService(),
				incident.getAssignedTo(),
				incident.getCreatedAt(),
				incident.getUpdatedAt());
	}

	public Long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}

	public Severity getSeverity() {
		return severity;
	}

	public Status getStatus() {
		return status;
	}

	public String getAffectedService() {
		return affectedService;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
}