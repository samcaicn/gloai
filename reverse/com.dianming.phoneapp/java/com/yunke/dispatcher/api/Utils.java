package com.yunke.dispatcher.api;
public class Utils {

    public Utils()
    {
        return;
    }

    public static boolean hasDispatcherProvider(android.content.Context p4)
    {
        try {
            p4.getPackageManager().getProviderInfo(new android.content.ComponentName(p4, "com.yun.access.assist.provider"), 0);
            return 1;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }
}
