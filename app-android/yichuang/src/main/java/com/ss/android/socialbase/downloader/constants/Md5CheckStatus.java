package com.ss.android.socialbase.downloader.constants;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum Md5CheckStatus {
    VALID,
    INVALID_FILE_NO_EXIST,
    INVALID_FILE_MD5_EMPTY,
    INVALID_MD5_NOT_EQUALS;

    public static Md5CheckStatus valueOf(String str) {
        return (Md5CheckStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(Md5CheckStatus.class, str), Md5CheckStatus.class, "com.byted.broadcast.lite");
    }
}
