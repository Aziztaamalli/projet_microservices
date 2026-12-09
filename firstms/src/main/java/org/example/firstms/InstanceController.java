/*
 * File    : InstanceController.java (controller = answers HTTP requests)
 * Module  : firstms (candidat-service)
 * Role    : Says which copy of the service answered. It proves that the load is shared between copies.
 */
package org.example.firstms;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// @RestController says this class handles HTTP requests and sends back data (JSON), not web pages.
@RestController
public class InstanceController {

	// @Value reads server.port from application.properties and puts it here,
	// so the answer shows the port this instance really runs on.
	@Value("${server.port}")
	private String port;

	/**
	 * Returns the service name, the port and the computer name of this instance.
	 *
	 * @return a map that Spring turns into JSON
	 * Why it exists: with two copies running, the hostname changes from one call to the next.
	 */
	// @GetMapping runs this method for a GET request on /api/instance.
	@GetMapping("/api/instance")
	public Map<String, String> instance() {
		String hostname;
		try {
			// The name of the machine. In Docker, it is the "hostname" set in docker-compose.yml.
			hostname = InetAddress.getLocalHost().getHostName();
		} catch (UnknownHostException e) {
			// Java forces us to handle this error. We answer "unknown" instead of failing.
			hostname = "unknown";
		}
		// Map.of keeps no fixed order, so the JSON fields can appear in a different order.
		return Map.of(
			"service", "candidat-service",
			"port", port,
			"hostname", hostname
		);
	}

}
