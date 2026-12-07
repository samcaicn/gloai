package com.yunke.module_auxiliary.util;
public class DisplayUtil {
    private static int windowHeight;
    private static int windowWidth;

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
        return com.yunke.module_auxiliary.util.DisplayUtil.getDisplayMetrics(p0).densityDpi;
    }

    public static android.util.DisplayMetrics getDisplayMetrics(android.content.Context p0)
    {
        return p0.getResources().getDisplayMetrics();
    }

    public static int getHeight(android.content.Context p1)
    {
        if (com.yunke.module_auxiliary.util.DisplayUtil.windowHeight == 0) {
            com.yunke.module_auxiliary.util.DisplayUtil.windowHeight = p1.getResources().getDisplayMetrics().heightPixels;
        }
        return com.yunke.module_auxiliary.util.DisplayUtil.windowHeight;
    }

    public static int getWidth(android.content.Context p1)
    {
        if (com.yunke.module_auxiliary.util.DisplayUtil.windowWidth == 0) {
            com.yunke.module_auxiliary.util.DisplayUtil.windowWidth = p1.getResources().getDisplayMetrics().widthPixels;
        }
        return com.yunke.module_auxiliary.util.DisplayUtil.windowWidth;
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
