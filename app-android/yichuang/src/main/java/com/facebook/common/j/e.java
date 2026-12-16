package com.facebook.common.j;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TriState.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum e {
    YES,
    NO,
    UNSET;

    public static e valueOf(String str) {
        return (e) ZeusTransformUtils.preCheckCast(Enum.valueOf(e.class, str), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static e a(boolean z) {
        return z ? YES : NO;
    }
}
