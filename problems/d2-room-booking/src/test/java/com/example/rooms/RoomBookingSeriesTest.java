package com.example.rooms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * recurring bookings, generated IDs and all-or-nothing writes.
 */
class RoomBookingSeriesTest {

    private RoomBookingService service;
    private Room atlas;

    @BeforeEach
    void setUp() {
        service = new RoomBookingService();
        atlas = service.addRoom(new Room("r1", "Atlas", 4));
    }

    @Test
    void booksBackToBackOccurrencesAndReturnsAnUnmodifiableSeries() {
        List<Booking> series = service.bookSeries(
                "sync", "r1", "Daily sync", new TimeRange(540, 570), 3, 30);

        assertThat(series).containsExactly(
                new Booking("sync-1", "r1", "Daily sync", new TimeRange(540, 570)),
                new Booking("sync-2", "r1", "Daily sync", new TimeRange(570, 600)),
                new Booking("sync-3", "r1", "Daily sync", new TimeRange(600, 630)));
        assertThat(service.bookingsFor("r1")).containsExactlyElementsOf(series);
        assertThatThrownBy(() -> series.clear())
                .isInstanceOf(UnsupportedOperationException.class);
        assertThat(service.bookingsFor("r1")).hasSize(3);
        assertThat(service.getRoom("r1")).isEqualTo(atlas);
    }

    @Test
    void occurrencesMayTouchExistingBookingsOnEitherSide() {
        Booking existing = service.book("blocker", "r1", "Existing", new TimeRange(600, 630));

        List<Booking> series = service.bookSeries(
                "hourly", "r1", "Sync", new TimeRange(570, 600), 3, 60);

        assertThat(series).extracting(booking -> booking.timeRange()).containsExactly(
                new TimeRange(570, 600), new TimeRange(630, 660), new TimeRange(690, 720));
        assertThat(service.bookingsFor("r1")).containsExactly(
                series.get(0), existing, series.get(1), series.get(2));
    }

    @Test
    void conflictOnALaterOccurrenceLeavesNoEarlierOccurrenceOrIdBehind() {
        Booking blocker = service.book("blocker", "r1", "Existing", new TimeRange(660, 690));

        assertThatThrownBy(() -> service.bookSeries(
                "series-1", "r1", "Planning", new TimeRange(540, 570), 3, 60))
                .isInstanceOf(IllegalStateException.class);

        assertThat(service.bookingsFor("r1")).containsExactly(blocker);
        // The free first slot and its generated ID were not reserved by the failed series.
        Booking single = service.book("series-1-1", "r1", "Single", new TimeRange(540, 570));
        assertThat(service.bookingsFor("r1")).containsExactly(single, blocker);
    }

    @Test
    void validatesEverySeriesParameterBeforeChangingState() {
        TimeRange morning = new TimeRange(540, 570); // 30 minutes

        assertThatThrownBy(() -> service.bookSeries(" ", "r1", "Sync", morning, 2, 30))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.bookSeries("s", " ", "Sync", morning, 2, 30))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.bookSeries("s", "r1", " ", morning, 2, 30))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.bookSeries("s", "r1", "Sync", morning, 0, 30))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.bookSeries("s", "r1", "Sync", morning, -1, 30))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.bookSeries("s", "r1", "Sync", morning, 2, 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.bookSeries("s", "r1", "Sync", morning, 2, -30))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.bookSeries("s", "r1", "Sync", morning, 2, 29))
                .isInstanceOf(IllegalArgumentException.class);
        // Second occurrence would be [1440, 1470), beyond the end of the day.
        assertThatThrownBy(() -> service.bookSeries(
                "s", "r1", "Late", new TimeRange(1380, 1410), 2, 60))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.bookSeries("s", "missing", "Sync", morning, 2, 30))
                .isInstanceOf(NoSuchElementException.class);

        assertThat(service.bookingsFor("r1")).isEmpty();
        List<Booking> accepted = service.bookSeries("s", "r1", "Sync", morning, 1, 30);
        assertThat(accepted).containsExactly(
                new Booking("s-1", "r1", "Sync", morning));
    }

    @Test
    void generatedIdCollisionRejectsWholeSeriesWithoutPartialWrites() {
        service.addRoom(new Room("r2", "Birch", 8));
        service.book("s-2", "r2", "Existing elsewhere", new TimeRange(900, 930));

        assertThatThrownBy(() -> service.bookSeries(
                "s", "r1", "New series", new TimeRange(540, 570), 3, 30))
                .isInstanceOf(IllegalArgumentException.class);

        assertThat(service.bookingsFor("r1")).isEmpty();
        assertThat(service.bookingsFor("r2")).extracting(Booking::bookingId).containsExactly("s-2");
    }
}
