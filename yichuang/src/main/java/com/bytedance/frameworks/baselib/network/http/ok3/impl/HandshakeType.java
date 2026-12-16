package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
enum HandshakeType {
    HANDSHAKE_UNKNOWN,
    HANDSHAKE_RESUME,
    HANDSHAKE_FULL;

    public static HandshakeType valueOf(String str) {
        return (HandshakeType) ZeusTransformUtils.preCheckCast(Enum.valueOf(HandshakeType.class, str), HandshakeType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
