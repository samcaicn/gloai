package com.bytedance.android.monitorV2.j;

import com.bytedance.applog.server.Api;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import f.aa;
import f.ab;
import f.v;
import f.x;
import java.io.IOException;
import org.json.JSONObject;

/* compiled from: HybridSettingRequestService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends a {
    private String c;

    public e(com.bytedance.android.monitorV2.hybridSetting.entity.c cVar) {
        super(cVar);
        this.c = "/monitor_web/settings/hybrid-settings";
    }

    @Override // com.bytedance.android.monitorV2.j.h
    public com.bytedance.android.monitorV2.hybridSetting.entity.d c() {
        try {
            return a(new x().z().a().a(new aa.a().a(this.b.b() + this.c).a("POST", ab.create(v.a("application/json"), d())).b(UrlUtils.CONTENT_TYPE, "application/json").c()).b().h().f());
        } catch (IOException e) {
            com.bytedance.android.monitorV2.util.c.a(e);
            return null;
        }
    }

    private String d() {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_AID, this.b.a());
        if (this.b.a() == null) {
            com.bytedance.android.monitorV2.l.b.c(this.a, "monitor setting aid should not be null");
        }
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "os", this.b.c());
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "os_version", this.b.d());
        com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_INSTALL_ID, this.b.e());
        com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_DEVICE_ID, this.b.f());
        com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_CHANNEL, this.b.g());
        com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_VERSION_CODE, this.b.h());
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "update_version_code", this.b.i());
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "region", this.b.j());
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "language", this.b.k());
        return jSONObject.toString();
    }
}
