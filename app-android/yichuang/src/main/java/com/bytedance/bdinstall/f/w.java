package com.bytedance.bdinstall.f;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PackageLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class w extends d {
    private final Context e;
    private final ai f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, ai aiVar) {
        super(false, false);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = aiVar;
    }

    @Override // com.bytedance.bdinstall.f.d
    public boolean a(JSONObject jSONObject) throws JSONException {
        int i;
        String packageName = this.e.getPackageName();
        if (TextUtils.isEmpty(this.f.d())) {
            jSONObject.put("package", packageName);
        } else {
            if (com.bytedance.bdinstall.q.a()) {
                com.bytedance.bdinstall.q.a("has zijie pkg");
            }
            jSONObject.put("package", this.f.d());
            jSONObject.put("real_package_name", packageName);
        }
        try {
            jSONObject.put(Api.KEY_APP_VERSION, this.f.e());
            jSONObject.put("app_version_minor", this.f.f());
            jSONObject.put(Api.KEY_VERSION_CODE, this.f.g());
            jSONObject.put("update_version_code", this.f.h());
            jSONObject.put("manifest_version_code", this.f.i());
            if (!TextUtils.isEmpty(this.f.j())) {
                jSONObject.put("app_name", this.f.j());
            }
            if (!TextUtils.isEmpty(this.f.l())) {
                jSONObject.put("tweaked_channel", this.f.l());
            }
            try {
                PackageInfo packageInfo = this.e.getPackageManager().getPackageInfo(packageName, 0);
                if (packageInfo.applicationInfo == null || (i = packageInfo.applicationInfo.labelRes) <= 0) {
                    return true;
                }
                jSONObject.put("display_name", this.e.getString(i));
                return true;
            } catch (Throwable th) {
                com.bytedance.bdinstall.q.b("PackageLoader#getPackageInfo error", th);
                return true;
            }
        } catch (Throwable th2) {
            com.bytedance.bdinstall.q.a(th2);
            return false;
        }
    }
}
