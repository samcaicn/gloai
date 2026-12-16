package com.motion.core.utils;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class MathUtil {
    private static final String ASSERTION_ERROR_MESSAGE = "Max must be greater than Min";
    public static final float DEG_0F = 0.0f;
    public static final int DEG_0I = 0;
    public static final float DEG_180F = 180.0f;
    public static final int DEG_180I = 180;
    public static final float DEG_270F = 270.0f;
    public static final int DEG_270I = 270;
    public static final int DEG_360I = 360;
    public static final float DEG_90F = 90.0f;
    public static final int DEG_90I = 90;
    private static final float EPSILON = 1.0E-6f;
    public static final int RESULT_ERROR = -1;
    private static final String TAG = "MathUtil";

    public static int clamp(int x, int min, int max) {
        if (min > max) {
            Log.e(TAG, "[clamp] fail: Max must be greater than Min");
            return -1;
        }
        if (x > max) {
            return max;
        }
        if (x < min) {
            return min;
        }
        return x;
    }

    public static float getClampedMappingPercent(int progress, int min, int max) {
        if (min > max) {
            Log.e(TAG, "[clamp] fail: Max must be greater than Min");
            return -1.0f;
        }
        return (clamp(progress, min, max) - min) / (max - min);
    }

    public static float getLinearMappingValue(float progress, float min, float max) {
        if (min > max) {
            Log.e(TAG, "[clamp] fail: Max must be greater than Min");
            return -1.0f;
        }
        return ((max - min) * progress) + min;
    }

    public static boolean floatEquals(float a, float b) {
        return Math.abs(a - b) < EPSILON;
    }
}
