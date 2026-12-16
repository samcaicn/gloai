package com.bytedance.android.monitor.entity;

import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: CustomInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private String a;
    private String b;
    private String c;
    private JSONObject d;
    private JSONObject e;
    private JSONObject f;
    private JSONObject g;
    private JSONObject h;
    private String i;
    private boolean j;
    private com.bytedance.android.monitor.webview.a k;

    static /* synthetic */ com.bytedance.android.monitor.webview.a a(c cVar, com.bytedance.android.monitor.webview.a aVar) {
        com.bytedance.android.monitor.webview.a aVar2 = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        cVar.k = aVar2;
        return aVar2;
    }

    private c() {
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public JSONObject d() {
        return this.d;
    }

    public JSONObject e() {
        return this.e;
    }

    public JSONObject f() {
        return this.f;
    }

    public JSONObject g() {
        return this.g;
    }

    public JSONObject h() {
        return this.h;
    }

    public String i() {
        return this.i;
    }

    public boolean j() {
        return this.j;
    }

    public com.bytedance.android.monitor.webview.a k() {
        return this.k;
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.i = str;
    }

    public void a(com.bytedance.android.monitor.webview.a aVar) {
        this.k = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: CustomInfo.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private String a;
        private String b;
        private String c;
        private JSONObject d;
        private JSONObject e;
        private JSONObject f;
        private JSONObject g;
        private JSONObject h;
        private String i;
        private boolean j;
        private com.bytedance.android.monitor.webview.a k;

        public a(String str) {
            this.c = str;
        }

        public a a(String str) {
            this.a = str;
            return this;
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a a(JSONObject jSONObject) {
            this.d = jSONObject;
            return this;
        }

        public a b(JSONObject jSONObject) {
            this.e = jSONObject;
            return this;
        }

        public a c(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        public a d(JSONObject jSONObject) {
            this.g = jSONObject;
            return this;
        }

        public a e(JSONObject jSONObject) {
            this.h = jSONObject;
            return this;
        }

        public a a(boolean z) {
            this.j = z;
            return this;
        }

        public a a(com.bytedance.android.monitor.webview.a aVar) {
            this.k = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public c a() {
            c cVar = new c();
            cVar.c = this.c;
            cVar.a = this.a;
            cVar.b = this.b;
            cVar.d = this.d;
            cVar.e = this.e;
            JSONObject jSONObject = this.f;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            cVar.f = jSONObject;
            cVar.g = this.g;
            JSONObject jSONObject2 = this.h;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            cVar.h = jSONObject2;
            cVar.j = this.j;
            cVar.i = this.i;
            com.bytedance.android.monitor.webview.a aVar = this.k;
            if (aVar == null) {
                aVar = HybridMonitor.getInstance().getCustomReportMonitor();
            }
            c.a(cVar, aVar);
            return cVar;
        }
    }
}
