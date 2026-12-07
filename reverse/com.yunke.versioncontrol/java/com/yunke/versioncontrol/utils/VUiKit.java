package com.yunke.versioncontrol.utils;
public class VUiKit {
    private static final org.jdeferred.android.AndroidDeferredManager gDM;
    private static final android.os.Handler gUiHandler;

    static VUiKit()
    {
        com.yunke.versioncontrol.utils.VUiKit.gDM = new org.jdeferred.android.AndroidDeferredManager();
        com.yunke.versioncontrol.utils.VUiKit.gUiHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public VUiKit()
    {
        return;
    }

    public static org.jdeferred.android.AndroidDeferredManager defer()
    {
        return com.yunke.versioncontrol.utils.VUiKit.gDM;
    }

    public static int dpToPx(android.content.Context p1, int p2)
    {
        return ((int) android.util.TypedValue.applyDimension(1, ((float) p2), p1.getResources().getDisplayMetrics()));
    }

    public static void post(Runnable p1)
    {
        com.yunke.versioncontrol.utils.VUiKit.gUiHandler.post(p1);
        return;
    }

    public static void postDelayed(long p1, Runnable p3)
    {
        com.yunke.versioncontrol.utils.VUiKit.gUiHandler.postDelayed(p3, p1);
        return;
    }

    public static void sleep(long p0)
    {
        try {
            Thread.sleep(p0);
            return;
        } catch (InterruptedException v0_1) {
            v0_1.printStackTrace();
            return;
        }
    }
}
