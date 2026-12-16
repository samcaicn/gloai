package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import com.bytedance.android.live.base.api.MethodChannelServiceWrapper;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.middleware.utils.PluginInfoUtils;
import com.bytedance.android.livesdk.log.model.aa;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TobExtraFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ac extends a<aa> {
    private String a = null;
    private String b = null;
    private String c = null;

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Object obj) {
        a((aa) ZeusTransformUtils.preCheckCast(obj, aa.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(aa aaVar) {
        if (this.b == null) {
            this.b = String.valueOf(PluginInfoUtils.INSTANCE.getPluginVersionCode());
        }
        if (this.c == null) {
            try {
                MethodChannelServiceWrapper methodChannelServiceWrapper = (MethodChannelServiceWrapper) ZeusTransformUtils.preCheckCast(e.a(MethodChannelServiceWrapper.class), MethodChannelServiceWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (methodChannelServiceWrapper != null) {
                    this.c = methodChannelServiceWrapper.invokeMethod("getPanglePluginVersion", new HashMap()).toString();
                }
            } catch (Throwable unused) {
                this.c = "";
            }
        }
        JSONObject jSONObject = null;
        if (!TextUtils.isEmpty(aaVar.a)) {
            try {
                jSONObject = new JSONObject(aaVar.a);
            } catch (JSONException unused2) {
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("plugin_version_code", this.b);
            jSONObject.put("pangle_plugin_version", this.c);
            if (!jSONObject.has("live_interaction_type") && aaVar.b != -1) {
                jSONObject.put("live_interaction_type", aaVar.b);
            }
            this.a = jSONObject.toString();
        } catch (JSONException unused3) {
        }
    }

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public void a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(this.a)) {
            return;
        }
        map2.put("tob_extra", this.a);
    }

    public String b() {
        return this.a;
    }
}
