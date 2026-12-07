package com.yunke.earphonehub;
public final class RecordState {
    public static final int ACTIVE = 2;
    public static final com.yunke.earphonehub.RecordState INSTANCE = None;
    public static final int STARTING = 1;
    public static final int STOPPED;

    static RecordState()
    {
        com.yunke.earphonehub.RecordState.INSTANCE = new com.yunke.earphonehub.RecordState();
        return;
    }

    private RecordState()
    {
        return;
    }
}
