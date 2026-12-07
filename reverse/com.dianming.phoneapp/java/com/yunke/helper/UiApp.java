package com.yunke.helper;
public class UiApp extends com.tencent.tinker.loader.app.TinkerApplication {
    public static boolean KEY_IS_OPEN_APP = False;
    public static final String OneKeyAPP_ID = "jIjlXiX9";
    public static final long PROCESS_START_UPTIME = 0;
    private static final String TAG = "AppLogicDelegate";
    public static final String URL_CODE_ENTER = "http://testwxz.et-b.cn/share/development.html?userId=";
    public static final String URL_HELP_DOC = "https://www.kancloud.cn/yunkecncom/weixiaozhu/1533646";
    public static final String URL_INDIVIDUAL_CREATIVITY = "http://testwxz.et-b.cn/share/originality.html?userId=";
    public static final String URL_VIP_INFO = "http://wxz.et-b.cn/share/privileges.html";
    public static boolean isNotification;
    public static Long lastApkConfigRequestTime;
    public static android.app.Application mContext;

    static UiApp()
    {
        com.yunke.helper.UiApp.PROCESS_START_UPTIME = android.os.SystemClock.uptimeMillis();
        com.yunke.helper.UiApp.isNotification = 0;
        com.yunke.helper.UiApp.lastApkConfigRequestTime = Long.valueOf(0);
        com.yunke.helper.UiApp.KEY_IS_OPEN_APP = 0;
        return;
    }

    public UiApp()
    {
        super(15, "com.yunke.helper.rgx.SampleApplicationLike", "com.tencent.tinker.loader.TinkerLoader", 0);
        return;
    }

    protected void attachBaseContext(android.content.Context p1)
    {
        super.attachBaseContext(p1);
        com.yunke.dispatcher.api.base.AppEnv.setAppContext(p1);
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        return;
    }
}
