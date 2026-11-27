package com.nordharbor.ingest;

public record Reading(String sensor, double value, long timestamp) {}
