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
        CyclicBarrier bothHaveRead = new CyclicBarrier(2);
        EntryExitTracker tracker = new EntryExitTracker(new HashMap<String, Boolean>() {
            @Override
            public Boolean get(Object key) {
                Boolean value = super.get(key);
                try {
                    bothHaveRead.await(5, TimeUnit.SECONDS);
                } catch (Exception e) {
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
    }
}
