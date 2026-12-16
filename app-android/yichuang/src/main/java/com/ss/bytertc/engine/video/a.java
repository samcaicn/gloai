package com.ss.bytertc.engine.video;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FrameRate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum a {
    FRAME_RATE_FPS_1(1),
    FRAME_RATE_FPS_7(7),
    FRAME_RATE_FPS_10(10),
    FRAME_RATE_FPS_15(15),
    FRAME_RATE_FPS_24(24),
    FRAME_RATE_FPS_30(30);


    /* renamed from: g, reason: collision with root package name */
    private final int f1031g;

    public static a valueOf(String str) {
        return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
    }

    a(int i) {
        this.f1031g = i;
    }
}
