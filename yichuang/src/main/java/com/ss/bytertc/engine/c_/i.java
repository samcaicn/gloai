package com.ss.bytertc.engine.c_;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoSourceType.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum i {
    VIDEO_SOURCE_TYPE_EXTERNAL(0),
    VIDEO_SOURCE_TYPE_INTERNAL(1),
    VIDEO_SOURCE_TYPE_ENCODED_WITH_SIMULCAST(2),
    VIDEO_SOURCE_TYPE_ENCODED_WITHOUT_SIMULCAST(3);


    /* renamed from: e, reason: collision with root package name */
    private int f945e;

    public static i valueOf(String str) {
        return (i) ZeusTransformUtils.preCheckCast(Enum.valueOf(i.class, str), i.class, "com.byted.broadcast.lite");
    }

    i(int i) {
        this.f945e = 0;
        this.f945e = i;
    }

    public int a() {
        return this.f945e;
    }
}
