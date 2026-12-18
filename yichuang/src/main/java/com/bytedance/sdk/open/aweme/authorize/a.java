package com.bytedance.sdk.open.aweme.authorize;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.core.OpenServiceManager;
import com.bytedance.sdk.open.aweme.core.service.OpenDouYinAppService;
import com.bytedance.sdk.open.aweme.f.d_;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private final String a;

    public a(String str) {
        this.a = str;
    }

    private Pair<ComponentName, Boolean> a(Activity activity, Authorization.Request request, String str, String str2) {
        boolean z;
        ComponentName componentName;
        boolean a = a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        boolean z2 = true;
        try {
        } catch (NullPointerException e) {
            d.d("AuthImpl", "check onlyUserInfoAndSkip error: " + e.getMessage());
        }
        if (request.scope.split(",").length == 2 && request.scope.contains("user_info")) {
            if (request.scope.contains("skip_auth_confirm")) {
                z = true;
                Bundle bundle = request.extras;
                boolean z3 = bundle == null && bundle.getBoolean("tob_silent_auth", false);
                if (!a && z3 && z) {
                    componentName = new ComponentName(str, a("openauthorize.AwemeAuthSilentActivity"));
                } else {
                    componentName = new ComponentName(str, str2);
                    z2 = false;
                }
                return new Pair<>(componentName, Boolean.valueOf(z2));
            }
        }
        z = false;
        Bundle bundle2 = request.extras;
        if (bundle2 == null) {
        }
        if (!a) {
        }
        componentName = new ComponentName(str, str2);
        z2 = false;
        return new Pair<>(componentName, Boolean.valueOf(z2));
    }

    private String a(String str) {
        return "com.ss.android.ugc.aweme." + str;
    }

    private boolean a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, "com.ss.android.ugc.aweme.openauthorize.AwemeAuthSilentActivity"));
        ActivityInfo resolveActivityInfo = intent.resolveActivityInfo(context2.getPackageManager(), 65536);
        return resolveActivityInfo != null && resolveActivityInfo.exported && com.bytedance.sdk.open.aweme.f.a_.a(context2, str, "com.ss.android.ugc.aweme.openauthorize.AwemeAuthSilentActivity") >= 10;
    }

    public boolean a(Activity activity, Authorization.Request request, com.bytedance.sdk.open.aweme.c.b bVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 == null) {
            d.c("AuthImpl", "authorizeNative: activity is null");
            return false;
        }
        if (bVar == null) {
            d.c("AuthImpl", "authorizeNative: requestContext is null");
            return false;
        }
        if (TextUtils.isEmpty(bVar.a)) {
            d.c("AuthImpl", "authorizeNative: packageName is " + bVar.a);
            return false;
        }
        if (request == null) {
            d.c("AuthImpl", "authorizeNative: req is null");
            return false;
        }
        if (!request.checkArgs()) {
            d.c("AuthImpl", "authorizeNative: checkArgs fail");
            return false;
        }
        com.bytedance.sdk.open.aweme.c.a_.b.a(bVar.a());
        if (bVar.a() != null) {
            bVar.a().a("auth_type", HotsoonAd.AdType.TYPE_SDK);
        }
        request.openExtraData = bVar.a();
        Bundle bundle = new Bundle();
        request.toBundle(bundle);
        bundle.putString("_bytedance_params_client_key", this.a);
        bundle.putString("_bytedance_params_type_caller_package", activity2.getPackageName());
        if (TextUtils.isEmpty(request.callerLocalEntry)) {
            bundle.putString("_bytedance_params_from_entry", com.bytedance.sdk.open.aweme.f.a_.a(activity2.getPackageName(), bVar.d()));
        }
        bundle.putString("_aweme_params_caller_open_sdk_name", bVar.b());
        bundle.putString("_aweme_params_caller_open_sdk_version", bVar.c());
        Intent intent = new Intent();
        Pair<ComponentName, Boolean> a = a(activity2, request, bVar.a, bVar.b);
        intent.setComponent((ComponentName) ZeusTransformUtils.preCheckCast(a.first, ComponentName.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        intent.putExtras(bundle);
        try {
            OpenDouYinAppService openDouYinAppService = (OpenDouYinAppService) ZeusTransformUtils.preCheckCast(OpenServiceManager.getInst().getService(OpenDouYinAppService.class), OpenDouYinAppService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (openDouYinAppService != null) {
                openDouYinAppService.authWithStartApp(activity2, intent);
            } else {
                ZeusTransformUtils.startActivityForResult(activity2, intent, 100, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.bytedance.sdk.open.aweme.d.a_.a(request, com.bytedance.sdk.open.aweme.d.a_.b(bVar.a));
            }
            if (((Boolean) ZeusTransformUtils.preCheckCast(a.second, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                activity2.overridePendingTransition(0, 0);
            }
            com.bytedance.sdk.open.aweme.d.a_.a(bVar.a, "auth");
            return true;
        } catch (Exception e) {
            d.c("AuthImpl", "authorizeNative: fail to startActivityForResult", e);
            return false;
        }
    }

    public boolean a(Activity activity, Class<?> cls, Authorization.Request request) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 == null) {
            d.c("AuthImpl", "authorizeWeb: activity is null");
            return false;
        }
        if (request == null) {
            d.c("AuthImpl", "authorizeWeb: req is null");
            return false;
        }
        if (!request.checkArgs()) {
            d.c("AuthImpl", "authorizeWeb: checkArgs fail");
            return false;
        }
        Bundle bundle = new Bundle();
        request.toBundle(bundle);
        bundle.putString("_bytedance_params_client_key", this.a);
        bundle.putString("_bytedance_params_type_caller_package", activity2.getPackageName());
        Intent intent = new Intent(activity2, cls);
        intent.putExtras(bundle);
        intent.addFlags(67108864);
        try {
            ZeusTransformUtils.startActivity(activity2, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.sdk.open.aweme.d.a_.a(request, "H5");
            return true;
        } catch (Exception e) {
            d.c("AuthImpl", "authorizeWeb: fail to startActivity", e);
            return false;
        }
    }
}
