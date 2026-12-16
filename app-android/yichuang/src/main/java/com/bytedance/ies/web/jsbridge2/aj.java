package com.bytedance.ies.web.jsbridge2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SwitchConfigEnum.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum aj {
    XSS_CALLBACK_ID_SWITCH,
    PERMISSION_CONFIG_SYNC_PARSE_SWITCH,
    PERMISSION_CONFIG_DEFAULT_FETCHED;

    public static aj valueOf(String str) {
        return (aj) ZeusTransformUtils.preCheckCast(Enum.valueOf(aj.class, str), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
