package com.bytedance.android.monitor.webview.c.b;

import com.bytedance.android.monitor.util.e;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: FalconXReportData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends com.bytedance.android.monitor.webview.c.a.c {
    private C0025a a;

    public a(b bVar) {
        super(bVar, "falconPerf", bVar.c);
        this.a = new C0025a("falconPerf");
    }

    @Override // com.bytedance.android.monitor.webview.c.a.c, com.bytedance.android.monitor.b.g
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public com.bytedance.android.monitor.webview.c.a.a getC() {
        return this.a;
    }

    @Override // com.bytedance.android.monitor.webview.c.a.c, com.bytedance.android.monitor.webview.c.a.b
    public boolean N_() {
        return this.a.c();
    }

    @Override // com.bytedance.android.monitor.webview.c.a.c, com.bytedance.android.monitor.webview.c.a.b
    public void O_() {
        this.a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FalconXReportData.java */
    /* renamed from: com.bytedance.android.monitor.webview.c.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class C0025a extends com.bytedance.android.monitor.webview.c.a.a {
        private JSONArray c;

        public C0025a(String str) {
            super(str);
            this.c = new JSONArray();
        }

        @Override // com.bytedance.android.monitor.webview.c.a.a
        public void b() {
            e();
        }

        @Override // com.bytedance.android.monitor.b.a
        public void a(JSONObject jSONObject) {
            e.a(jSONObject, "resource_list", this.c);
        }
    }
}
