package com.ayush.incident_command_center.timeline;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * TimelineEventRepository gives the TimelineService database access for timeline events.
 */
public interface TimelineEventRepository extends JpaRepository<TimelineEvent, Long> {

	List<TimelineEvent> findByIncidentIdOrderByCreatedAtAsc(Long incidentId);
}