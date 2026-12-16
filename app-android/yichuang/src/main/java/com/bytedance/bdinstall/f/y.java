package com.bytedance.bdinstall.f;

import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.au;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ServerIdLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class y extends d {
    private final ai e;
    private final com.bytedance.bdinstall.r f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(ai aiVar, com.bytedance.bdinstall.r rVar) {
        super(true, false, false);
        this.e = aiVar;
        this.f = rVar;
    }

    @Override // com.bytedance.bdinstall.f.d
    public boolean a(JSONObject jSONObject) throws JSONException {
        SharedPreferences a = this.f.a(this.e);
        String b = ((com.bytedance.bdinstall.j.a) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.a.class, String.valueOf(this.e.a())), com.bytedance.bdinstall.j.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        String string = a.getString("bd_did", null);
        String string2 = a.getString(Api.KEY_INSTALL_ID, null);
        String string3 = a.getString(Api.KEY_SSID, null);
        if (com.bytedance.bdinstall.q.a()) {
            com.bytedance.bdinstall.q.a("load d=" + b + " i=" + string2 + " s=" + string3);
        }
        au.a(jSONObject, Api.KEY_INSTALL_ID, string2);
        au.a(jSONObject, Api.KEY_DEVICE_ID, b);
        au.a(jSONObject, Api.KEY_SSID, string3);
        au.a(jSONObject, "bd_did", string);
        return true;
    }

    @Override // com.bytedance.bdinstall.f.d
    public void b(JSONObject jSONObject) throws SecurityException {
        jSONObject.remove("bd_did");
        jSONObject.remove(Api.KEY_INSTALL_ID);
        jSONObject.remove(Api.KEY_SSID);
        jSONObject.remove(Api.KEY_DEVICE_ID);
    }
}
