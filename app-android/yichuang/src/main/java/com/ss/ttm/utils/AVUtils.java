package com.ss.ttm.utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AVUtils {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class ScaleInfo {
        public int h;
        public int w;
        public int x;
        public int y;
    }

    public static final ScaleInfo getScaleInfoFromSize(float f2, float f3, float f4, float f5) {
        ScaleInfo scaleInfo = new ScaleInfo();
        float f6 = f2 / f3;
        scaleInfo.w = (int) f4;
        scaleInfo.h = (int) (f4 / f6);
        if (scaleInfo.h < f5) {
            scaleInfo.h = (int) f5;
            scaleInfo.w = (int) (f6 * f5);
        }
        scaleInfo.y = ((int) (scaleInfo.h - f5)) >> 1;
        scaleInfo.x = ((int) (scaleInfo.w - f4)) >> 1;
        if (scaleInfo.h > f5) {
            scaleInfo.y = 0 - scaleInfo.y;
        }
        if (scaleInfo.w > f4) {
            scaleInfo.x = 0 - scaleInfo.x;
        }
        return scaleInfo;
    }
}
