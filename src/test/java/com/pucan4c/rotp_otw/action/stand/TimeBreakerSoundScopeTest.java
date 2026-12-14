package com.pucan4c.rotp_otw.action.stand;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.concurrent.atomic.AtomicBoolean;

public class TimeBreakerSoundScopeTest {
    @Test
    public void scopeIsRestoredAfterNestedCallsAndExceptions() {
        assertFalse(TimeBreakerSoundScope.isActive());
        TimeBreakerSoundScope.run(() -> {
            assertTrue(TimeBreakerSoundScope.isActive());
            TimeBreakerSoundScope.run(() -> assertTrue(TimeBreakerSoundScope.isActive()));
            assertTrue(TimeBreakerSoundScope.isActive());
        });
        assertFalse(TimeBreakerSoundScope.isActive());
        try {
            TimeBreakerSoundScope.run(() -> { throw new IllegalStateException(); });
            fail("Expected exception");
        }
        catch (IllegalStateException expected) {
            assertFalse(TimeBreakerSoundScope.isActive());
        }
    }

    @Test
    public void scopeDoesNotAffectOtherThreads() throws InterruptedException {
        AtomicBoolean observed = new AtomicBoolean(true);
        TimeBreakerSoundScope.run(() -> {
            Thread thread = new Thread(() -> observed.set(TimeBreakerSoundScope.isActive()));
            thread.start();
            try {
                thread.join();
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new AssertionError(e);
            }
        });
        assertFalse(observed.get());
    }
}
