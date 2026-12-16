package com.bytedance.sdk.component.b.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TNCConfigHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private static final Object d = new Object();
    private Context a;
    private c b;
    private boolean c;
    private int e;

    public void a(JSONObject jSONObject) {
        if (!this.c) {
            com.bytedance.sdk.component.b.d.b.b("TNCConfigHandler", "handleConfigChanged: no mainProc");
            return;
        }
        g.a().a(this.e).e();
        try {
            boolean z = jSONObject.optInt("ttnet_url_dispatcher_enabled", 0) > 0;
            JSONArray optJSONArray = jSONObject.optJSONArray("ttnet_dispatch_actions");
            JSONObject jSONObject2 = null;
            if (g.a().a(this.e).c() && z && optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject jSONObject3 = ((JSONObject) ZeusTransformUtils.preCheckCast(optJSONArray.get(i), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getJSONObject("param");
                    if (jSONObject3.optString("service_name", "").equals("idc_selection")) {
                        arrayList.add(jSONObject3.getJSONObject("strategy_info"));
                    }
                }
                if (!arrayList.isEmpty()) {
                    jSONObject2 = new JSONObject();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObject4 = (JSONObject) ZeusTransformUtils.preCheckCast(it.next(), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Iterator<String> keys = jSONObject4.keys();
                        while (keys.hasNext()) {
                            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            jSONObject2.put(str, jSONObject4.getString(str));
                        }
                    }
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("tnc_config");
            if (optJSONObject == null && jSONObject2 == null) {
                com.bytedance.sdk.component.b.d.b.a("TNCConfigHandler", " tnc host_replace_map config is null");
            } else if (optJSONObject == null) {
                optJSONObject = new JSONObject();
                optJSONObject.put("host_replace_map", jSONObject2);
            } else if (jSONObject2 != null) {
                optJSONObject.put("host_replace_map", jSONObject2);
            }
            c b = b(optJSONObject);
            StringBuilder sb = new StringBuilder();
            sb.append("handleConfigChanged, newConfig: ");
            sb.append(b == null ? "null" : b.toString());
            com.bytedance.sdk.component.b.d.b.b("TNCConfigHandler", sb.toString());
            if (b == null) {
                synchronized (d) {
                    this.a.getSharedPreferences(g.a().a(this.e).a(), 0).edit().putString("tnc_config_str", "").apply();
                    com.bytedance.sdk.component.b.d.c.a(this.a, 1, "", this.e);
                }
            } else {
                this.b = b;
                String jSONObject5 = optJSONObject.toString();
                synchronized (d) {
                    this.a.getSharedPreferences(g.a().a(this.e).a(), 0).edit().putString("tnc_config_str", jSONObject5).apply();
                    com.bytedance.sdk.component.b.d.c.a(this.a, 1, jSONObject5, this.e);
                }
            }
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                this.b = new c();
                synchronized (d) {
                    this.a.getSharedPreferences(g.a().a(this.e).a(), 0).edit().putString("tnc_config_str", "").apply();
                    com.bytedance.sdk.component.b.d.c.a(this.a, 1, "", this.e);
                }
            } catch (Throwable th2) {
                synchronized (d) {
                    this.a.getSharedPreferences(g.a().a(this.e).a(), 0).edit().putString("tnc_config_str", "").apply();
                    com.bytedance.sdk.component.b.d.c.a(this.a, 1, "", this.e);
                    throw th2;
                }
            }
        }
    }

    public void a() {
        if (this.c) {
            String string = this.a.getSharedPreferences(g.a().a(this.e).a(), 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                com.bytedance.sdk.component.b.d.b.b("TNCConfigHandler", "loadLocalConfig: no existed");
                return;
            }
            try {
                c b = b(new JSONObject(string));
                if (b != null) {
                    this.b = b;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("loadLocalConfig: ");
                sb.append(b == null ? "null" : b.toString());
                com.bytedance.sdk.component.b.d.b.b("TNCConfigHandler", sb.toString());
            } catch (Throwable th) {
                th.printStackTrace();
                com.bytedance.sdk.component.b.d.b.b("TNCConfigHandler", "loadLocalConfig: except: " + th.getMessage());
            }
        }
    }

    public void b() {
        try {
            String a = com.bytedance.sdk.component.b.d.c.a(this.a, 1, this.e);
            if (TextUtils.isEmpty(a)) {
                com.bytedance.sdk.component.b.d.b.b("TNCConfigHandler", "loadLocalConfigForOtherProcess, data empty");
                return;
            }
            c b = b(new JSONObject(a));
            StringBuilder sb = new StringBuilder();
            sb.append("loadLocalConfigForOtherProcess, config: ");
            sb.append(b == null ? "null" : b.toString());
            com.bytedance.sdk.component.b.d.b.b("TNCConfigHandler", sb.toString());
            if (b != null) {
                this.b = b;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.b.d.b.b("TNCConfigHandler", "loadLocalConfigForOtherProcess, except: " + th.getMessage());
        }
    }

    public c c() {
        return this.b;
    }

    private c b(JSONObject jSONObject) {
        try {
            c cVar = new c();
            if (jSONObject.has("local_enable")) {
                cVar.a = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                cVar.b = jSONObject.getInt("probe_enable") != 0;
            }
            if (jSONObject.has("local_host_filter")) {
                JSONArray jSONArray = jSONObject.getJSONArray("local_host_filter");
                HashMap hashMap = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put(string, 0);
                        }
                    }
                }
                cVar.c = hashMap;
            } else {
                cVar.c = null;
            }
            if (jSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("host_replace_map");
                HashMap hashMap2 = new HashMap();
                if (jSONObject2.length() > 0) {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String string2 = jSONObject2.getString(str);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(string2)) {
                            hashMap2.put(str, string2);
                        }
                    }
                }
                cVar.d = hashMap2;
            } else {
                cVar.d = null;
            }
            cVar.e = jSONObject.optInt("req_to_cnt", cVar.e);
            cVar.f = jSONObject.optInt("req_to_api_cnt", cVar.f);
            cVar.g = jSONObject.optInt("req_to_ip_cnt", cVar.g);
            cVar.h = jSONObject.optInt("req_err_cnt", cVar.h);
            cVar.i = jSONObject.optInt("req_err_api_cnt", cVar.i);
            cVar.j = jSONObject.optInt("req_err_ip_cnt", cVar.j);
            cVar.k = jSONObject.optInt("update_interval", cVar.k);
            cVar.l = jSONObject.optInt("update_random_range", cVar.l);
            cVar.m = jSONObject.optString("http_code_black", cVar.m);
            return cVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
