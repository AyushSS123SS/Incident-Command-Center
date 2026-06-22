package com.ayush.incident_command_center.timeline;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * TimelineEvent is the domain object that records an action or update for an incident.
 */
@Entity
@Table(name = "timeline_events")
public class TimelineEvent {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private Long incidentId;

	@Column(nullable = false)
	private String eventType;

	@Column(columnDefinition = "TEXT")
	private String description;

	@Column(nullable = false)
	private String createdBy;

	@Column(nullable = false)
	private LocalDateTime createdAt;

	public TimelineEvent() {
	}

	public TimelineEvent(
			Long id,
			Long incidentId,
			String eventType,
			String description,
			String createdBy,
			LocalDateTime createdAt) {
		this.id = id;
		this.incidentId = incidentId;
		this.eventType = eventType;
		this.description = description;
		this.createdBy = createdBy;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getIncidentId() {
		return incidentId;
	}

	public void setIncidentId(Long incidentId) {
		this.incidentId = incidentId;
	}

	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}