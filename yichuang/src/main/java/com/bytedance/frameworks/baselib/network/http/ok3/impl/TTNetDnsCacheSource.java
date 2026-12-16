package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
enum TTNetDnsCacheSource {
    UNKNOWN(-1),
    SOURCE_HTTPDNS(3),
    SOURCE_PROC(6),
    SOURCE_PRELOAD_BATCH_HTTPDNS(7),
    SOURCE_ASYNC_BATCH_HTTPDNS(8);

    final int mValue;

    TTNetDnsCacheSource(int i) {
        this.mValue = i;
    }

    public static TTNetDnsCacheSource valueOf(String str) {
        return (TTNetDnsCacheSource) ZeusTransformUtils.preCheckCast(Enum.valueOf(TTNetDnsCacheSource.class, str), TTNetDnsCacheSource.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
