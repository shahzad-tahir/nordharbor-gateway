package com.nordharbor.ingest;

import javax.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// Made-up demo code for CRA Exploit Response Crew. Never deploy.
@RestController
public class IngestController {

    private static final Logger log = LogManager.getLogger(IngestController.class);
    private final ReadingStore store = new ReadingStore();

    // Receives telemetry from cranes and sensors on the quay.

    @PostMapping("/telemetry")
    public void ingest(HttpServletRequest request, @RequestBody Reading r) {
        log.info("Telemetry from device {}", request.getHeader("X-Device-Id"));
        store.save(r);
    }
}
