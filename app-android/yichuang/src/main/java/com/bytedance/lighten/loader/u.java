package com.bytedance.lighten.loader;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.optimize.statistics.BaseImageTraceListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImageTraceListenerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class u extends BaseImageTraceListener {
    private com.bytedance.lighten.a.c.m a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(com.bytedance.lighten.a.c.m mVar) {
        this.a = (com.bytedance.lighten.a.c.m) ZeusTransformUtils.wrapperContextForParams(mVar, com.bytedance.lighten.a.c.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
