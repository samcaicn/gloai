package com.bytedance.bdinstall.l_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DeviceCategory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum c {
    PHONE("phone"),
    PAD("pad"),
    TV("tv"),
    CAR("car"),
    VR("vr"),
    AR("ar"),
    WATCH("watch");

    private String h;

    public static c valueOf(String str) {
        return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    c(String str) {
        this.h = str;
    }

    public String a() {
        return this.h;
    }
}
