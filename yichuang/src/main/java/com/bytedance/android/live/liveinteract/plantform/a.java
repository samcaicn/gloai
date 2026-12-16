package com.bytedance.android.live.liveinteract.plantform;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AudienceState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum a {
    NONE,
    APPLY,
    APPLY_SUCCESS,
    JOIN,
    JOIN_SUCCESS,
    TURN_ON,
    TURN_ON_SUCCESS,
    TURN_OFF,
    TURN_OFF_SUCCESS,
    LEAVE;

    public static a valueOf(String str) {
        return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
    }
}
