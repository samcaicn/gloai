package com.bytedance.android.monitorV2.net;

import com.bytedance.android.monitorV2.hybridSetting.entity.c;
import com.bytedance.android.monitorV2.hybridSetting.entity.d;
import com.bytedance.android.monitorV2.l.b;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TTNetSettingRequestService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends com.bytedance.android.monitorV2.j.a {
    public a(c cVar) {
        super(cVar);
    }

    @Override // com.bytedance.android.monitorV2.j.h
    public d c() {
        Call<String> call;
        try {
            try {
                call = ((MonitorNetApi) ZeusTransformUtils.preCheckCast(RetrofitUtils.createOkService(this.b.b(), MonitorNetApi.class), MonitorNetApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doPost(d(), e());
                try {
                    return a((String) ZeusTransformUtils.preCheckCast(call.execute().body(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                } catch (Throwable th) {
                    th = th;
                    try {
                        com.bytedance.android.monitorV2.util.c.a(th);
                        if (call != null) {
                            call.cancel();
                        }
                        return null;
                    } finally {
                        if (call != null) {
                            call.cancel();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                call = null;
            }
        } catch (Throwable th3) {
            com.bytedance.android.monitorV2.util.c.a(th3);
        }
    }

    private List<Header> d() {
        return new ArrayList();
    }

    private JsonObject e() {
        if (this.b.a() == null) {
            b.c(this.a, "monitor setting aid should not be null");
        }
        JsonObject jsonObject = new JsonObject();
        if (this.b.a() != null) {
            jsonObject.addProperty(Api.KEY_AID, this.b.a());
        }
        if (this.b.c() != null) {
            jsonObject.addProperty("os", this.b.c());
        }
        if (this.b.d() != null) {
            jsonObject.addProperty("os_version", this.b.d());
        }
        if (this.b.e() != null) {
            jsonObject.addProperty(Api.KEY_INSTALL_ID, this.b.e());
        }
        if (this.b.f() != null) {
            jsonObject.addProperty(Api.KEY_DEVICE_ID, this.b.f());
        }
        if (this.b.g() != null) {
            jsonObject.addProperty(Api.KEY_CHANNEL, this.b.g());
        }
        if (this.b.h() != null) {
            jsonObject.addProperty(Api.KEY_VERSION_CODE, this.b.h());
        }
        if (this.b.i() != null) {
            jsonObject.addProperty("update_version_code", this.b.i());
        }
        if (this.b.j() != null) {
            jsonObject.addProperty("region", this.b.j());
        }
        if (this.b.k() != null) {
            jsonObject.addProperty("language", this.b.k());
        }
        return jsonObject;
    }
}
