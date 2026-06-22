package com.ayush.incident_command_center.exception;

import java.time.LocalDateTime;

/**
 * ErrorResponse is the standard response body returned when an API request fails.
 */
public class ErrorResponse {

	private final int status;
	private final String error;
	private final String message;
	private final String path;
	private final LocalDateTime timestamp;

	public ErrorResponse(int status, String error, String message, String path, LocalDateTime timestamp) {
		this.status = status;
		this.error = error;
		this.message = message;
		this.path = path;
		this.timestamp = timestamp;
	}

	public int getStatus() {
		return status;
	}

	public String getError() {
		return error;
	}

	public String getMessage() {
		return message;
	}

	public String getPath() {
		return path;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}
}