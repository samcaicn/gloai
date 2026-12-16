package com.bytedance.framwork.core.e.a;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.frameworks.core.encrypt.RequestEncryptUtils;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.geckox.net.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: NetworkHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private String a;
    private volatile boolean b;
    private int c;
    private String d;
    private Boolean e;

    private i() {
        this.d = null;
    }

    public static i a() {
        return a.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(byte[] bArr) {
        boolean equals;
        Object obj;
        if (bArr != null && bArr.length != 0) {
            try {
                String b = b();
                com.bytedance.services.apm.api.c a2 = a(b, bArr);
                if (k.d()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("http result:");
                    if (a2 == null) {
                        obj = -1;
                    } else {
                        obj = a2.a() + " header:" + a2.c();
                    }
                    sb.append(obj);
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", sb.toString());
                }
                this.a = null;
                this.d = null;
                boolean z = true;
                if (a2 != null && a2.a() > 0) {
                    this.b = false;
                    if (500 <= a2.a() && a2.a() <= 600) {
                        Boolean bool = this.e;
                        if (bool != null && bool.booleanValue()) {
                            d.a().b();
                        }
                        this.e = true;
                        return false;
                    }
                    JSONObject a3 = a(a2);
                    if (a3 != null && a2.a() == 200) {
                        String optString = a3.optString("message");
                        String optString2 = a3.optString("redirect");
                        long optLong = a3.optLong("delay");
                        if ("success".equals(optString)) {
                            d.a().e();
                            this.d = b;
                            this.e = false;
                            equals = false;
                        } else {
                            this.e = true;
                            equals = "drop data".equals(optString);
                            if (k.d()) {
                                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "responseMessage:" + optString);
                            }
                            z = false;
                        }
                        this.a = optString2;
                        if (optLong > 0) {
                            d.a().a(optLong);
                        }
                        if (equals) {
                            d.a().g();
                        } else {
                            d.a().h();
                        }
                        return z;
                    }
                    this.e = true;
                    return false;
                }
                this.b = true;
                Boolean bool2 = this.e;
                if (bool2 != null && bool2.booleanValue()) {
                    d.a().c();
                }
                this.e = true;
                return false;
            } catch (Throwable th) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "sendLog failed.", th);
            }
        }
        return false;
    }

    private JSONObject a(com.bytedance.services.apm.api.c cVar) {
        try {
            JSONObject jSONObject = new JSONObject(new String(cVar.b()));
            Map<String, String> c = cVar.c();
            String str = (c == null || c.isEmpty()) ? null : (String) ZeusTransformUtils.preCheckCast(c.get("ran"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            boolean z = true;
            try {
                String optString = jSONObject.optString("data");
                if (!optString.isEmpty()) {
                    if (!TextUtils.isEmpty(str)) {
                        String a2 = com.bytedance.framwork.core.e.c.b.a(optString.getBytes(), str);
                        jSONObject = new JSONObject(a2);
                        z = true ^ TextUtils.isEmpty(a2);
                    } else {
                        jSONObject = new JSONObject(new String(optString.getBytes()));
                    }
                }
                if (z) {
                    return jSONObject;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                return jSONObject2;
            } catch (Throwable unused) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("message", "success");
                return jSONObject3;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    private String b() {
        List<String> j = d.a().j();
        if (!TextUtils.isEmpty(this.a)) {
            if (j != null && j.size() > 0) {
                try {
                    return Api.SCHEMA_HTTPS + this.a + new URL((String) ZeusTransformUtils.preCheckCast(j.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPath();
                } catch (Throwable unused) {
                }
            }
            return null;
        }
        if (!TextUtils.isEmpty(this.d)) {
            return this.d;
        }
        if (this.b) {
            this.c++;
        }
        int size = j.size();
        int i = this.c;
        if (size > i && i >= 0) {
            return (String) ZeusTransformUtils.preCheckCast(j.get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.c = 0;
        return (String) ZeusTransformUtils.preCheckCast(j.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private com.bytedance.services.apm.api.c a(String str, byte[] bArr) throws Exception {
        byte[] bArr2;
        String a2;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap(k.b());
        try {
            bArr2 = com.bytedance.framwork.core.sdkmonitor.g.a(bArr, hashMap);
        } catch (Exception unused) {
            bArr2 = null;
        }
        if (bArr2 == null) {
            bArr2 = bArr;
        }
        hashMap.put(UrlUtils.CONTENT_TYPE, "application/json; charset=utf-8");
        if (d.a().k()) {
            bArr2 = TTEncryptUtils.encrypt(bArr2, bArr2.length);
            if (bArr2 != null) {
                hashMap2.put("tt_data", "a");
                String a3 = com.bytedance.a.a.h.a(str, hashMap2);
                hashMap.put(UrlUtils.CONTENT_TYPE, "application/octet-stream;tt-data=a");
                if (k.d()) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "before encrypt url:" + a3);
                }
                LinkedList linkedList = new LinkedList();
                a2 = RequestEncryptUtils.tryEncryptRequest(a3, linkedList);
                if (k.d()) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "after encrypt url:" + a2);
                }
                hashMap.putAll(com.bytedance.a.a.e.b(linkedList));
            } else {
                a2 = com.bytedance.a.a.h.a(str, hashMap2);
            }
        } else {
            a2 = com.bytedance.a.a.h.a(str, hashMap2);
        }
        hashMap.put("Version-Code", "1");
        if (bArr2 != null) {
            bArr = bArr2;
        }
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "http request:url:" + a2 + " headers:" + hashMap);
        }
        return k.a(a2, hashMap, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NetworkHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private static i a = new i();
    }
}
