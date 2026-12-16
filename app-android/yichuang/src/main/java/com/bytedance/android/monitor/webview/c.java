package com.bytedance.android.monitor.webview;

import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ITTLiveWebViewMonitorHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface c extends com.bytedance.android.monitor.webview.b.a, com.bytedance.android.monitor.webview.b.c, com.bytedance.android.monitor.webview.b.d, com.bytedance.android.monitor.webview.b.e, com.bytedance.android.monitor.webview.b.g, com.bytedance.android.monitor.webview.b.h, com.bytedance.android.monitor.webview.b.i {
    void a(WebView webView);

    void b(WebView webView);

    /* compiled from: ITTLiveWebViewMonitorHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        String a;
        d b;
        b c;
        com.bytedance.android.monitor.webview.b.f d;
        String[] e;
        String[] f;
        String g;
        com.bytedance.android.monitor.b.e h;
        com.bytedance.android.monitor.webview.a i;
        com.bytedance.android.monitor.webview.b.e x;
        String j = "";
        boolean k = false;
        boolean l = true;
        boolean m = true;
        boolean n = true;
        boolean o = true;
        boolean p = true;
        boolean q = false;
        boolean r = false;
        boolean s = false;
        String t = "loc_after_detach";
        boolean u = true;
        String v = "";
        String w = "";
        int y = 100;
        String z = "";

        public a a(d dVar) {
            this.b = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public a a(com.bytedance.android.monitor.webview.a aVar) {
            com.bytedance.android.monitor.webview.a aVar2 = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.i = aVar2;
            this.h = new com.bytedance.android.monitor.b(aVar2);
            return this;
        }

        public a a(String str) {
            this.j = str;
            return this;
        }

        public a b(String str) {
            this.z = str;
            if (this.k) {
                this.z = "live";
            }
            return this;
        }

        public a a(boolean z) {
            this.k = z;
            if (z) {
                this.z = "live";
            }
            return this;
        }

        public a b(boolean z) {
            this.q = z;
            return this;
        }
    }
}
