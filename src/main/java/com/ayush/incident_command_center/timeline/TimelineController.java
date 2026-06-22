package com.ayush.incident_command_center.timeline;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * TimelineController exposes nested HTTP endpoints for an incident's timeline events.
 */
@RestController
@RequestMapping("/api/incidents/{incidentId}/timeline")
public class TimelineController {

	private final TimelineService timelineService;

	public TimelineController(TimelineService timelineService) {
		this.timelineService = timelineService;
	}

	@GetMapping
	public List<TimelineEventDTO> getTimelineForIncident(@PathVariable Long incidentId) {
		return timelineService.getTimelineForIncident(incidentId);
	}

	@PostMapping
	public ResponseEntity<TimelineEventDTO> createTimelineEvent(
			@PathVariable Long incidentId,
			@Valid @RequestBody TimelineEventDTO request) {
		TimelineEventDTO createdTimelineEvent = timelineService.createTimelineEvent(incidentId, request);

		return ResponseEntity.status(HttpStatus.CREATED).body(createdTimelineEvent);
	}
}