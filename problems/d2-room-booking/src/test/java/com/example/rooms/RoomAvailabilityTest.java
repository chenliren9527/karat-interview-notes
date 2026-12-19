package com.example.rooms;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * availability search with capacity and deterministic ordering.
 */
class RoomAvailabilityTest {

    @Test
    void returnsMatchingFreeRoomsSortedByCapacityThenRoomId() {
        RoomBookingService service = new RoomBookingService();
        Room atlas = service.addRoom(new Room("r1", "Atlas", 4));
        Room birch = service.addRoom(new Room("r2", "Birch", 8));
        Room cedar = service.addRoom(new Room("r3", "Cedar", 6));
        Room dogwood = service.addRoom(new Room("r4", "Dogwood", 8));
        // Birch occupies the requested slot. Cedar ends when it starts and Dogwood
        // starts when it ends; both neighbours are available for a half-open interval.
        service.book("occupied", "r2", "Occupied", new TimeRange(600, 660));
        service.book("before", "r3", "Before", new TimeRange(540, 600));
        service.book("after", "r4", "After", new TimeRange(660, 720));

        List<Room> available = service.findAvailableRooms(600, 660, 4);

        assertThat(available).containsExactly(atlas, cedar, dogwood);
        assertThat(available).doesNotContain(birch);
        assertThatThrownBy(() -> available.clear())
                .isInstanceOf(UnsupportedOperationException.class);
        assertThat(service.bookingsFor("r2")).hasSize(1);
        assertThat(service.bookingsFor("r1")).isEmpty();
    }

    @Test
    void capacityIsAnInclusiveMinimumAndNoCapacityMeansNoRooms() {
        RoomBookingService service = new RoomBookingService();
        Room small = service.addRoom(new Room("r1", "Atlas", 4));
        Room medium = service.addRoom(new Room("r2", "Birch", 8));
        Room large = service.addRoom(new Room("r3", "Cedar", 12));
        service.book("blocked", "r1", "Small room busy", new TimeRange(600, 660));

        assertThat(service.findAvailableRooms(600, 660, 8)).containsExactly(medium, large);
        assertThat(service.findAvailableRooms(600, 660, 12)).containsExactly(large);
        assertThat(service.findAvailableRooms(600, 660, 13)).isEmpty();
        assertThat(service.findAvailableRooms(600, 660, 1)).containsExactly(medium, large);
        assertThat(service.findAvailableRooms(600, 660, 1)).doesNotContain(small);
    }

    @Test
    void overlapInsideTheRequestedRangeStillMakesARoomUnavailable() {
        RoomBookingService service = new RoomBookingService();
        Room room = service.addRoom(new Room("r1", "Atlas", 4));
        service.book("existing", "r1", "Existing", new TimeRange(600, 660));

        assertThat(service.findAvailableRooms(599, 661, 1)).isEmpty();
        assertThat(service.findAvailableRooms(660, 720, 1)).containsExactly(room);
    }

    @Test
    void validatesTheRequestedIntervalAndCapacity() {
        RoomBookingService service = new RoomBookingService();
        service.addRoom(new Room("r1", "Atlas", 4));

        assertThatThrownBy(() -> service.findAvailableRooms(-1, 10, 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.findAvailableRooms(600, 600, 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.findAvailableRooms(600, 1441, 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.findAvailableRooms(600, 660, 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.findAvailableRooms(600, 660, -1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(service.findAvailableRooms(0, 1440, 4)).hasSize(1);
    }
}
