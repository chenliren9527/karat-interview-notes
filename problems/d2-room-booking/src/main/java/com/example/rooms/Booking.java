package com.example.rooms;

import java.util.Objects;

/**
 * A confirmed booking. Booking IDs are unique across one booking service.
 */
public record Booking(String bookingId, String roomId, String title, TimeRange timeRange) {

    public Booking {
        requireText(bookingId, "bookingId");
        requireText(roomId, "roomId");
        requireText(title, "title");
        Objects.requireNonNull(timeRange, "timeRange");
    }

    private static void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
    }
}
