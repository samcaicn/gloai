package com.yunke.earphonehub;
public final class AvailabilityLevel {
    public static final int AVAILABLE = 0;
    public static final int BUSY = 1;
    public static final com.yunke.earphonehub.AvailabilityLevel INSTANCE = None;
    public static final int UNAVAILABLE = 2;

    static AvailabilityLevel()
    {
        com.yunke.earphonehub.AvailabilityLevel.INSTANCE = new com.yunke.earphonehub.AvailabilityLevel();
        return;
    }

    private AvailabilityLevel()
    {
        return;
    }
}
