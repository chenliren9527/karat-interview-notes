package com.example.rooms;

/**
 * A bookable room. IDs are unique across one booking service.
 */
public record Room(String roomId, String name, int capacity) {

    public Room {
        requireText(roomId, "roomId");
        requireText(name, "name");
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
    }

    private static void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
    }
}
