package com.yunke.earphonehub;
public final class HubConstants {
    public static final String ACTION_BIND = "com.yunke.earphonehub.BIND";
    public static final int API_VERSION = 1;
    public static final com.yunke.earphonehub.HubConstants INSTANCE = None;
    public static final int MIN_CLIENT_API_VERSION = 1;
    public static final String PERMISSION = "com.yunke.aioutbound.permission.EARPHONE_HUB";
    public static final int SAMPLE_RATE = 16000;

    static HubConstants()
    {
        com.yunke.earphonehub.HubConstants.INSTANCE = new com.yunke.earphonehub.HubConstants();
        return;
    }

    private HubConstants()
    {
        return;
    }
}
