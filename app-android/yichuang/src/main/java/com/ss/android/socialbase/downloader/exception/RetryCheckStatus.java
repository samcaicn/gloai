package com.ss.android.socialbase.downloader.exception;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum RetryCheckStatus {
    RETURN,
    CONTINUE;

    public static RetryCheckStatus valueOf(String str) {
        return (RetryCheckStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(RetryCheckStatus.class, str), RetryCheckStatus.class, "com.byted.broadcast.lite");
    }
}
