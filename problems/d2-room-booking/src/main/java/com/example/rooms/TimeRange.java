package com.example.rooms;

/**
 * A half-open interval [startMinute, endMinute) on a single day.
 * Minutes range from 0 (00:00) to 1440 (24:00); start must be before end.
 */
public record TimeRange(int startMinute, int endMinute) {

    public TimeRange {
        if (startMinute < 0 || endMinute > 1440 || startMinute >= endMinute) {
            throw new IllegalArgumentException(
                    "Require 0 <= startMinute < endMinute <= 1440");
        }
    }

    public int durationMinutes() {
        return endMinute - startMinute;
    }
}
