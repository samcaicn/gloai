package com.LanSongSDK.box;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public enum LSODataFormatType {
    RGBA(0),
    NV21(1),
    NV12(2),
    YUV420P(3);


    /* renamed from: a, reason: collision with root package name */
    private final int f8922a;

    LSODataFormatType(int i2) {
        this.f8922a = i2;
    }

    public final int value() {
        return this.f8922a;
    }
}
