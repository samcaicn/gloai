package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
enum ConnectionInfo {
    CONNECTION_INFO_UNKNOWN(0),
    CONNECTION_INFO_HTTP1_1(1),
    CONNECTION_INFO_DEPRECATED_SPDY3(3),
    CONNECTION_INFO_HTTP2(4),
    CONNECTION_INFO_QUIC_UNKNOWN_VERSION(5),
    CONNECTION_INFO_HTTP1_0(9);

    final int mValue;

    ConnectionInfo(int i) {
        this.mValue = i;
    }

    public static ConnectionInfo valueOf(String str) {
        return (ConnectionInfo) ZeusTransformUtils.preCheckCast(Enum.valueOf(ConnectionInfo.class, str), ConnectionInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
