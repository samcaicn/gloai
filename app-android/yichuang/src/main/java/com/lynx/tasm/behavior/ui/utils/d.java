package com.lynx.tasm.behavior.ui.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BorderWidth.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum d {
    THIN(1.0f),
    MEIDIUM(3.0f),
    THICK(5.0f);

    private final float d;

    public static d valueOf(String str) {
        return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    d(float f) {
        this.d = f;
    }

    public float a() {
        return this.d;
    }
}
