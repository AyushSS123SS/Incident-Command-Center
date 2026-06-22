package com.ayush.incident_command_center.dashboard;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ayush.incident_command_center.incident.IncidentResponseDTO;
import com.ayush.incident_command_center.incident.IncidentService;
import com.ayush.incident_command_center.incident.Severity;
import com.ayush.incident_command_center.incident.Status;

/**
 * DashboardService computes dashboard metrics from the current in-memory incident data.
 */
@Service
public class DashboardService {

	private final IncidentService incidentService;

	public DashboardService(IncidentService incidentService) {
		this.incidentService = incidentService;
	}

	public DashboardSummaryDTO getSummary() {
		List<IncidentResponseDTO> incidents = incidentService.getAllIncidents();

		long openIncidents = incidents.stream()
				.filter(incident -> incident.getStatus() == Status.OPEN)
				.count();
		long resolvedIncidents = incidents.stream()
				.filter(incident -> incident.getStatus() == Status.RESOLVED)
				.count();
		long criticalIncidents = incidents.stream()
				.filter(incident -> incident.getSeverity() == Severity.CRITICAL)
				.count();

		return new DashboardSummaryDTO(
				incidents.size(),
				openIncidents,
				resolvedIncidents,
				criticalIncidents);
	}
}