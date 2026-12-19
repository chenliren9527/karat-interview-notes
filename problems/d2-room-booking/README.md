# Room Booking

In-memory meeting-room reservation service.
Java 17 · JUnit 5 · AssertJ · Maven · single-threaded.

## Context

`TimeRange` is a half-open interval `[startMinute, endMinute)` within one day. `Room`, `Booking` and `RoomBookingService` manage room inventory and reservations. Existing Javadoc and tests define room/booking validation, `addRoom`, `getRoom`, `book` and `bookingsFor`; schedules are immutable snapshots ordered by start then booking ID. Different rooms may be reserved for overlapping times.

## Work items

1. **Booking incident.** Customers report that back-to-back reservations in the same room are rejected. Adjacent half-open intervals must be allowed in either direction; any real overlap remains a conflict. Preserve existing behavior for other bookings.
2. **Availability search.** Implement `List<Room> findAvailableRooms(int startMinute, int endMinute, int minCapacity)`. The interval must satisfy `0 <= startMinute < endMinute <= 1440` and `minCapacity` must be at least 1; otherwise throw `IllegalArgumentException` without mutation. Return an immutable snapshot of rooms with capacity at least `minCapacity` that have no overlapping reservation in that room for the requested interval. Order by capacity ascending, then room ID naturally.
3. **Recurring reservations.** Implement `List<Booking> bookSeries(String seriesId, String roomId, String title, TimeRange firstRange, int occurrences, int intervalMinutes)`. The first occurrence uses `firstRange`; each following occurrence starts `intervalMinutes` later with the same duration, room and title. Occurrence `i` (starting at 0) has ID `seriesId + "-" + (i + 1)`. `occurrences` must be at least 1 and `intervalMinutes` must be at least `firstRange.durationMinutes()` (including when `occurrences` is 1); violations throw `IllegalArgumentException`. Every occurrence must end by minute 1440; otherwise throw `IllegalArgumentException`. A nonexistent room throws `NoSuchElementException`. A generated ID that already exists throws `IllegalArgumentException`; an occurrence that overlaps an existing booking throws `IllegalStateException`. The series is atomic: any validation or conflict failure stores nothing and reserves no ID. On success return an unmodifiable list in occurrence order. Calling the operation again with the same series is rejected by ID collision. Existing behavior and signatures stay compatible.

Concurrency, persistence and distributed coordination are out of scope.

## Build and test

```bash
mvn test
```
