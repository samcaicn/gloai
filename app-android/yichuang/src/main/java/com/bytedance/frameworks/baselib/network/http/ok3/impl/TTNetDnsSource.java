package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
enum TTNetDnsSource {
    NOT_SET(0),
    SERVE_FROM_CACHE(2),
    SERVE_FROM_PREFER_ADDR(5),
    SERVE_FROM_HTTP_DNS_JOB(6),
    SERVE_FROM_PROC_DNS_JOB(8),
    SERVE_FROM_HARDCODE_HOSTS(9),
    SERVE_FROM_BATCH_PRELOAD(19),
    SERVE_FROM_ASYNC_BATCH_PRELOAD(20);

    final int mValue;

    TTNetDnsSource(int i) {
        this.mValue = i;
    }

    public static TTNetDnsSource valueOf(String str) {
        return (TTNetDnsSource) ZeusTransformUtils.preCheckCast(Enum.valueOf(TTNetDnsSource.class, str), TTNetDnsSource.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
