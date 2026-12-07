package com.yunke.enterprise.service.common;
public class ScreenUtils {

    public ScreenUtils()
    {
        return;
    }

    public static int getScreenHeight(android.content.Context p1)
    {
        int v1_4 = ((android.view.WindowManager) p1.getSystemService("window"));
        if (v1_4 != 0) {
            android.graphics.Point v0_2 = new android.graphics.Point();
            v1_4.getDefaultDisplay().getRealSize(v0_2);
            return v0_2.y;
        } else {
            return -1;
        }
    }

    public static int getStatusBarHeight(android.content.Context p4)
    {
        int v4_2;
        int v0_1 = p4.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (v0_1 <= 0) {
            v4_2 = 0;
        } else {
            v4_2 = p4.getResources().getDimensionPixelSize(v0_1);
        }
        return v4_2;
    }

    public static boolean isInteractive(android.content.Context p1)
    {
        int v1_2 = ((android.os.PowerManager) p1.getSystemService("power"));
        if (v1_2 == 0) {
            return 0;
        } else {
            return v1_2.isInteractive();
        }
    }
}
