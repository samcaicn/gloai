package com.bytedance.android.monitor.webview.c.a;

import android.webkit.WebView;
import com.bytedance.android.monitor.util.e;
import com.bytedance.android.monitor.webview.i;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: WebBaseReportData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class c extends com.bytedance.android.monitor.b.c implements b {
    private String a;
    private String b;
    private String c;
    protected com.bytedance.android.monitor.webview.c.b.b d;
    private JSONObject e;
    private JSONObject f;

    @Override // com.bytedance.android.monitor.b.g
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public abstract a e();

    public c(com.bytedance.android.monitor.webview.c.b.b bVar, String str, String str2) {
        this.d = bVar;
        this.a = i.c().e((WebView) ZeusTransformUtils.preCheckCast(bVar.b().get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b = str;
        this.c = str2;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.e = new JSONObject();
            this.f = new JSONObject();
            e.a(this.e, jSONObject.optJSONObject("jsBase"));
            e.a(this.f, jSONObject.optJSONObject("jsInfo"));
        }
    }

    @Override // com.bytedance.android.monitor.b.g
    public JSONObject c() {
        return this.f;
    }

    @Override // com.bytedance.android.monitor.b.g
    public JSONObject d() {
        return this.e;
    }

    @Override // com.bytedance.android.monitor.b.c, com.bytedance.android.monitor.b.g
    /* renamed from: a */
    public com.bytedance.android.monitor.entity.e b() {
        return this.d;
    }

    @Override // com.bytedance.android.monitor.b.g
    public String h() {
        return this.b;
    }

    @Override // com.bytedance.android.monitor.b.g
    public String i() {
        return this.c;
    }

    @Override // com.bytedance.android.monitor.b.g
    public String j() {
        return this.a;
    }

    @Override // com.bytedance.android.monitor.webview.c.a.b
    public boolean N_() {
        if (e() != null) {
            return e().c();
        }
        return true;
    }

    @Override // com.bytedance.android.monitor.webview.c.a.b
    public void O_() {
        if (e() != null) {
            e().b();
        }
    }
}
