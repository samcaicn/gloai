package com.lynx.tasm;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ThreadStrategyForRendering.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum r {
    ALL_ON_UI(0),
    MOST_ON_TASM(1),
    PART_ON_LAYOUT(2),
    MULTI_THREADS(3);

    private int e;

    public static r valueOf(String str) {
        return (r) ZeusTransformUtils.preCheckCast(Enum.valueOf(r.class, str), r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    r(int i) {
        this.e = i;
    }

    public int a() {
        return this.e;
    }
}
