package com.bytedance.android.monitorV2.webview.b.b;

import com.bytedance.android.monitorV2.util.f;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: FalconXReportData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends com.bytedance.android.monitorV2.webview.b.a.a {
    private C0028a a;

    public a(b bVar) {
        super(bVar, "falconPerf", bVar.c);
        this.a = new C0028a("falconPerf");
    }

    @Override // com.bytedance.android.monitorV2.webview.b.a.a
    public void b(JSONObject jSONObject) {
        this.a.b(jSONObject);
    }

    /* compiled from: FalconXReportData.java */
    /* renamed from: com.bytedance.android.monitorV2.webview.b.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class C0028a extends com.bytedance.android.monitorV2.a.b {
        private JSONArray c;

        public C0028a(String str) {
            super(str);
            this.c = new JSONArray();
        }

        @Override // com.bytedance.android.monitorV2.a.a
        public void a(JSONObject jSONObject) {
            f.a(jSONObject, "resource_list", this.c);
        }

        public void b(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.c.put(jSONObject);
        }
    }
}
