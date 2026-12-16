package io.reactivex.annotations;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum BackpressureKind {
    PASS_THROUGH,
    FULL,
    SPECIAL,
    UNBOUNDED_IN,
    ERROR,
    NONE;

    public static BackpressureKind valueOf(String str) {
        return (BackpressureKind) ZeusTransformUtils.preCheckCast(Enum.valueOf(BackpressureKind.class, str), BackpressureKind.class, "com.byted.broadcast.lite");
    }
}
