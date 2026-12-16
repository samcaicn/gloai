package com.bytedance.android.monitorV2.webview.b.b;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.f;
import com.bytedance.android.monitorV2.webview.m;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: WebNativeCommon.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends f {
    private String k;
    private long l;
    public String j = HotsoonAd.AdType.TYPE_WEB;
    private JSONObject m = new JSONObject();
    private JSONObject n = new JSONObject();

    public void c(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.android.monitorV2.util.f.a(this.m, str, com.bytedance.android.monitorV2.util.f.e(jSONObject, str));
        }
    }

    public void b(String str, Object obj) {
        com.bytedance.android.monitorV2.util.f.a(this.n, str, obj);
    }

    public void a(Context context) {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.monitorV2.util.a.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity != null) {
            HybridMultiMonitor.getInstance().wrapTouchTraceCallback(activity);
            this.k = activity.getClass().getName();
        }
    }

    public void a(String str) {
        this.c = str;
    }

    public void b(String str) {
        this.j = str;
    }

    public void c(String str) {
        this.a = str;
    }

    public long b() {
        return this.d;
    }

    public void a(long j) {
        this.d = j;
    }

    public long c() {
        return this.l;
    }

    public void b(long j) {
        this.l = j;
    }

    public void d(String str) {
        this.b = str;
    }

    @Override // com.bytedance.android.monitorV2.entity.f, com.bytedance.android.monitorV2.a.a
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "js_dependency_version", "2.2.1");
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "native_page", this.k);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "webview_type", this.j);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, this.m);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, this.n);
        d(jSONObject);
    }

    public void d(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("debug_context");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "debug_context", optJSONObject);
        }
        com.bytedance.android.monitorV2.util.f.a(optJSONObject, "is_ttweb_enable", String.valueOf(((m) ZeusTransformUtils.preCheckCast(m.a(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()));
    }
}
