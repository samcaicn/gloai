package com.yunke.versioncontrol.utils;
public class YunkeSwitch {
    public static final boolean ADB_LOG_ENABLED = True;
    public static final String DISABLE_SET_APP_WHITE_LIST = "disabled";
    private static final int DOMAIN_REQUEST_URL_TYPE = 1;
    public static final boolean ENABLE_INSTALLED_GRANT_PERMISSION = True;
    public static final String ENABLE_SET_APP_WHITE = "ENABLE_SET_APP_WHITE";
    public static final String ENABLE_SET_APP_WHITE_LIST = "enabled";
    private static final String TAG = "YunkeSwitch";
    private static android.content.Context mContext;

    public YunkeSwitch()
    {
        return;
    }

    public static void setContext(android.content.Context p0)
    {
        com.yunke.versioncontrol.utils.YunkeSwitch.mContext = p0;
        return;
    }
}
