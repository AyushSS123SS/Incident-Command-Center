package com.ayush.incident_command_center.incident;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

/**
 * IncidentController exposes HTTP CRUD endpoints for incidents.
 * It uses constructor injection to receive the service dependency from Spring.
 */
@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

	private final IncidentService incidentService;

	public IncidentController(IncidentService incidentService) {
		this.incidentService = incidentService;
	}

	@GetMapping
	public List<IncidentResponseDTO> getAllIncidents() {
		return incidentService.getAllIncidents();
	}

	@GetMapping("/{id}")
	public IncidentResponseDTO getIncidentById(@PathVariable Long id) {
		return incidentService.getIncidentById(id);
	}

	@PostMapping
	public ResponseEntity<IncidentResponseDTO> createIncident(@Valid @RequestBody IncidentRequestDTO request) {
		IncidentResponseDTO createdIncident = incidentService.createIncident(request);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(createdIncident.getId())
				.toUri();

		return ResponseEntity.created(location).body(createdIncident);
	}

	@PutMapping("/{id}")
	public ResponseEntity<IncidentResponseDTO> updateIncident(
			@PathVariable Long id,
			@Valid @RequestBody IncidentRequestDTO request) {
		return ResponseEntity.ok(incidentService.updateIncident(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteIncident(@PathVariable Long id) {
		incidentService.deleteIncident(id);
		return ResponseEntity.noContent().build();
	}
}