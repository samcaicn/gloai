package com.ss.ugc.live.b.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MessageStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum c {
    HTTP,
    WS;

    public static c valueOf(String str) {
        return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
    }
}
