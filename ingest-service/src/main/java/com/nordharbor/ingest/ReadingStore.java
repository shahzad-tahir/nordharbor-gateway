package com.nordharbor.ingest;

import java.util.ArrayList;
import java.util.List;

import com.google.common.base.Preconditions;

public class ReadingStore {
    private final List<Reading> readings = new ArrayList<>();

    public void save(Reading r) {
        Preconditions.checkNotNull(r, "reading");
        readings.add(r);
    }
}
