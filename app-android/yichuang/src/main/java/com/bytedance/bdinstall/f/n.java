package com.bytedance.bdinstall.f;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.au;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceParamsLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n extends d {
    private final Context e;
    private final ai f;
    private final com.bytedance.bdinstall.r g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, ai aiVar, com.bytedance.bdinstall.r rVar) {
        super(false, true);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = aiVar;
        this.g = rVar;
    }

    @Override // com.bytedance.bdinstall.f.d
    public boolean a(JSONObject jSONObject) throws JSONException, SecurityException {
        au.a(jSONObject, "carrier", com.bytedance.bdinstall.l.q.a(this.f));
        au.a(jSONObject, "mcc_mnc", com.bytedance.bdinstall.l.q.b(this.f));
        com.bytedance.bdinstall.j.a aVar = (com.bytedance.bdinstall.j.a) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.a.class, String.valueOf(this.f.a())), com.bytedance.bdinstall.j.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        au.a(jSONObject, Api.KEY_C_UDID, aVar.a());
        if (!this.g.d()) {
            au.a(jSONObject, Api.KEY_OPEN_UDID, aVar.a(true));
        }
        return true;
    }

    @Override // com.bytedance.bdinstall.f.d
    public void b(JSONObject jSONObject) {
        super.b(jSONObject);
        jSONObject.remove("carrier");
        jSONObject.remove("mcc_mnc");
        jSONObject.remove(Api.KEY_C_UDID);
        jSONObject.remove(Api.KEY_OPEN_UDID);
    }
}
