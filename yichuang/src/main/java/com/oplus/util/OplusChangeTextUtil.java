package com.oplus.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusChangeTextUtil {
    public static final int G1 = 1;
    public static final int G2 = 2;
    public static final int G3 = 3;
    public static final int G4 = 4;
    public static final int G5 = 5;
    public static final int GN = 6;
    private static final float H2 = 1.0f;
    private static final float H3 = 1.1f;
    private static final float H4 = 1.25f;
    private static final float H5 = 1.45f;
    private static final float H6 = 1.65f;
    private static final String TAG = "OplusChangeTextUtil";
    private static final float H1 = 0.9f;
    public static final float[] SCALE_LEVEL = {H1, 1.0f, 1.1f, 1.25f, 1.45f, 1.65f};

    public static float getSuitableFontSize(float textSize, float scale, int level) {
        if (level < 2) {
            return textSize;
        }
        if (level > SCALE_LEVEL.length) {
            level = SCALE_LEVEL.length;
        }
        float textSizeNoScale = textSize / scale;
        switch (level) {
            case 2:
                if (scale < 1.1f) {
                    return 1.0f * textSizeNoScale;
                }
                return 1.1f * textSizeNoScale;
            case 3:
                if (scale < 1.1f) {
                    return 1.0f * textSizeNoScale;
                }
                if (scale < 1.45f) {
                    return 1.1f * textSizeNoScale;
                }
                return 1.25f * textSizeNoScale;
            default:
                if (scale > SCALE_LEVEL[level - 1]) {
                    return SCALE_LEVEL[level - 1] * textSizeNoScale;
                }
                return textSizeNoScale * scale;
        }
    }

    private static float getSuitableFontScale(float scale, int level) {
        if (level < 2) {
            return scale;
        }
        if (level > SCALE_LEVEL.length) {
            level = SCALE_LEVEL.length;
        }
        switch (level) {
            case 2:
                return scale < 1.1f ? 1.0f : 1.1f;
            case 3:
                if (scale < 1.1f) {
                    return 1.0f;
                }
                return scale < 1.45f ? 1.1f : 1.25f;
            default:
                if (scale > SCALE_LEVEL[level - 1]) {
                    return SCALE_LEVEL[level - 1];
                }
                return scale;
        }
    }
}
