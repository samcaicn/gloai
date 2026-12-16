package com.bytedance.lighten.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImagePiplinePriority.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum o {
    LOW,
    MEDIUM,
    HIGH;

    public static o valueOf(String str) {
        return (o) ZeusTransformUtils.preCheckCast(Enum.valueOf(o.class, str), o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
