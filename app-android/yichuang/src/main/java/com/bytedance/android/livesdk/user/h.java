package com.bytedance.android.livesdk.user;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveInteractFunction.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum h {
    COMMENT(UGCMonitor.EVENT_COMMENT),
    AT("AT"),
    INTERACT("interact"),
    GIFT("gift"),
    TASK_GIFT("task_gift"),
    RECHARGE("recharge"),
    TURNTABLE("turntable"),
    LUCKYBOX("lucky_box"),
    GUARD("guard"),
    START_LIVE("start_live"),
    COMMENT_GUIDE("comment_guide"),
    RECHARGE_GUIDE("recharge_guide");

    String m;

    public static h valueOf(String str) {
        return (h) ZeusTransformUtils.preCheckCast(Enum.valueOf(h.class, str), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    h(String str) {
        this.m = str;
    }

    public String a() {
        return this.m;
    }
}
