package com.example.access;

import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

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
        for (int round = 0; round < 300; round++) {
            EntryExitTracker tracker = new EntryExitTracker();
            ExecutorService pool = Executors.newFixedThreadPool(8);
            CyclicBarrier barrier = new CyclicBarrier(8);
            java.util.concurrent.atomic.AtomicInteger accepted = new java.util.concurrent.atomic.AtomicInteger();

            Callable<Void> task = () -> {
                barrier.await();
                if (tracker.enter("e1")) {
                    accepted.incrementAndGet();
                }
                return null;
            };

            java.util.List<Future<?>> futures = new java.util.ArrayList<>();
            for (int i = 0; i < 8; i++) {
                futures.add(pool.submit(task));
            }
            for (Future<?> future : futures) {
                future.get(5, TimeUnit.SECONDS);
            }
            pool.shutdown();

            assertThat(accepted.get()).as("round " + round).isEqualTo(1);
        }
    }
}
