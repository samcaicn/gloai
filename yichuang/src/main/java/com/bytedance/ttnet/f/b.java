package com.bytedance.ttnet.f;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.HttpDns;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.URLDispatcher;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.ttnet.f.c_;
import com.bytedance.ttnet.utils.TtnetUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private Context a;
    private a b;
    private boolean c;
    private String d;

    public b(Context context, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = "";
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = z;
        this.b = new a();
    }

    private a a(JSONObject jSONObject) {
        try {
            URLDispatcher.inst().getHostReplaceMap().clear();
            JSONObject optJSONObject = jSONObject.optJSONObject("tnc_config");
            a aVar = new a();
            if (optJSONObject == null) {
                return aVar;
            }
            if (optJSONObject.has("local_enable")) {
                aVar.a = optJSONObject.getInt("local_enable") != 0;
            }
            if (optJSONObject.has("probe_enable")) {
                aVar.b = optJSONObject.getInt("probe_enable") != 0;
            }
            if (optJSONObject.has("local_host_filter")) {
                JSONArray jSONArray = optJSONObject.getJSONArray("local_host_filter");
                HashMap hashMap = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put(string, 0);
                        }
                    }
                }
                aVar.c = hashMap;
            } else {
                aVar.c = null;
            }
            if (optJSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = optJSONObject.getJSONObject("host_replace_map");
                if (jSONObject2.length() > 0) {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String string2 = jSONObject2.getString(str);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(string2)) {
                            URLDispatcher.inst().getHostReplaceMap().put(str, string2);
                        }
                    }
                }
            }
            aVar.d = optJSONObject.optInt("req_to_cnt", aVar.d);
            aVar.e = optJSONObject.optInt("req_to_api_cnt", aVar.e);
            aVar.f = optJSONObject.optInt("req_to_ip_cnt", aVar.f);
            aVar.g = optJSONObject.optInt("req_err_cnt", aVar.g);
            aVar.h = optJSONObject.optInt("req_err_api_cnt", aVar.h);
            aVar.i = optJSONObject.optInt("req_err_ip_cnt", aVar.i);
            aVar.j = optJSONObject.optInt("update_interval", aVar.j);
            aVar.k = optJSONObject.optInt("update_random_range", aVar.k);
            aVar.l = optJSONObject.optString("http_code_black", aVar.l);
            return aVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private String b() {
        if (TextUtils.isEmpty(c.c())) {
            Logger.d("TNCConfigHandler", "getGetDomainDefaultJson no existed");
            return null;
        }
        try {
            String string = new JSONObject(c.c()).getString("data");
            Logger.d("TNCConfigHandler", "use get domain default json.");
            return string;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private boolean b(String str) {
        boolean z = true;
        if (TextUtils.isEmpty(str) || !StoreRegionManager.inst().isStoreRegionRuleEnabled()) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        if (!TtnetUtil.splitStringIntoKeyValuePairs(str, ";", "=", arrayList) || arrayList.size() != 3) {
            return false;
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(arrayList.get(1), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str3 = (String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(arrayList.get(0), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (((String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(arrayList.get(2), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).first, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equals("force_accept") && ((String) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(arrayList.get(2), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).second, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equals("true")) {
            return true;
        }
        String storeRegionSrc = StoreRegionManager.inst().getStoreRegionSrc();
        if (storeRegionSrc.equals("did") || storeRegionSrc.equals(Api.KEY_UID) ? !str2.equals(storeRegionSrc) || !str3.equals(StoreRegionManager.inst().getStoreRegion()) : str2.equals("did") || str2.equals(Api.KEY_UID)) {
            z = false;
        }
        Logger.d("TNCConfigHandler", "accept: " + z + " tnc source: " + str2 + " tnc region: " + str3 + " user source: " + storeRegionSrc + " user region: " + StoreRegionManager.inst().getStoreRegion());
        return z;
    }

    public a a() {
        return this.b;
    }

    public void a(long j) {
        Logger.d("TNCConfigHandler", "load local config");
        if (this.c) {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences("ttnet_tnc_config", 0);
            String string = sharedPreferences.getString("tnc_config_str", null);
            String string2 = sharedPreferences.getString("ttnet_tnc_etag", null);
            String string3 = sharedPreferences.getString("ttnet_tnc_abtest", null);
            if (TextUtils.isEmpty(string)) {
                string = b();
                if (TextUtils.isEmpty(string)) {
                    Logger.d("TNCConfigHandler", "load local config failed.");
                    return;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(string);
                URLDispatcher.inst().onServerConfigChanged(jSONObject, c.EnumC0108c.TTCACHE.a, string2, string3, j);
                HttpDns.getService().onServerConfigChanged(jSONObject);
                a a = a(jSONObject);
                if (a != null) {
                    this.b = a;
                }
                if (Logger.debug()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("loadLocalConfig: ");
                    sb.append(a == null ? "null" : a.toString());
                    Logger.d("TNCConfigHandler", sb.toString());
                }
            } catch (Throwable th) {
                th.printStackTrace();
                if (Logger.debug()) {
                    Logger.d("TNCConfigHandler", "loadLocalConfig: except: " + th.getMessage());
                }
            }
        }
    }

    public void a(String str) {
        this.d = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b7, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013b, code lost:
    
        if (android.text.TextUtils.isEmpty(r16.d) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(org.json.JSONObject r17, com.bytedance.ttnet.f.c_.EnumC0108c r18, java.lang.String r19, java.lang.String r20, long r21) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.f.b_.a(org.json.JSONObject, com.bytedance.ttnet.f.c$c, java.lang.String, java.lang.String, long):boolean");
    }

    public void b(long j) {
        try {
            String a = com.bytedance.ttnet.utils.b.a(this.a, 4);
            if (TextUtils.isEmpty(a)) {
                a = b();
                if (TextUtils.isEmpty(a)) {
                    Logger.d("TNCConfigHandler", "load local config failed.");
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject(a);
            a a2 = a(jSONObject);
            URLDispatcher.inst().onServerConfigChanged(jSONObject, c.EnumC0108c.TTCACHE.a, com.bytedance.ttnet.utils.b.a(this.a, 5), com.bytedance.ttnet.utils.b.a(this.a, 6), j);
            HttpDns.getService().onServerConfigChanged(jSONObject);
            if (Logger.debug()) {
                StringBuilder sb = new StringBuilder();
                sb.append("loadLocalConfigForOtherProcess, config: ");
                sb.append(a2 == null ? "null" : a2.toString());
                Logger.d("TNCConfigHandler", sb.toString());
            }
            if (a2 != null) {
                this.b = a2;
            }
        } catch (Throwable th) {
            if (Logger.debug()) {
                Logger.d("TNCConfigHandler", "loadLocalConfigForOtherProcess, except: " + th.getMessage());
            }
        }
    }
}
