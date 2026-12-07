package com.yunke.helper.utils;
public class r {

    public r()
    {
        return;
    }

    public static void a(String p3)
    {
        android.os.Looper v0 = android.os.Looper.myLooper();
        if (v0 == null) {
            android.os.Looper.prepare();
            v0 = android.os.Looper.myLooper();
        }
        android.widget.Toast.makeText(com.yunke.helper.UiApp.mContext, p3, 0).show();
        if (v0 != null) {
            android.os.Looper.loop();
            v0.quit();
        }
        return;
    }

    public static void b(String p2, int p3)
    {
        p3 = android.os.Looper.myLooper();
        if (p3 == null) {
            android.os.Looper.prepare();
            p3 = android.os.Looper.myLooper();
        }
        android.widget.Toast.makeText(com.yunke.helper.UiApp.mContext, p2, 0).show();
        if (p3 != null) {
            android.os.Looper.loop();
            p3.quit();
        }
        return;
    }
}
