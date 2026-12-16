package io.reactivex;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum BackpressureOverflowStrategy {
    ERROR,
    DROP_OLDEST,
    DROP_LATEST;

    public static BackpressureOverflowStrategy valueOf(String str) {
        return (BackpressureOverflowStrategy) ZeusTransformUtils.preCheckCast(Enum.valueOf(BackpressureOverflowStrategy.class, str), BackpressureOverflowStrategy.class, "com.byted.broadcast.lite");
    }
}
