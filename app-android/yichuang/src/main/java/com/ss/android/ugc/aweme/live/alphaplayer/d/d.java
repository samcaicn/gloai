package com.ss.android.ugc.aweme.live.alphaplayer.d;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PlayerState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum d {
    NOT_PREPARED,
    PREPARED,
    STARTED,
    PAUSED,
    STOPPED,
    RELEASE;

    public static d valueOf(String str) {
        return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
    }
}
