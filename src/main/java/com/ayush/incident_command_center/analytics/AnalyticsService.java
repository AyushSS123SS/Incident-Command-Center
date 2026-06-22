package com.ayush.incident_command_center.analytics;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ayush.incident_command_center.incident.IncidentResponseDTO;
import com.ayush.incident_command_center.incident.IncidentService;
import com.ayush.incident_command_center.incident.Severity;
import com.ayush.incident_command_center.incident.Status;

/**
 * AnalyticsService builds simple analytical views from the current in-memory incident data.
 */
@Service
public class AnalyticsService {

	private final IncidentService incidentService;

	public AnalyticsService(IncidentService incidentService) {
		this.incidentService = incidentService;
	}

	public List<DistributionDTO> getSeverityDistribution() {
		List<IncidentResponseDTO> incidents = incidentService.getAllIncidents();

		return Arrays.stream(Severity.values())
				.map(severity -> new DistributionDTO(
						severity.name(),
						countBySeverity(incidents, severity)))
				.toList();
	}

	public List<DistributionDTO> getStatusDistribution() {
		List<IncidentResponseDTO> incidents = incidentService.getAllIncidents();

		return Arrays.stream(Status.values())
				.map(status -> new DistributionDTO(
						status.name(),
						countByStatus(incidents, status)))
				.toList();
	}

	public List<IncidentTrendDTO> getIncidentTrend() {
		List<IncidentResponseDTO> incidents = incidentService.getAllIncidents();
		Map<LocalDate, Long> incidentsByDate = incidents.stream()
				.collect(Collectors.groupingBy(
						incident -> incident.getCreatedAt().toLocalDate(),
						Collectors.counting()));

		if (incidentsByDate.isEmpty()) {
			return getEmptyTrendMockData();
		}

		return incidentsByDate.entrySet().stream()
				.map(entry -> new IncidentTrendDTO(entry.getKey(), entry.getValue()))
				.sorted(Comparator.comparing(IncidentTrendDTO::getDate))
				.toList();
	}

	private long countBySeverity(List<IncidentResponseDTO> incidents, Severity severity) {
		return incidents.stream()
				.filter(incident -> incident.getSeverity() == severity)
				.count();
	}

	private long countByStatus(List<IncidentResponseDTO> incidents, Status status) {
		return incidents.stream()
				.filter(incident -> incident.getStatus() == status)
				.count();
	}

	private List<IncidentTrendDTO> getEmptyTrendMockData() {
		LocalDate today = LocalDate.now();

		return List.of(
				new IncidentTrendDTO(today.minusDays(4), 0),
				new IncidentTrendDTO(today.minusDays(3), 0),
				new IncidentTrendDTO(today.minusDays(2), 0),
				new IncidentTrendDTO(today.minusDays(1), 0),
				new IncidentTrendDTO(today, 0));
	}
}