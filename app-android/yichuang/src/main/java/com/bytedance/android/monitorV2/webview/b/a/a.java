package com.bytedance.android.monitorV2.webview.b.a;

import com.bytedance.android.monitorV2.a.c;
import com.bytedance.android.monitorV2.entity.ContainerCommon;
import com.bytedance.android.monitorV2.util.f;
import com.bytedance.android.monitorV2.webview.b.b.b;
import org.json.JSONObject;

/* compiled from: WebBaseReportData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a extends c {
    private String a;
    private String b;
    private JSONObject c;
    protected b d;
    protected ContainerCommon e;
    private JSONObject f;

    public void b(JSONObject jSONObject) {
    }

    public a(b bVar, String str, String str2) {
        this.d = bVar;
        this.a = str;
        this.b = str2;
    }

    public a() {
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.c = new JSONObject();
            this.f = new JSONObject();
            f.a(this.c, jSONObject.optJSONObject("jsBase"));
            f.a(this.f, jSONObject.optJSONObject("jsInfo"));
        }
    }

    public void a(ContainerCommon containerCommon) {
        this.e = containerCommon;
    }
}
