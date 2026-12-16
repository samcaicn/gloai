package com.ss.android.socialbase.downloader.constants;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum ListenerType {
    MAIN,
    SUB,
    NOTIFICATION,
    NONE;

    public static ListenerType valueOf(String str) {
        return (ListenerType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ListenerType.class, str), ListenerType.class, "com.byted.broadcast.lite");
    }
}
