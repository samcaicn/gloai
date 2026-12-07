package com.yunke.earphonehub;
public final class Ear {
    public static final com.yunke.earphonehub.Ear INSTANCE = None;
    public static final int LEFT = 1;
    public static final int RIGHT = 2;
    public static final int UNKNOWN;

    static Ear()
    {
        com.yunke.earphonehub.Ear.INSTANCE = new com.yunke.earphonehub.Ear();
        return;
    }

    private Ear()
    {
        return;
    }
}
