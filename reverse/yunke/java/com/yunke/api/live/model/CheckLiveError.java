package com.yunke.api.live.model;
public final class CheckLiveError {
    public static final com.yunke.api.live.model.CheckLiveError INSTANCE = None;
    public static final int KEY_CAMERA_DISABLE = 4;
    public static final int KEY_GREEN_NO_AUTH = 3;
    public static final int KEY_LAYER_NO_AUTH = 2;
    public static final int KEY_SUCCESS = 0;
    public static final int KEY_TIME_TOO_SHORT = 1;

    static CheckLiveError()
    {
        com.yunke.api.live.model.CheckLiveError.INSTANCE = new com.yunke.api.live.model.CheckLiveError();
        return;
    }

    private CheckLiveError()
    {
        return;
    }
}
