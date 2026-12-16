package com.ss.android.socialbase.downloader.constants;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum DownloadCacheSyncStatus {
    SYNC_NONE,
    SYNC_START,
    SYNC_SUCCESS;

    public static DownloadCacheSyncStatus valueOf(String str) {
        return (DownloadCacheSyncStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(DownloadCacheSyncStatus.class, str), DownloadCacheSyncStatus.class, "com.byted.broadcast.lite");
    }
}
