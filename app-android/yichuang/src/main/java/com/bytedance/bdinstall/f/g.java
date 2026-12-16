package com.bytedance.bdinstall.f;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.util.EncryptUtils;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.au;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ConfigLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g extends d {
    private final Context e;
    private final ai f;
    private final com.bytedance.bdinstall.r g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, ai aiVar, com.bytedance.bdinstall.r rVar) {
        super(false, true);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = aiVar;
        this.g = rVar;
    }

    @Override // com.bytedance.bdinstall.f.d
    public boolean a(JSONObject jSONObject) throws JSONException {
        jSONObject.put(Api.KEY_CHANNEL, this.f.k());
        jSONObject.put("not_request_sender", 1);
        jSONObject.put(Api.KEY_AID, this.f.a());
        String m = this.f.m();
        if (m == null) {
            m = "";
        }
        jSONObject.put("release_build", m);
        au.a(jSONObject, "user_agent", this.f.p());
        au.a(jSONObject, EncryptUtils.KEY_AB_VERSION, this.f.u());
        String q = this.f.q();
        if (TextUtils.isEmpty(q)) {
            q = this.f.w();
        }
        au.a(jSONObject, "app_language", q);
        String r = this.f.r();
        if (TextUtils.isEmpty(r)) {
            r = this.f.x();
        }
        au.a(jSONObject, "app_region", r);
        JSONObject s = this.f.s();
        if (s != null) {
            try {
                jSONObject.put("app_track", s);
            } catch (Throwable th) {
                com.bytedance.bdinstall.q.a(th);
            }
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("custom");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        if (!TextUtils.isEmpty(this.f.d())) {
            optJSONObject.put("real_package_name", ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageName());
        }
        try {
            Map<String, Object> A = this.f.A();
            if (A != null && A.size() > 0) {
                Iterator<String> it = A.keySet().iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    optJSONObject.put(str, A.get(str));
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        jSONObject.put("custom", optJSONObject);
        return true;
    }

    @Override // com.bytedance.bdinstall.f.d
    public void b(JSONObject jSONObject) {
        super.b(jSONObject);
        jSONObject.remove(Api.KEY_CHANNEL);
        jSONObject.remove("not_request_sender");
        jSONObject.remove(Api.KEY_AID);
        jSONObject.remove("release_build");
        jSONObject.remove("user_agent");
        jSONObject.remove(EncryptUtils.KEY_AB_VERSION);
        jSONObject.remove("app_language");
        jSONObject.remove("app_region");
        jSONObject.remove("app_track");
        jSONObject.remove("custom");
    }
}
