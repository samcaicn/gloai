package com.bytedance.android.livesdk.message.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ReplyType.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum dq {
    None,
    Agree,
    Reject;

    public static dq valueOf(String str) {
        return (dq) ZeusTransformUtils.preCheckCast(Enum.valueOf(dq.class, str), dq.class, "com.byted.broadcast.lite");
    }
}
