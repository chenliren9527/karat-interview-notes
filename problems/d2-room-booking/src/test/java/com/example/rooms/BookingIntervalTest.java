package com.example.rooms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * intervals are half-open, so touching endpoints do not overlap.
 */
class BookingIntervalTest {

    private RoomBookingService service;

    @BeforeEach
    void setUp() {
        service = new RoomBookingService();
        service.addRoom(new Room("r1", "Atlas", 4));
    }

    @Test
    void bookingMayStartExactlyWhenThePreviousBookingEnds() {
        Booking morning = service.book("b1", "r1", "Morning", new TimeRange(540, 600));

        Booking next = service.book("b2", "r1", "Next", new TimeRange(600, 660));

        assertThat(next.timeRange()).isEqualTo(new TimeRange(600, 660));
        assertThat(service.bookingsFor("r1")).containsExactly(morning, next);
    }

    @Test
    void bookingMayEndExactlyWhenTheNextBookingStarts() {
        Booking later = service.book("b2", "r1", "Later", new TimeRange(600, 660));

        Booking earlier = service.book("b1", "r1", "Earlier", new TimeRange(540, 600));

        assertThat(service.bookingsFor("r1")).containsExactly(earlier, later);
    }

    @Test
    void oneMinuteOfRealOverlapIsStillRejected() {
        Booking original = service.book("b1", "r1", "Morning", new TimeRange(540, 600));

        assertThatThrownBy(() -> service.book("b2", "r1", "Too early", new TimeRange(599, 660)))
                .isInstanceOf(IllegalStateException.class);
        assertThat(service.bookingsFor("r1")).containsExactly(original);
    }
}
