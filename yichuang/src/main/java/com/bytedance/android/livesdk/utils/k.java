package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ChannelUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k {
    public static boolean a() {
        return ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isLocalTest();
    }
}
