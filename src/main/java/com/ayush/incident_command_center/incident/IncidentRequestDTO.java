package com.ayush.incident_command_center.incident;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * IncidentRequestDTO represents the JSON body accepted by create and update APIs.
 * It leaves id and timestamps out because the service manages those values.
 */
public class IncidentRequestDTO {

	@NotBlank
	private String title;

	private String description;

	@NotNull
	private Severity severity;

	private Status status;

	@NotBlank
	private String affectedService;

	private String assignedTo;

	public IncidentRequestDTO() {
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Severity getSeverity() {
		return severity;
	}

	public void setSeverity(Severity severity) {
		this.severity = severity;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public String getAffectedService() {
		return affectedService;
	}

	public void setAffectedService(String affectedService) {
		this.affectedService = affectedService;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public void setAssignedTo(String assignedTo) {
		this.assignedTo = assignedTo;
	}
}