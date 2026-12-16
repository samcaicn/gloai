package com.oplus.dynamicframerate.util;

import android.os.Trace;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FramerateUtil {
    public static final int FRAMERATE_120 = 120;
    public static final int FRAMERATE_144 = 144;
    public static final int FRAMERATE_30 = 30;
    public static final int FRAMERATE_40 = 40;
    public static final int FRAMERATE_60 = 60;
    public static final int FRAMERATE_72 = 72;
    public static final int FRAMERATE_90 = 90;
    public static final int FRAMERATE_DEFAULT = 0;
    public static final int FRAME_INTERVAL_COMPARE_GAP = 500000;
    public static final int IDLE_STABLE_FRAME_COUNT = 3;
    public static final float INFINITY_VELOCITY = 10000.0f;
    public static final int SCREEN_IDLE_REFRESH_THRESHOLD_MS = 100;
    public static final int STABLE_FRAME_COUNT = 7;
    public static final int TYPE_ID_OVER_SCROLLER_FLING = 10003;
    public static final int TYPE_ID_OVER_SCROLLER_ON_SCREEN_SCROLL = 10001;
    public static final int TYPE_ID_OVER_SCROLLER_START_SCROLL = 10002;
    public static final int TYPE_ID_SCROLLER_START_SCROLL = 10005;
    private static long sFrameIntervalNanos;
    public static final int[] FRAMERATE_LIST = {120, 90, 60};
    public static final long NANOS_PER_SECOND = 1000000000;
    public static final long[] FRAME_INTERVALS = {NANOS_PER_SECOND / FRAMERATE_LIST[0], NANOS_PER_SECOND / FRAMERATE_LIST[1], NANOS_PER_SECOND / FRAMERATE_LIST[2]};
    private static int sFrameRateThreshold = FRAMERATE_LIST[0];
    private static long sFrameRateThresholdInterval = NANOS_PER_SECOND / sFrameRateThreshold;

    public static int getFramerateFromInterval(long frameIntervalNanos) {
        for (int i = 0; i < FRAME_INTERVALS.length; i++) {
            if (Math.abs(FRAME_INTERVALS[i] - frameIntervalNanos) < 500000) {
                return FRAMERATE_LIST[i];
            }
        }
        return FRAMERATE_LIST[0];
    }

    public static long getFrameIntervalFromFramerate(int framerate) {
        if (framerate <= 0) {
            return FRAME_INTERVALS[0];
        }
        return NANOS_PER_SECOND / framerate;
    }

    public static boolean isInSameVsync(long nanos0, long nanos1) {
        return Math.abs(nanos0 - nanos1) < 500000;
    }

    public static boolean isSameFrameInterval(long interval1, long interval2) {
        return Math.abs(interval1 - interval2) < 500000;
    }

    public static void updateFramerateThreshold(int threshold) {
        Trace.traceCounter(8L, "FrameRateThreshold", threshold);
        sFrameRateThreshold = threshold;
        sFrameRateThresholdInterval = NANOS_PER_SECOND / sFrameRateThreshold;
    }

    public static int getFramerateThreshold() {
        return sFrameRateThreshold;
    }

    public static long getFrameRateThresholdInterval() {
        return sFrameRateThresholdInterval;
    }

    public static void updateFrameIntervalNanos(long frameIntervalNanos) {
        sFrameIntervalNanos = frameIntervalNanos;
    }

    public static long getFrameIntervalNanos() {
        return sFrameIntervalNanos;
    }

    public static long get60HzIntervalNanos() {
        return FRAME_INTERVALS[FRAME_INTERVALS.length - 1];
    }
}
