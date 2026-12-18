package com.ss.bytertc.engine.c_;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: StreamIndex.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum h {
    STREAM_INDEX_MAIN(0),
    STREAM_INDEX_SCREEN(1);

    private int c;

    public static h valueOf(String str) {
        return (h) ZeusTransformUtils.preCheckCast(Enum.valueOf(h.class, str), h.class, "com.byted.broadcast.lite");
    }

    h(int i) {
        this.c = 0;
        this.c = i;
    }

    public int a() {
        return this.c;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this == STREAM_INDEX_MAIN ? "kStreamIndexMain" : "kStreamIndexScreen";
    }
}
