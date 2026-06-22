package com.ayush.incident_command_center.timeline;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

/**
 * TimelineEventDTO represents the JSON sent to and returned from timeline APIs.
 */
public class TimelineEventDTO {

	private Long id;
	private Long incidentId;

	@NotBlank
	private String eventType;

	@NotBlank
	private String description;

	@NotBlank
	private String createdBy;

	private LocalDateTime createdAt;

	public TimelineEventDTO() {
	}

	public TimelineEventDTO(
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

	public static TimelineEventDTO fromTimelineEvent(TimelineEvent timelineEvent) {
		return new TimelineEventDTO(
				timelineEvent.getId(),
				timelineEvent.getIncidentId(),
				timelineEvent.getEventType(),
				timelineEvent.getDescription(),
				timelineEvent.getCreatedBy(),
				timelineEvent.getCreatedAt());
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