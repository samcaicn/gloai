package com.ss.android.socialbase.downloader.network;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum NetworkQuality {
    POOR,
    MODERATE,
    GOOD,
    EXCELLENT,
    UNKNOWN;

    public static NetworkQuality valueOf(String str) {
        return (NetworkQuality) ZeusTransformUtils.preCheckCast(Enum.valueOf(NetworkQuality.class, str), NetworkQuality.class, "com.byted.broadcast.lite");
    }
}
