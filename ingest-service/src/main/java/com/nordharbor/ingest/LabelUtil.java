package com.nordharbor.ingest;

import org.apache.commons.text.WordUtils;

// Only WordUtils is used. StringSubstitutor is never called.
public final class LabelUtil {

    private LabelUtil() {}

    public static String displayName(String label) {
        return WordUtils.capitalize(label);
    }
}
