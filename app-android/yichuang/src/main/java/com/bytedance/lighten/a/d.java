package com.bytedance.lighten.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CacheChoice.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum d {
    SMALL,
    DEFAULT;

    public static d valueOf(String str) {
        return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
