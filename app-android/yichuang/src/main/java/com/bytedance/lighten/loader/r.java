package com.bytedance.lighten.loader;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.optimize.statistics.FrescoTraceListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FrescoTraceListenerSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class r {
    private static FrescoTraceListener a;

    public static FrescoTraceListener a() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(FrescoTraceListener frescoTraceListener) {
        a = (FrescoTraceListener) ZeusTransformUtils.wrapperContextForParams(frescoTraceListener, FrescoTraceListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
