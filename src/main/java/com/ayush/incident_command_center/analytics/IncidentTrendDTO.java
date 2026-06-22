package com.ayush.incident_command_center.analytics;

import java.time.LocalDate;

/**
 * IncidentTrendDTO represents the number of incidents created on a specific date.
 */
public class IncidentTrendDTO {

	private final LocalDate date;
	private final long count;

	public IncidentTrendDTO(LocalDate date, long count) {
		this.date = date;
		this.count = count;
	}

	public LocalDate getDate() {
		return date;
	}

	public long getCount() {
		return count;
	}
}