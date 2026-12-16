package com.ss.android.socialbase.downloader.constants;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum RetryDelayStatus {
    DELAY_RETRY_NONE,
    DELAY_RETRY_WAITING,
    DELAY_RETRY_DOWNLOADING,
    DELAY_RETRY_DOWNLOADED;

    public static RetryDelayStatus valueOf(String str) {
        return (RetryDelayStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(RetryDelayStatus.class, str), RetryDelayStatus.class, "com.byted.broadcast.lite");
    }
}
