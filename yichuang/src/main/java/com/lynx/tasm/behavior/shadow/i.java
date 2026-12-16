package com.lynx.tasm.behavior.shadow;

import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MeasureMode.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum i {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);

    private final int d;

    public static i valueOf(String str) {
        return (i) ZeusTransformUtils.preCheckCast(Enum.valueOf(i.class, str), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    i(int i) {
        this.d = i;
    }

    public int a() {
        return this.d;
    }

    public static i a(int i) {
        if (i == 0) {
            return UNDEFINED;
        }
        if (i == 1) {
            return EXACTLY;
        }
        if (i == 2) {
            return AT_MOST;
        }
        throw new IllegalArgumentException("Unknown measureMode");
    }

    public static int b(int i) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            return AT_MOST.a();
        }
        if (mode == 0) {
            return UNDEFINED.a();
        }
        if (mode == 1073741824) {
            return EXACTLY.a();
        }
        throw new IllegalArgumentException("Unknown measureSpec");
    }
}
