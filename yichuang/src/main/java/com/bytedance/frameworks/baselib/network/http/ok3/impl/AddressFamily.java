package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
enum AddressFamily {
    ADDRESS_FAMILY_UNSPECIFIED,
    ADDRESS_FAMILY_IPV4,
    ADDRESS_FAMILY_IPV6;

    public static AddressFamily valueOf(String str) {
        return (AddressFamily) ZeusTransformUtils.preCheckCast(Enum.valueOf(AddressFamily.class, str), AddressFamily.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
