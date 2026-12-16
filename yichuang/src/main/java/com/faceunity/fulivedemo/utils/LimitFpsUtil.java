package com.faceunity.fulivedemo.utils;

import android.os.SystemClock;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class LimitFpsUtil {
    public static final int DEFAULT_FPS = 30;
    private static final String TAG = "LimitFpsUtil";
    private static long expectedFrameTimeMs = 33;
    private static long frameStartTimeMs;
    private static long startTimeMs;

    private LimitFpsUtil() {
    }

    public static double averageFrameRate(int i) {
        double elapsedRealtime = (i * 1000.0d) / (SystemClock.elapsedRealtime() - startTimeMs);
        startTimeMs = SystemClock.elapsedRealtime();
        return elapsedRealtime;
    }

    public static void limitFrameRate() {
        long elapsedRealtime = expectedFrameTimeMs - (SystemClock.elapsedRealtime() - frameStartTimeMs);
        if (elapsedRealtime > 0) {
            SystemClock.sleep(elapsedRealtime);
        }
        frameStartTimeMs = SystemClock.elapsedRealtime();
    }

    public static void setTargetFps(int i) {
        expectedFrameTimeMs = i > 0 ? PlatformPageAdapter.MIN_CLICK_INTERVAL / i : 0L;
        frameStartTimeMs = 0L;
        startTimeMs = 0L;
    }
}
