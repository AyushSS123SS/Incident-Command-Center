package com.ayush.incident_command_center.exception;

/**
 * ResourceNotFoundException is thrown when a requested resource does not exist.
 */
public class ResourceNotFoundException extends RuntimeException {

	public ResourceNotFoundException(String message) {
		super(message);
	}
}