package com.lynx.tasm.base;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LogSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum e {
    JS,
    Native,
    JS_EXT,
    JAVA;

    public static e valueOf(String str) {
        return (e) ZeusTransformUtils.preCheckCast(Enum.valueOf(e.class, str), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
