package com.yunke.auxiliary.util;
public class DisplayUtil {
    private static int windowHeight;
    private static int windowWidth;

    static DisplayUtil()
    {
        return;
    }

    public DisplayUtil()
    {
        return;
    }

    public static int dip2px(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public static float dip2px_f(android.content.Context p0, float p1)
    {
        return ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608);
    }

    public static int getDensityDpi(android.content.Context p0)
    {
        return com.yunke.auxiliary.util.DisplayUtil.getDisplayMetrics(p0).densityDpi;
    }

    public static android.util.DisplayMetrics getDisplayMetrics(android.content.Context p0)
    {
        return p0.getResources().getDisplayMetrics();
    }

    public static int getHeight(android.content.Context p1)
    {
        if (com.yunke.auxiliary.util.DisplayUtil.windowHeight == 0) {
            com.yunke.auxiliary.util.DisplayUtil.windowHeight = p1.getResources().getDisplayMetrics().heightPixels;
        }
        return com.yunke.auxiliary.util.DisplayUtil.windowHeight;
    }

    public static int getNavigationBarHeight(android.content.Context p4)
    {
        int v0_1 = p4.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (v0_1 <= 0) {
            return 0;
        } else {
            return p4.getResources().getDimensionPixelSize(v0_1);
        }
    }

    public static int getWidth(android.content.Context p1)
    {
        if (com.yunke.auxiliary.util.DisplayUtil.windowWidth == 0) {
            com.yunke.auxiliary.util.DisplayUtil.windowWidth = p1.getResources().getDisplayMetrics().widthPixels;
        }
        return com.yunke.auxiliary.util.DisplayUtil.windowWidth;
    }

    public static int px2dip(android.content.Context p0, float p1)
    {
        return ((int) ((p1 / p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public static float px2dip_f(android.content.Context p0, float p1)
    {
        return ((p1 / p0.getResources().getDisplayMetrics().density) + 1056964608);
    }

    public static int px2sp(android.content.Context p0, float p1)
    {
        return ((int) ((p1 / p0.getResources().getDisplayMetrics().scaledDensity) + 1056964608));
    }

    public static int sp2px(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().scaledDensity) + 1056964608));
    }
}
