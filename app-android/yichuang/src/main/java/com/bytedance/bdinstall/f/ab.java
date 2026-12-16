package com.bytedance.bdinstall.f;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.BDInstall;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.au;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SstLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ab extends d {
    private final Context e;
    private final ai f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(Context context, ai aiVar) {
        super(true, false);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = aiVar;
    }

    @Override // com.bytedance.bdinstall.f.d
    public boolean a(JSONObject jSONObject) throws JSONException {
        String g;
        JSONArray d;
        String a;
        JSONArray i;
        if (!this.f.M()) {
            com.bytedance.bdinstall.j.a aVar = (com.bytedance.bdinstall.j.a) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.a.class, String.valueOf(this.f.a())), com.bytedance.bdinstall.j.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String[] strArr = null;
            if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.bdinstall.k.c.class)) {
                g = ((com.bytedance.bdinstall.k.c) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.bdinstall.k.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
                d = ((com.bytedance.bdinstall.k.c) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.bdinstall.k.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g();
                a = ((com.bytedance.bdinstall.k.c) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.bdinstall.k.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f();
                if (this.f.z()) {
                    strArr = ((com.bytedance.bdinstall.k.c) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.bdinstall.k.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
                }
            } else {
                g = com.bytedance.bdinstall.l.q.g(this.e, this.f);
                d = com.bytedance.bdinstall.l.q.d(this.e, this.f);
                a = com.bytedance.bdinstall.l.q.a(this.e, this.f);
                if (this.f.z()) {
                    strArr = com.bytedance.bdinstall.l.q.c(this.e, this.f);
                }
            }
            au.a(jSONObject, "build_serial", g);
            au.a(jSONObject, "aliyun_uuid", a.a().b());
            if (a(d)) {
                jSONObject.put("udid_list", d);
            }
            String h = com.bytedance.bdinstall.l.q.h(this.e, this.f);
            if (!TextUtils.isEmpty(h)) {
                jSONObject.put("mc", h);
            }
            if (this.f.W() && (i = com.bytedance.bdinstall.l.q.i(this.e, this.f)) != null && i.length() != 0) {
                jSONObject.put("ipv6_list", i);
            }
            au.a(jSONObject, "udid", a);
            au.a(jSONObject, "serial_number", g);
            if (this.f.z() && strArr != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : strArr) {
                    jSONArray.put(new JSONObject().put("sim_serial_number", str));
                }
                jSONObject.put("sim_serial_number", jSONArray);
            }
            if (this.f.ac()) {
                au.a(jSONObject, "miid", com.bytedance.bdinstall.l.q.e(this.f));
            }
        }
        com.bytedance.bdinstall.h.n.f();
        Map<String, String> a2 = com.bytedance.bdinstall.h.j.a(this.e).a(this.f.o() ? BDInstall.getAdIdConfig().a() : BDInstall.getInstance(String.valueOf(this.f.a())).q().a());
        com.bytedance.bdinstall.h.n.g();
        com.bytedance.bdinstall.q.a("getOaid: returned=" + a2);
        jSONObject.put("oaid_may_support", com.bytedance.bdinstall.h.j.a(this.e).d());
        if (a2 == null) {
            return true;
        }
        jSONObject.put("oaid", new JSONObject(a2));
        return true;
    }

    private static boolean a(JSONArray jSONArray) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) <= 0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null && !TextUtils.isEmpty(optJSONObject.optString("id"))) {
                return true;
            }
        }
        return false;
    }
}
