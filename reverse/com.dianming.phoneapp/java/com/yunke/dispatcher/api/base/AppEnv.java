package com.yunke.dispatcher.api.base;
public class AppEnv {
    private static volatile android.content.Context appContext;

    public AppEnv()
    {
        return;
    }

    public static android.content.Context getAppContext()
    {
        return com.yunke.dispatcher.api.base.AppEnv.appContext;
    }

    public static String getAppPackage()
    {
        if (com.yunke.dispatcher.api.base.AppEnv.appContext != null) {
            return com.yunke.dispatcher.api.base.AppEnv.appContext.getPackageName();
        } else {
            return "";
        }
    }

    public static boolean isInitContext()
    {
        if (com.yunke.dispatcher.api.base.AppEnv.appContext == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void setAppContext(android.content.Context p1)
    {
        if (com.yunke.dispatcher.api.base.AppEnv.appContext == null) {
            com.yunke.dispatcher.api.base.AppEnv.appContext = p1;
        }
        return;
    }
}
