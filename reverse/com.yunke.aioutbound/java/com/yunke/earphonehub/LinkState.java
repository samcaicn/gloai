package com.yunke.earphonehub;
public final class LinkState {
    public static final int CONNECTED = 3;
    public static final int CONNECTING = 2;
    public static final int ERROR = 5;
    public static final int IDLE = 0;
    public static final com.yunke.earphonehub.LinkState INSTANCE = None;
    public static final int RECONNECTING = 4;
    public static final int SCANNING = 1;

    static LinkState()
    {
        com.yunke.earphonehub.LinkState.INSTANCE = new com.yunke.earphonehub.LinkState();
        return;
    }

    private LinkState()
    {
        return;
    }
}
