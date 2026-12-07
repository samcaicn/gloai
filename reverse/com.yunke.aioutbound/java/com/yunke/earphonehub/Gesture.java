package com.yunke.earphonehub;
public final class Gesture {
    public static final int DOUBLE = 2;
    public static final com.yunke.earphonehub.Gesture INSTANCE = None;
    public static final int LONG = 4;
    public static final int SINGLE = 1;
    public static final int TRIPLE = 3;
    public static final int UNKNOWN;

    static Gesture()
    {
        com.yunke.earphonehub.Gesture.INSTANCE = new com.yunke.earphonehub.Gesture();
        return;
    }

    private Gesture()
    {
        return;
    }
}
