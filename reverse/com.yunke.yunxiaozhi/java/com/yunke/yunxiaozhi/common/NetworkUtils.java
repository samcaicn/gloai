package com.yunke.yunxiaozhi.common;
public final class NetworkUtils {

    private NetworkUtils()
    {
        return;
    }

    public static boolean isAvailable(android.content.Context p3)
    {
        int v0 = 0;
        try {
            boolean v3_5 = ((android.net.ConnectivityManager) p3.getApplicationContext().getSystemService("connectivity"));
        } catch (boolean v3_2) {
            com.yunke.yunxiaozhi.common.XzLog.e("网络", "网络状态判断异常，按无网处理", v3_2);
            return 0;
        }
        if (v3_5) {
            boolean v3_6 = v3_5.getActiveNetworkInfo();
            if ((v3_6) && (v3_6.isConnected())) {
                v0 = 1;
            }
            return v0;
        } else {
            return 0;
        }
    }
}
