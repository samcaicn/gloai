package com.ss.android.socialbase.downloader.constants;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum ByteInvalidRetryStatus {
    BYTE_INVALID_RETRY_STATUS_NONE,
    BYTE_INVALID_RETRY_STATUS_RESTART,
    BYTE_INVALID_RETRY_STATUS_DOWNLOADING,
    BYTE_INVALID_RETRY_STATUS_DOWNLOADED;

    public static ByteInvalidRetryStatus valueOf(String str) {
        return (ByteInvalidRetryStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(ByteInvalidRetryStatus.class, str), ByteInvalidRetryStatus.class, "com.byted.broadcast.lite");
    }
}
