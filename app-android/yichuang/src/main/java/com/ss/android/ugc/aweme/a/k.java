package com.ss.android.ugc.aweme.a;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ThreadPoolType.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum k {
    IO,
    DEFAULT,
    BACKGROUND,
    SCHEDULED,
    SERIAL,
    FIXED;

    public static k valueOf(String str) {
        return (k) ZeusTransformUtils.preCheckCast(Enum.valueOf(k.class, str), k.class, "com.byted.broadcast.lite");
    }
}
