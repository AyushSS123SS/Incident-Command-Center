package com.ayush.incident_command_center.analytics;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * AnalyticsController exposes read-only analytical endpoints for incident data.
 */
@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

	private final AnalyticsService analyticsService;

	public AnalyticsController(AnalyticsService analyticsService) {
		this.analyticsService = analyticsService;
	}

	@GetMapping("/severity-distribution")
	public List<DistributionDTO> getSeverityDistribution() {
		return analyticsService.getSeverityDistribution();
	}

	@GetMapping("/status-distribution")
	public List<DistributionDTO> getStatusDistribution() {
		return analyticsService.getStatusDistribution();
	}

	@GetMapping("/incident-trend")
	public List<IncidentTrendDTO> getIncidentTrend() {
		return analyticsService.getIncidentTrend();
	}
}