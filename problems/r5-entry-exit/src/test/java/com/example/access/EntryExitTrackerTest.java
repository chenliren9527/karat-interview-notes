package com.example.access;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

class EntryExitTrackerTest {

    @Test
    void exitWithoutEntryIsRejected() {
        EntryExitTracker tracker = new EntryExitTracker();

        assertThat(tracker.exit("e1")).isFalse();
        assertThat(tracker.enter("e1")).isTrue();
        assertThat(tracker.exit("e1")).isTrue();
    }

    @Test
    void onlyOneConcurrentEntryIsAccepted() throws Exception {
        EntryExitTracker tracker = new EntryExitTracker(new HashMap<String, Boolean>() {
            @Override
            public Boolean get(Object key) {
                Boolean value = super.get(key);
                try {
                    // Amplifies the check-then-act window: an unsynchronized
                    // implementation lets both threads observe false here and
                    // both enter, while a synchronized one serializes get-then-put.
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
                return value;
            }
        });

        ExecutorService pool = Executors.newFixedThreadPool(2);
        AtomicInteger accepted = new AtomicInteger();
        Runnable task = () -> {
            if (tracker.enter("e1")) {
                accepted.incrementAndGet();
            }
        };

        Future<?> first = pool.submit(task);
        Future<?> second = pool.submit(task);
        first.get(5, TimeUnit.SECONDS);
        second.get(5, TimeUnit.SECONDS);
        pool.shutdown();

        assertThat(accepted.get()).isEqualTo(1);
        assertThat(tracker.isInside("e1")).isTrue();
    }

    @Test
    void onlyOneConcurrentExitIsAccepted() throws Exception {
        EntryExitTracker tracker = new EntryExitTracker(new HashMap<String, Boolean>() {
            @Override
            public Boolean get(Object key) {
                Boolean value = super.get(key);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
                return value;
            }
        });
        assertThat(tracker.enter("e1")).isTrue();

        ExecutorService pool = Executors.newFixedThreadPool(2);
        AtomicInteger accepted = new AtomicInteger();
        Runnable task = () -> {
            if (tracker.exit("e1")) {
                accepted.incrementAndGet();
            }
        };

        Future<?> first = pool.submit(task);
        Future<?> second = pool.submit(task);
        first.get(5, TimeUnit.SECONDS);
        second.get(5, TimeUnit.SECONDS);
        pool.shutdown();

        assertThat(accepted.get()).isEqualTo(1);
        assertThat(tracker.isInside("e1")).isFalse();
    }
}
