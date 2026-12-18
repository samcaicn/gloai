package com.ss.videoarch.strategy.a_.a;

import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.ss.videoarch.strategy.IFunctionCalledByStrategyEngine;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveIOEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private List<String> a;
    private IFunctionCalledByStrategyEngine b;
    private com.ss.videoarch.strategy.a c;

    /* renamed from: d, reason: collision with root package name */
    private Map<String, Integer> f1329d;

    /* renamed from: e, reason: collision with root package name */
    private Map<String, JSONObject> f1330e;

    /* renamed from: f, reason: collision with root package name */
    private Map<String, C0062a> f1331f;

    /* renamed from: g, reason: collision with root package name */
    private final String f1332g;
    private long h;
    private int i;

    public a(IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine) {
        IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine2 = (IFunctionCalledByStrategyEngine) ZeusTransformUtils.wrapperContextForParams(iFunctionCalledByStrategyEngine, IFunctionCalledByStrategyEngine.class, "com.byted.broadcast.lite");
        this.a = new ArrayList();
        this.b = null;
        this.f1329d = new ArrayMap();
        this.f1330e = new ArrayMap();
        this.f1332g = "quic";
        this.h = 300000L;
        this.i = 50;
        if (iFunctionCalledByStrategyEngine2 != null) {
            this.b = iFunctionCalledByStrategyEngine2;
        }
    }

    /* compiled from: LiveIOEngine.java */
    /* renamed from: com.ss.videoarch.strategy.a_.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class C0062a {
        private JSONObject b;
        private long c;

        C0062a(JSONObject jSONObject, long j) {
            this.b = null;
            this.c = 0L;
            this.b = jSONObject;
            this.c = j;
        }

        public JSONObject a() {
            return this.b;
        }

        public long b() {
            return this.c;
        }
    }

    public void a(IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine) {
        this.b = (IFunctionCalledByStrategyEngine) ZeusTransformUtils.wrapperContextForParams(iFunctionCalledByStrategyEngine, IFunctionCalledByStrategyEngine.class, "com.byted.broadcast.lite");
    }

    public void a(com.ss.videoarch.strategy.a aVar) {
        this.c = (com.ss.videoarch.strategy.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.videoarch.strategy.a_.class, "com.byted.broadcast.lite");
    }

    public void a(String str) {
        String optString;
        com.ss.videoarch.strategy.a aVar = this.c;
        if (aVar == null) {
            return;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(aVar.a("live_stream_strategy_preconnect_protocol", "{}"), String.class, "com.byted.broadcast.lite");
        this.a = (List) ZeusTransformUtils.preCheckCast(this.c.a("live_stream_strategy_preconnect_domains", new ArrayList()), List.class, "com.byted.broadcast.lite");
        String str3 = (String) ZeusTransformUtils.preCheckCast(this.c.a("live_stream_strategy_peconnect_params", "{}"), String.class, "com.byted.broadcast.lite");
        this.h = ((Long) ZeusTransformUtils.preCheckCast(this.c.a("live_stream_strategy_peconnect_result_ttl", 300000L), Long.class, "com.byted.broadcast.lite")).longValue();
        this.i = ((Integer) ZeusTransformUtils.preCheckCast(this.c.a("live_stream_strategy_peconnect_result_capacity", 50), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f1331f = new ArrayMap(this.i);
        Log.d("LiveIOEngine", "preconnect protocol info: " + str2 + ", domains: " + this.a + ", params: " + str3 + ", ttl: " + this.h + ", result capacity: " + this.i);
        if (str2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str4 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    this.f1329d.put(str4, Integer.valueOf(jSONObject.optInt(str4)));
                    if (str3 != null && (optString = new JSONObject(str3).optString(str4)) != null) {
                        JSONObject jSONObject2 = new JSONObject(optString);
                        if (str4.equals("quic") && !TextUtils.isEmpty(str)) {
                            jSONObject2.put("scfg_address", str);
                        }
                        this.f1330e.put(str4, jSONObject2);
                    }
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(String str, String str2) {
        JSONObject jSONObject;
        C0062a c0062a;
        if (this.a.isEmpty() || this.f1329d.isEmpty() || !this.a.contains(str)) {
            return;
        }
        Map<String, C0062a> map = this.f1331f;
        if (map != null && map.containsKey(str2) && (c0062a = (C0062a) ZeusTransformUtils.preCheckCast(this.f1331f.get(str2), C0062a.class, "com.byted.broadcast.lite")) != null) {
            long b = c0062a.b();
            if (b > 0 && System.currentTimeMillis() - b < this.h) {
                Log.d("LiveIOEngine", "preconn result is in ttl, no need to preconnect again");
                return;
            }
        }
        Iterator<String> it = this.f1329d.keySet().iterator();
        while (it.hasNext()) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            try {
                JSONObject jSONObject2 = new JSONObject();
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.f1329d.get(str3), Integer.class, "com.byted.broadcast.lite")).intValue();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("given_ips", str2);
                jSONObject3.put("host", str);
                jSONObject3.put("port", intValue);
                jSONObject3.put("suggest_protocol", str3);
                jSONObject2.put("url_info", jSONObject3.toString());
                if (this.f1330e.containsKey(str3) && (jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(this.f1330e.get(str3), JSONObject.class, "com.byted.broadcast.lite")) != null) {
                    jSONObject2.put("preconn_params", jSONObject.toString());
                }
                IFunctionCalledByStrategyEngine iFunctionCalledByStrategyEngine = this.b;
                if (iFunctionCalledByStrategyEngine != null) {
                    iFunctionCalledByStrategyEngine.callFunctionByKey(1, String.valueOf(jSONObject2.toString()));
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String str2 = "";
            if (jSONObject.has("ip")) {
                str2 = jSONObject.optString("ip");
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
            }
            Log.d("LiveIOEngine", "preconnect ip: " + str2 + ", preconnresult:  " + str);
            if (this.f1331f != null) {
                Log.d("LiveIOEngine", "preconnect result map size: " + this.f1331f.size());
                if (this.f1331f.size() >= this.i) {
                    a();
                }
                this.f1331f.put(str2, new C0062a(jSONObject, System.currentTimeMillis()));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void a() {
        Map<String, C0062a> map = this.f1331f;
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, C0062a>> it = this.f1331f.entrySet().iterator();
        while (it.hasNext()) {
            C0062a c0062a = (C0062a) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), C0062a.class, "com.byted.broadcast.lite");
            if (c0062a != null) {
                long b = c0062a.b();
                if (b > 0 && System.currentTimeMillis() - b > this.h) {
                    it.remove();
                }
            }
        }
    }

    public void b() {
        Map<String, C0062a> map = this.f1331f;
        if (map == null || map.isEmpty()) {
            return;
        }
        this.f1331f.clear();
    }

    public JSONObject c(String str) {
        C0062a c0062a;
        Map<String, C0062a> map = this.f1331f;
        if (map == null || map.isEmpty() || !this.f1331f.containsKey(str) || (c0062a = (C0062a) ZeusTransformUtils.preCheckCast(this.f1331f.get(str), C0062a.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return c0062a.a();
    }
}
