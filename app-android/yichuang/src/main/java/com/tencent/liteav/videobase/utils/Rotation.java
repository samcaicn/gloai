package com.tencent.liteav.videobase.utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public enum Rotation {
    NORMAL(0),
    ROTATION_90(90),
    ROTATION_180(180),
    ROTATION_270(270);

    private static final Rotation[] e = values();
    public final int mValue;

    Rotation(int i) {
        this.mValue = i;
    }

    public static Rotation a(int i) {
        for (Rotation rotation : e) {
            if (rotation.mValue == i) {
                return rotation;
            }
        }
        return NORMAL;
    }

    public static boolean b(int i) {
        return i == 0 || i == 90 || i == 180 || i == 270;
    }
}
