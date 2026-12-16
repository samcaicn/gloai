package com.ss.android.socialbase.downloader.constants;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum AsyncHandleStatus {
    ASYNC_HANDLE_NONE,
    ASYNC_HANDLE_WAITING,
    ASYNC_HANDLE_RESTART,
    ASYNC_HANDLE_DOWNLOADING,
    ASYNC_HANDLE_DOWNLOADED;

    public static AsyncHandleStatus valueOf(String str) {
        return (AsyncHandleStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(AsyncHandleStatus.class, str), AsyncHandleStatus.class, "com.byted.broadcast.lite");
    }
}
