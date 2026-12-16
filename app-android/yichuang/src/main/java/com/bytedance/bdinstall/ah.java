package com.bytedance.bdinstall;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InstallInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ah implements Cloneable {
    private String a = "";
    private String b = "";
    private String c;
    private String d;
    private String e;

    public String a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.c = str;
    }

    public void d(String str) {
        this.d = str;
    }

    public String e() {
        return this.e;
    }

    public void e(String str) {
        this.e = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("did", this.a);
            jSONObject.put("iid", this.b);
            jSONObject.put(Api.KEY_OPEN_UDID, this.c);
            jSONObject.put("cliend_udid", this.d);
            jSONObject.put(Api.KEY_SSID, this.e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ah f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            ah ahVar = new ah();
            ahVar.a(jSONObject.optString("did", ""));
            ahVar.b(jSONObject.optString("iid", ""));
            ahVar.c(jSONObject.optString(Api.KEY_OPEN_UDID, ""));
            ahVar.d(jSONObject.optString("cliend_udid", ""));
            ahVar.e(jSONObject.optString(Api.KEY_SSID, ""));
            return ahVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String toString() {
        return "{d='" + this.a + "', i='" + this.b + "', o='" + this.c + "', c='" + this.d + "', s='" + this.e + "'}";
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public ah clone() {
        try {
            return (ah) ZeusTransformUtils.preCheckCast(super.clone(), ah.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (CloneNotSupportedException e) {
            q.b("clone error", e);
            return null;
        }
    }
}
