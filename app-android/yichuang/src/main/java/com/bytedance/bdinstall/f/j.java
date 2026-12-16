package com.bytedance.bdinstall.f;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.ap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DRSpecialLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j {
    private final ai a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(ai aiVar) {
        this.a = aiVar;
    }

    public boolean a(JSONObject jSONObject, com.bytedance.bdinstall.r rVar) throws JSONException, SecurityException {
        if (rVar.d()) {
            jSONObject.put("scene", 2);
        }
        jSONObject.put("device_platform", "android");
        new q().a(jSONObject);
        jSONObject.put("git_hash", "392d3f5");
        jSONObject.put(Api.KEY_SDK_VERSION_CODE, com.bytedance.bdinstall.q.b);
        jSONObject.put("sdk_target_version", 30);
        jSONObject.put("req_id", com.bytedance.bdinstall.l.o.a());
        jSONObject.put(Api.KEY_SDK_VERSION, "4.3.2-rc.6");
        jSONObject.put("guest_mode", this.a.M() ? 1 : 0);
        jSONObject.put("sdk_flavor", "cnInner");
        if (com.bytedance.bdinstall.migrate.a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a)) {
            String a = com.bytedance.bdinstall.migrate.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a);
            if (TextUtils.isEmpty(a)) {
                a = "";
            }
            try {
                jSONObject.put("old_did", a);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        a(jSONObject);
        com.bytedance.bdinstall.j.c cVar = (com.bytedance.bdinstall.j.c) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.c.class, String.valueOf(this.a.a())), com.bytedance.bdinstall.j.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar != null) {
            cVar.a(jSONObject);
        }
        a(this.a, rVar, cVar);
        return true;
    }

    private void a(JSONObject jSONObject) throws JSONException {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ap G = this.a.G();
        if (G != null) {
            jSONObject.put("pre_installed_channel", G.a(context));
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                jSONObject.put("apk_first_install_time", packageInfo.firstInstallTime);
                jSONObject.put("is_system_app", (packageInfo.applicationInfo.flags & 1) == 1 ? 1 : 0);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(ai aiVar, com.bytedance.bdinstall.r rVar, com.bytedance.bdinstall.j.c cVar) {
        com.bytedance.bdinstall.j.c cVar2 = (com.bytedance.bdinstall.j.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.bdinstall.j.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.bdinstall.c.c c = com.bytedance.bdinstall.l.e.a().c(aiVar.a());
        com.bytedance.bdinstall.c.a d = com.bytedance.bdinstall.l.e.a().d(aiVar.a());
        if (rVar.d()) {
            c.a(2);
            d.a(2);
        } else if (aiVar.M()) {
            c.a(1);
            d.a(1);
        } else {
            c.a(0);
            d.a(0);
        }
        if (cVar2 != null) {
            c.b(cVar2.a() ? 1 : 0);
            d.b(cVar2.a() ? 1 : 0);
        }
    }
}
