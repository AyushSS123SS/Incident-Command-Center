package com.ayush.incident_command_center.common;

import java.time.LocalDateTime;

/**
 * ApiResponse is a generic wrapper for successful API responses.
 */
public class ApiResponse<T> {

	private final boolean success;
	private final String message;
	private final T data;
	private final LocalDateTime timestamp;

	public ApiResponse(boolean success, String message, T data, LocalDateTime timestamp) {
		this.success = success;
		this.message = message;
		this.data = data;
		this.timestamp = timestamp;
	}

	public static <T> ApiResponse<T> success(String message, T data) {
		return new ApiResponse<>(true, message, data, LocalDateTime.now());
	}

	public boolean isSuccess() {
		return success;
	}

	public String getMessage() {
		return message;
	}

	public T getData() {
		return data;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}
}