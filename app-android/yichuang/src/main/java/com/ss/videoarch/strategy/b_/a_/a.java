package com.ss.videoarch.strategy.b_.a_;

import android.util.Log;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LSSettings.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    public JSONObject a;
    public int b;
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public int f1333d;

    /* renamed from: e, reason: collision with root package name */
    public int f1334e;

    /* renamed from: f, reason: collision with root package name */
    public int f1335f;

    /* renamed from: g, reason: collision with root package name */
    public String f1336g;
    public int h;
    public boolean i;
    public JSONArray j;
    public String k;
    public int m;
    public int n;
    public long o;
    private JSONObject p;
    private JSONObject q;
    public String l = null;
    private Map<String, Integer> r = new HashMap();

    public a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        this.p = null;
        this.a = null;
        this.b = -1;
        this.c = -1;
        this.f1333d = 300;
        this.f1334e = 0;
        this.f1335f = 0;
        this.f1336g = "";
        this.h = AVMDLDataLoader.KeyIsLiveSetLoaderType;
        this.i = false;
        this.j = null;
        this.k = null;
        this.q = null;
        this.m = -1;
        this.n = -1;
        this.o = 5000L;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("ResponseMetadata") && (optJSONObject = jSONObject.optJSONObject("ResponseMetadata")) != null && optJSONObject.has("RequestId")) {
                this.k = optJSONObject.optString("RequestId");
            }
            if (jSONObject.has("Result")) {
                this.p = jSONObject.optJSONObject("Result");
            }
            JSONObject jSONObject2 = this.p;
            if (jSONObject2 != null) {
                if (jSONObject2.has("DomainInfos")) {
                    this.j = this.p.optJSONArray("DomainInfos");
                }
                if (this.p.has("NodeInfos")) {
                    this.q = this.p.optJSONObject("NodeInfos");
                }
                if (this.p.has("DnsTTL")) {
                    this.f1333d = this.p.optInt("DnsTTL");
                }
                if (this.p.has("EnableSelectNode")) {
                    this.i = this.p.optBoolean("EnableSelectNode");
                }
                if (this.p.has("Settings")) {
                    JSONObject jSONObject3 = this.p.getJSONObject("Settings");
                    this.a = jSONObject3;
                    if (jSONObject3.has("BatchSettingsParams")) {
                        String optString = jSONObject3.getJSONObject("BatchSettingsParams").getJSONObject("live_stream_strategy_engine").optString("2");
                        if (optString != null && optString.startsWith("\ufeff")) {
                            optString = optString.substring(1);
                        }
                        JSONObject jSONObject4 = new JSONObject(optString);
                        if (jSONObject4.has("DnsTTL")) {
                            this.f1333d = jSONObject4.optInt("DnsTTL");
                        }
                        if (jSONObject4.has("NeedIPV6")) {
                            this.b = jSONObject4.optInt("NeedIPV6");
                        }
                        if (jSONObject4.has("HttpDnsEnable")) {
                            this.c = jSONObject4.optInt("HttpDnsEnable");
                        }
                        if (jSONObject4.has("EnableIpv6Probe")) {
                            this.f1335f = jSONObject4.optInt("EnableIpv6Probe");
                        }
                        if (jSONObject4.has("EnableUDPProbe")) {
                            this.f1334e = jSONObject4.optInt("EnableUDPProbe");
                        }
                        if (jSONObject4.has("UDPProbeHost")) {
                            this.f1336g = jSONObject4.optString("UDPProbeHost");
                        }
                        if (jSONObject4.has("UDPProbePort")) {
                            this.h = jSONObject4.optInt("UDPProbePort");
                        }
                        if (jSONObject4.has("EnableOpenPreconnect")) {
                            this.m = jSONObject4.optInt("EnableOpenPreconnect");
                        }
                        if (jSONObject4.has("EnableSimulateLocalDNSFail")) {
                            this.n = jSONObject4.optInt("EnableSimulateLocalDNSFail");
                        }
                        if (jSONObject4.has("SimulateLocalDNSTimeout")) {
                            this.o = jSONObject4.optLong("SimulateLocalDNSTimeout");
                        }
                    }
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public Set<String> a() {
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = this.j;
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < this.j.length(); i++) {
                JSONObject optJSONObject = this.j.optJSONObject(i);
                if (optJSONObject != null && optJSONObject.has("DomainName")) {
                    String optString = optJSONObject.optString("DomainName");
                    hashSet.add(optString);
                    this.r.put(optString, Integer.valueOf(optJSONObject.optInt("DomainParseType")));
                }
            }
        }
        return hashSet;
    }

    public JSONArray a(String str) {
        JSONObject jSONObject = this.q;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.has(str)) {
                return this.q.getJSONArray(str);
            }
            return null;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public Map<String, Integer> b() {
        return this.r;
    }

    public Object a(String str, String str2) {
        if (this.p == null) {
            return null;
        }
        Log.d("LSSettings", "result:" + this.p.toString());
        try {
            if (this.p.has("Settings")) {
                JSONObject jSONObject = this.p.getJSONObject("Settings");
                if (jSONObject.has("BatchSettingsParams")) {
                    String optString = jSONObject.getJSONObject("BatchSettingsParams").getJSONObject("live_stream_strategy_engine").optString(str);
                    if (optString != null && optString.startsWith("\ufeff")) {
                        optString = optString.substring(1);
                    }
                    JSONObject jSONObject2 = new JSONObject(optString);
                    if (jSONObject2.has(str2)) {
                        return jSONObject2.get(str2);
                    }
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return null;
    }

    public JSONObject b(String str) {
        JSONObject jSONObject = this.p;
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.has("Settings")) {
                JSONObject jSONObject2 = this.p.getJSONObject("Settings");
                if (jSONObject2.has("BatchSettingsParams")) {
                    String optString = jSONObject2.getJSONObject("BatchSettingsParams").getJSONObject("live_stream_strategy_engine").optString(str);
                    if (optString != null && optString.startsWith("\ufeff")) {
                        optString = optString.substring(1);
                        Log.d("LSSettings", "remove:" + optString);
                    }
                    return new JSONObject(optString);
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return null;
    }
}
