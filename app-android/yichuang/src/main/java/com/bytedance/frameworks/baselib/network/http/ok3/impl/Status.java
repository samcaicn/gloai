package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
enum Status {
    UNKNOWN,
    SUCCESS,
    IO_PENDING,
    CANCELED,
    FAILED;

    public static Status valueOf(String str) {
        return (Status) ZeusTransformUtils.preCheckCast(Enum.valueOf(Status.class, str), Status.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
