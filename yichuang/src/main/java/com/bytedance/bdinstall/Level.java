package com.bytedance.bdinstall;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum Level {
    L0(0),
    L1(1);

    private final int mLevel;

    public static Level valueOf(String str) {
        return (Level) ZeusTransformUtils.preCheckCast(Enum.valueOf(Level.class, str), Level.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    Level(int i) {
        this.mLevel = i;
    }

    public int value() {
        return this.mLevel;
    }
}
