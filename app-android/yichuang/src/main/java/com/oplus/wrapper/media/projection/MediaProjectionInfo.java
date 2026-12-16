package com.oplus.wrapper.media.projection;

import android.os.UserHandle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaProjectionInfo {
    private final android.media.projection.MediaProjectionInfo mMediaProjectionInfo;

    public MediaProjectionInfo(android.media.projection.MediaProjectionInfo mediaProjectionInfo) {
        this.mMediaProjectionInfo = mediaProjectionInfo;
    }

    public String getPackageName() {
        return this.mMediaProjectionInfo.getPackageName();
    }

    public UserHandle getUserHandle() {
        return this.mMediaProjectionInfo.getUserHandle();
    }
}
