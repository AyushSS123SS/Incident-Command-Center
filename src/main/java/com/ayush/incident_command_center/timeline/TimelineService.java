package com.ayush.incident_command_center.timeline;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

/**
 * TimelineService contains timeline business logic and persists events through Spring Data JPA.
 */
@Service
public class TimelineService {

	private final TimelineEventRepository timelineEventRepository;

	public TimelineService(TimelineEventRepository timelineEventRepository) {
		this.timelineEventRepository = timelineEventRepository;
	}

	public List<TimelineEventDTO> getTimelineForIncident(Long incidentId) {
		return timelineEventRepository.findByIncidentIdOrderByCreatedAtAsc(incidentId).stream()
				.map(TimelineEventDTO::fromTimelineEvent)
				.toList();
	}

	public TimelineEventDTO createTimelineEvent(Long incidentId, TimelineEventDTO request) {
		TimelineEvent timelineEvent = new TimelineEvent(
				null,
				incidentId,
				request.getEventType(),
				request.getDescription(),
				request.getCreatedBy(),
				LocalDateTime.now());

		TimelineEvent savedTimelineEvent = timelineEventRepository.save(timelineEvent);

		return TimelineEventDTO.fromTimelineEvent(savedTimelineEvent);
	}
}