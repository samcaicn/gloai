package com.bytedance.android.monitorV2.entity;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.webview.b;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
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
    private JSONObject i;
    private String j;
    private JSONObject k;
    private JSONObject l;
    private JSONObject m;
    private Map<String, Object> n;
    private String o;
    private int p;

    @Deprecated
    private b q;

    static /* synthetic */ b a(c cVar, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        cVar.q = bVar2;
        return bVar2;
    }

    private c() {
        this.n = new HashMap();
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
        return this.h;
    }

    public JSONObject h() {
        return this.i;
    }

    public String i() {
        return this.o;
    }

    public int j() {
        return this.p;
    }

    public JSONObject k() {
        return this.k;
    }

    public JSONObject l() {
        return this.l;
    }

    public JSONObject m() {
        return this.m;
    }

    @Deprecated
    public b n() {
        return this.q;
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public void a(JSONObject jSONObject) {
        this.k = jSONObject;
    }

    public void b(JSONObject jSONObject) {
        this.l = jSONObject;
    }

    public void c(JSONObject jSONObject) {
        this.m = jSONObject;
    }

    public String toString() {
        return "CustomInfo{url='" + this.a + "', bid='" + this.b + "', eventName='" + this.c + "', vid='" + this.o + "', canSample=" + this.p + ", monitorId=" + this.j + '}';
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
        private JSONObject i;
        private String j;
        private JSONObject k;
        private JSONObject l;
        private JSONObject m;
        private String n;
        private int o;
        private b p;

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

        public a f(JSONObject jSONObject) {
            this.i = jSONObject;
            return this;
        }

        public a a(int i) {
            if (i < 0 || i > 8) {
                i = 8;
            }
            this.o = i;
            return this;
        }

        public c a() {
            c cVar = new c();
            cVar.c = this.c;
            String str = this.a;
            if (str == null) {
                str = "";
            }
            cVar.a = str;
            String str2 = this.b;
            cVar.b = str2 != null ? str2 : "";
            JSONObject jSONObject = this.d;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            cVar.d = jSONObject;
            JSONObject jSONObject2 = this.e;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            cVar.e = jSONObject2;
            JSONObject jSONObject3 = this.f;
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            cVar.f = jSONObject3;
            JSONObject jSONObject4 = this.g;
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
            }
            cVar.g = jSONObject4;
            cVar.p = this.o;
            JSONObject jSONObject5 = this.h;
            if (jSONObject5 == null) {
                jSONObject5 = new JSONObject();
            }
            this.h = jSONObject5;
            cVar.h = jSONObject5;
            JSONObject jSONObject6 = this.i;
            if (jSONObject6 == null) {
                jSONObject6 = new JSONObject();
            }
            cVar.i = jSONObject6;
            cVar.o = this.n;
            cVar.j = this.j;
            b bVar = this.p;
            if (bVar == null) {
                bVar = HybridMultiMonitor.getInstance().getCustomReportMonitor();
            }
            c.a(cVar, bVar);
            JSONObject jSONObject7 = this.l;
            if (jSONObject7 == null) {
                jSONObject7 = new JSONObject();
            }
            cVar.l = jSONObject7;
            JSONObject jSONObject8 = this.k;
            if (jSONObject8 == null) {
                jSONObject8 = new JSONObject();
            }
            cVar.k = jSONObject8;
            JSONObject jSONObject9 = this.m;
            if (jSONObject9 == null) {
                jSONObject9 = new JSONObject();
            }
            cVar.m = jSONObject9;
            return cVar;
        }
    }
}
