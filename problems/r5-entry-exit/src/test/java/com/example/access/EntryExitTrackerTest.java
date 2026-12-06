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
        for (int round = 0; round < 200; round++) {
            EntryExitTracker tracker = new EntryExitTracker();
            ExecutorService pool = Executors.newFixedThreadPool(2);
            CyclicBarrier barrier = new CyclicBarrier(2);
            java.util.concurrent.atomic.AtomicInteger accepted = new java.util.concurrent.atomic.AtomicInteger();

            Callable<Void> task = () -> {
                barrier.await();
                if (tracker.enter("e1")) {
                    accepted.incrementAndGet();
                }
                return null;
            };

            Future<?> a = pool.submit(task);
            Future<?> b = pool.submit(task);
            a.get(5, TimeUnit.SECONDS);
            b.get(5, TimeUnit.SECONDS);
            pool.shutdown();

            assertThat(accepted.get()).as("round " + round).isEqualTo(1);
        }
    }
}
