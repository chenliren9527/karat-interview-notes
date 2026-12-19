package com.example.rooms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Existing behaviour that must stay green throughout all three stages.
 */
class RoomBookingTest {

    private RoomBookingService service;
    private Room atlas;
    private Room birch;

    @BeforeEach
    void setUp() {
        service = new RoomBookingService();
        atlas = service.addRoom(new Room("r1", "Atlas", 4));
        birch = service.addRoom(new Room("r2", "Birch", 8));
    }

    @Test
    void addsAndRetrievesRooms() {
        assertThat(service.getRoom("r1")).isEqualTo(atlas);
        assertThat(service.getRoom("r2")).isEqualTo(birch);
        assertThatThrownBy(() -> service.addRoom(new Room("r1", "Duplicate", 2)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.getRoom("missing"))
                .isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(() -> new Room(" ", "Bad", 2))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Room("r3", "Bad", 0))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void booksAFreeRoomAndListsItsScheduleByStart() {
        Booking late = service.book("b-late", "r1", "Retro", new TimeRange(660, 720));
        Booking early = service.book("b-early", "r1", "Standup", new TimeRange(540, 600));

        assertThat(late.roomId()).isEqualTo("r1");
        assertThat(early.title()).isEqualTo("Standup");
        assertThat(service.bookingsFor("r1")).containsExactly(early, late);
        assertThat(service.bookingsFor("r2")).isEmpty();
    }

    @Test
    void sameTimeInDifferentRoomsIsAllowed() {
        Booking first = service.book("b1", "r1", "Design", new TimeRange(600, 660));
        Booking second = service.book("b2", "r2", "Review", new TimeRange(600, 660));

        assertThat(service.bookingsFor("r1")).containsExactly(first);
        assertThat(service.bookingsFor("r2")).containsExactly(second);
    }

    @Test
    void overlappingBookingInSameRoomIsRejectedWithoutMutation() {
        Booking original = service.book("b1", "r1", "Design", new TimeRange(600, 660));

        assertThatThrownBy(() -> service.book("b2", "r1", "Conflict", new TimeRange(630, 690)))
                .isInstanceOf(IllegalStateException.class);

        assertThat(service.bookingsFor("r1")).containsExactly(original);
        assertThat(service.bookingsFor("r2")).isEmpty();
    }

    @Test
    void rejectsInvalidBookingInputsAndUnknownRooms() {
        Booking original = service.book("b1", "r1", "Design", new TimeRange(600, 660));

        assertThatThrownBy(() -> service.book(" ", "r1", "Bad", new TimeRange(720, 780)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.book("b-bad", " ", "Bad", new TimeRange(720, 780)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.book("b-bad", "r1", null, new TimeRange(720, 780)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.book("b1", "r1", "Duplicate", new TimeRange(720, 780)))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.book("b-bad", "missing", "Bad", new TimeRange(720, 780)))
                .isInstanceOf(NoSuchElementException.class);
        assertThat(service.bookingsFor("r1")).containsExactly(original);
    }

    @Test
    void scheduleSnapshotIsUnmodifiableAndTimeRangeMustBeValid() {
        Booking original = service.book("b1", "r1", "Design", new TimeRange(600, 660));
        assertThatThrownBy(() -> service.bookingsFor("r1").clear())
                .isInstanceOf(UnsupportedOperationException.class);
        assertThat(service.bookingsFor("r1")).containsExactly(original);

        assertThatThrownBy(() -> new TimeRange(-1, 10))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new TimeRange(600, 600))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new TimeRange(600, 1441))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(new TimeRange(1380, 1440).durationMinutes()).isEqualTo(60);
    }
}
