package com.lynx.tasm.behavior.ui.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BackgroundRepeat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum i {
    REPEAT,
    NO_REPEAT,
    REPEAT_X,
    REPEAT_Y,
    ROUND,
    SPACE;

    public static i valueOf(String str) {
        return (i) ZeusTransformUtils.preCheckCast(Enum.valueOf(i.class, str), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static i a(int i) {
        if (i == 0) {
            return REPEAT;
        }
        if (i == 1) {
            return NO_REPEAT;
        }
        if (i == 2) {
            return REPEAT_X;
        }
        if (i == 3) {
            return REPEAT_Y;
        }
        if (i == 4) {
            return ROUND;
        }
        if (i == 5) {
            return SPACE;
        }
        return REPEAT;
    }
}
