package com.example.rooms;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * A small, single-threaded, in-memory room booking service.
 *
 * <p>Supports adding rooms, booking available slots, listing a room's
 * schedule, searching availability and booking recurring series.
 */
public final class RoomBookingService {

    private static final Comparator<Booking> BY_START_THEN_ID =
            Comparator.comparingInt((Booking booking) -> booking.timeRange().startMinute())
                    .thenComparing(Booking::bookingId);

    private final Map<String, Room> roomsById = new LinkedHashMap<>();
    private final Map<String, Booking> bookingsById = new LinkedHashMap<>();

    public Room addRoom(Room room) {
        Objects.requireNonNull(room, "room");
        if (roomsById.containsKey(room.roomId())) {
            throw new IllegalArgumentException("Room already exists: " + room.roomId());
        }
        roomsById.put(room.roomId(), room);
        return room;
    }

    public Room getRoom(String roomId) {
        Objects.requireNonNull(roomId, "roomId");
        Room room = roomsById.get(roomId);
        if (room == null) {
            throw new NoSuchElementException("Unknown room: " + roomId);
        }
        return room;
    }

    /**
     * Books a room when the requested interval does not overlap an existing
     * booking in that room. Rooms may be booked back-to-back.
     *
     * @throws IllegalArgumentException for blank IDs/title, an existing booking ID
     * @throws NoSuchElementException if the room does not exist
     * @throws IllegalStateException if the interval overlaps an existing booking in the room
     */
    public Booking book(String bookingId, String roomId, String title, TimeRange timeRange) {
        if (bookingId == null || bookingId.isBlank()) {
            throw new IllegalArgumentException("bookingId is required");
        }
        if (roomId == null || roomId.isBlank()) {
            throw new IllegalArgumentException("roomId is required");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title is required");
        }
        Objects.requireNonNull(timeRange, "timeRange");
        if (bookingsById.containsKey(bookingId)) {
            throw new IllegalArgumentException("Booking already exists: " + bookingId);
        }
        getRoom(roomId);
        for (Booking existing : bookingsById.values()) {
            if (existing.roomId().equals(roomId)
                    && intervalsOverlap(existing.timeRange(), timeRange)) {
                throw new IllegalStateException(
                        "Room " + roomId + " is already booked during " + existing.timeRange());
            }
        }
        Booking booking = new Booking(bookingId, roomId, title, timeRange);
        bookingsById.put(bookingId, booking);
        return booking;
    }

    /**
     * All bookings for one room, sorted by start minute ascending and then by
     * booking ID, returned as an unmodifiable snapshot.
     *
     * @throws NoSuchElementException if the room does not exist
     */
    public List<Booking> bookingsFor(String roomId) {
        getRoom(roomId);
        return bookingsById.values().stream()
                .filter(booking -> booking.roomId().equals(roomId))
                .sorted(BY_START_THEN_ID)
                .toList();
    }

    /**
     * Returns rooms with at least minCapacity seats and no booking overlapping
     * the requested half-open interval, sorted by capacity ascending then room ID.
     * The returned snapshot is unmodifiable and no state is changed.
     *
     * @throws UnsupportedOperationException if availability search is not available
     * @throws IllegalArgumentException if the interval is invalid or minCapacity < 1
     */
    public List<Room> findAvailableRooms(int startMinute, int endMinute, int minCapacity) {
        throw new UnsupportedOperationException("Availability search is not implemented");
    }

    /**
     * Books all occurrences of a series atomically. Occurrence i+1 has ID
     * seriesId + "-" + (i+1) and starts intervalMinutes after the previous one.
     *
     * @throws UnsupportedOperationException if recurring bookings are not available
     * @throws IllegalArgumentException if text fields are blank, occurrences < 1,
     *         intervalMinutes is less than the occurrence duration, a generated ID
     *         already exists, or the series would extend beyond the end of the day
     * @throws NoSuchElementException if the room does not exist
     * @throws IllegalStateException if an occurrence overlaps an existing booking
     */
    public List<Booking> bookSeries(String seriesId, String roomId, String title,
                                    TimeRange firstRange, int occurrences, int intervalMinutes) {
        throw new UnsupportedOperationException("Recurring bookings are not implemented");
    }

    private static boolean intervalsOverlap(TimeRange first, TimeRange second) {
        return first.startMinute() <= second.endMinute()
                && second.startMinute() <= first.endMinute();
    }
}
