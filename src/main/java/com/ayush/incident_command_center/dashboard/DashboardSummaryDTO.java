package com.ayush.incident_command_center.dashboard;

/**
 * DashboardSummaryDTO represents the incident counts shown on the dashboard.
 */
public class DashboardSummaryDTO {

	private final long totalIncidents;
	private final long openIncidents;
	private final long resolvedIncidents;
	private final long criticalIncidents;

	public DashboardSummaryDTO(
			long totalIncidents,
			long openIncidents,
			long resolvedIncidents,
			long criticalIncidents) {
		this.totalIncidents = totalIncidents;
		this.openIncidents = openIncidents;
		this.resolvedIncidents = resolvedIncidents;
		this.criticalIncidents = criticalIncidents;
	}

	public long getTotalIncidents() {
		return totalIncidents;
	}

	public long getOpenIncidents() {
		return openIncidents;
	}

	public long getResolvedIncidents() {
		return resolvedIncidents;
	}

	public long getCriticalIncidents() {
		return criticalIncidents;
	}
}