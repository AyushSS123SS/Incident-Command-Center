package com.ayush.incident_command_center.analytics;

/**
 * DistributionDTO represents a label and count pair for analytics charts.
 */
public class DistributionDTO {

	private final String label;
	private final long count;

	public DistributionDTO(String label, long count) {
		this.label = label;
		this.count = count;
	}

	public String getLabel() {
		return label;
	}

	public long getCount() {
		return count;
	}
}