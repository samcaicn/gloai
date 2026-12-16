package com.bytedance.android.monitorV2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CustomMonitor.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private com.bytedance.android.monitorV2.webview.b a = new com.bytedance.android.monitorV2.webview.a();

    @Deprecated
    public void a(com.bytedance.android.monitorV2.webview.b bVar) {
        com.bytedance.android.monitorV2.webview.b bVar2 = (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = bVar2;
        com.bytedance.android.monitorV2.l.b.c("CustomMonitor", "Deprecated method: use new Monitor: " + bVar2);
    }

    @Deprecated
    public com.bytedance.android.monitorV2.webview.b a() {
        return this.a;
    }
}
