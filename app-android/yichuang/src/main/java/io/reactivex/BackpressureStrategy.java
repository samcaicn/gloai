package io.reactivex;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum BackpressureStrategy {
    MISSING,
    ERROR,
    BUFFER,
    DROP,
    LATEST;

    public static BackpressureStrategy valueOf(String str) {
        return (BackpressureStrategy) ZeusTransformUtils.preCheckCast(Enum.valueOf(BackpressureStrategy.class, str), BackpressureStrategy.class, "com.byted.broadcast.lite");
    }
}
