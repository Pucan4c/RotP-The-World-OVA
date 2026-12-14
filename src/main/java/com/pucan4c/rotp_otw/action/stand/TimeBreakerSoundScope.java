package com.pucan4c.rotp_otw.action.stand;

final class TimeBreakerSoundScope {
    private static final ThreadLocal<Boolean> ACTIVE = new ThreadLocal<>();

    private TimeBreakerSoundScope() {}

    static boolean isActive() {
        return Boolean.TRUE.equals(ACTIVE.get());
    }

    static void run(Runnable action) {
        Boolean previous = ACTIVE.get();
        ACTIVE.set(Boolean.TRUE);
        try {
            action.run();
        }
        finally {
            if (previous == null) {
                ACTIVE.remove();
            }
            else {
                ACTIVE.set(previous);
            }
        }
    }
}
