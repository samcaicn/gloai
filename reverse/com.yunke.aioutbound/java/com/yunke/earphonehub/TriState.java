package com.yunke.earphonehub;
public final class TriState {
    public static final com.yunke.earphonehub.TriState INSTANCE = None;
    public static final int NO = 0;
    public static final int UNKNOWN = 255;
    public static final int YES = 1;

    static TriState()
    {
        com.yunke.earphonehub.TriState.INSTANCE = new com.yunke.earphonehub.TriState();
        return;
    }

    private TriState()
    {
        return;
    }
}
