package com.bytedance.bdinstall.l;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.l.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EventUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private static volatile e a;
    private final Map<String, Map<String, com.bytedance.bdinstall.b.a.c>> b = new ConcurrentHashMap();

    public static void a(ai aiVar, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        boolean z = (jSONObject2 == null || TextUtils.isEmpty(jSONObject2.optString("device_id_str"))) ? false : true;
        JSONObject optJSONObject = jSONObject.optJSONObject("oaid");
        String str = null;
        com.bytedance.bdinstall.h.m a2 = optJSONObject != null ? com.bytedance.bdinstall.h.m.a(optJSONObject.toString()) : null;
        boolean isEmpty = TextUtils.isEmpty(jSONObject.optString(Api.KEY_INSTALL_ID));
        boolean isEmpty2 = TextUtils.isEmpty(jSONObject.optString(Api.KEY_DEVICE_ID));
        try {
            jSONObject3.put("reqeust_did_success", z);
            jSONObject3.put("empty_iid", isEmpty);
            jSONObject3.put("empty_did", isEmpty2);
            if (a2 != null) {
                str = a2.a;
            }
            jSONObject3.put("dr_oaid", str);
            jSONObject3.put("oaid_thread_switch_ts", com.bytedance.bdinstall.h.n.i() - com.bytedance.bdinstall.h.n.h());
            jSONObject3.put("oaid_file_load_ts", com.bytedance.bdinstall.h.n.j() - com.bytedance.bdinstall.h.n.i());
            jSONObject3.put("oaid_sys_call_ts", com.bytedance.bdinstall.h.n.k() - com.bytedance.bdinstall.h.n.j());
            jSONObject3.put("oaid_save_ts", com.bytedance.bdinstall.h.n.l() - com.bytedance.bdinstall.h.n.k());
            jSONObject3.put("dr_wait_oaid_realtime", com.bytedance.bdinstall.h.n.n() - com.bytedance.bdinstall.h.n.m());
            jSONObject3.put("dr_wait_oaid_estimate_time", com.bytedance.bdinstall.h.n.n() - com.bytedance.bdinstall.h.n.m());
            jSONObject3.put("support_oaid", jSONObject.optBoolean("oaid_may_support"));
            jSONObject3.put("oaid_impl", com.bytedance.bdinstall.h.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (aiVar != null && aiVar.E() != null) {
            aiVar.E().onEvent("did_fetch_result", jSONObject3);
        }
        com.bytedance.bdinstall.q.a("did_fetch_result, " + jSONObject3);
    }

    private e() {
    }

    public static e a() {
        if (a == null) {
            synchronized (e.class) {
                if (a == null) {
                    a = new e();
                }
            }
        }
        return a;
    }

    public void a(int i) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put(j.a.a, new com.bytedance.bdinstall.c.c());
        concurrentHashMap.put(j.a.b, new com.bytedance.bdinstall.c.a());
        concurrentHashMap.put(j.a.c, new com.bytedance.bdinstall.c.b());
        this.b.put(String.valueOf(i), concurrentHashMap);
    }

    public com.bytedance.bdinstall.c.b b(int i) {
        Map<String, com.bytedance.bdinstall.b.a.c> map = (Map) ZeusTransformUtils.preCheckCast(this.b.get(String.valueOf(i)), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            map = new ConcurrentHashMap<>();
        }
        if (map.get(j.a.c) == null) {
            map.put(j.a.c, new com.bytedance.bdinstall.c.b());
            this.b.put(String.valueOf(i), map);
        }
        return (com.bytedance.bdinstall.c.b) ZeusTransformUtils.preCheckCast(map.get(j.a.c), com.bytedance.bdinstall.c.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.bytedance.bdinstall.c.c c(int i) {
        Map<String, com.bytedance.bdinstall.b.a.c> map = (Map) ZeusTransformUtils.preCheckCast(this.b.get(String.valueOf(i)), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            map = new ConcurrentHashMap<>();
        }
        if (map.get(j.a.a) == null) {
            map.put(j.a.a, new com.bytedance.bdinstall.c.c());
            this.b.put(String.valueOf(i), map);
        }
        return (com.bytedance.bdinstall.c.c) ZeusTransformUtils.preCheckCast(map.get(j.a.a), com.bytedance.bdinstall.c.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.bytedance.bdinstall.c.a d(int i) {
        Map<String, com.bytedance.bdinstall.b.a.c> map = (Map) ZeusTransformUtils.preCheckCast(this.b.get(String.valueOf(i)), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            map = new ConcurrentHashMap<>();
        }
        if (map.get(j.a.b) == null) {
            map.put(j.a.b, new com.bytedance.bdinstall.c.a());
            this.b.put(String.valueOf(i), map);
        }
        return (com.bytedance.bdinstall.c.a) ZeusTransformUtils.preCheckCast(map.get(j.a.b), com.bytedance.bdinstall.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void a(ai aiVar) {
        a().b(aiVar.a()).a(aiVar, j.a.f);
    }

    public static void b(ai aiVar) {
        a().c(aiVar.a()).a(aiVar, j.a.d);
    }

    public static void c(ai aiVar) {
        a().d(aiVar.a()).a(aiVar, j.a.e);
    }
}
