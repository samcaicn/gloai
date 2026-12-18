package com.bytedance.sdk.open.aweme.b;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.b.a;
import com.bytedance.sdk.open.aweme.f.d_;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private final Context a;
    private final String b;

    public c(Context context, String str) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = str;
    }

    public boolean a(Activity activity, a.C0097a c0097a, com.bytedance.sdk.open.aweme.c.b bVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activity2 == null) {
            d.c("CommonAbilityImpl", "share: activity is null");
            return false;
        }
        if (bVar == null) {
            d.c("CommonAbilityImpl", "share: requestContext is null");
            return false;
        }
        if (TextUtils.isEmpty(bVar.a)) {
            d.c("CommonAbilityImpl", "share: remotePackageName is empty");
            return false;
        }
        if (c0097a == null) {
            d.c("CommonAbilityImpl", "share: request is null");
            return false;
        }
        if (!c0097a.checkArgs()) {
            d.c("CommonAbilityImpl", "share: checkArgs fail");
            return false;
        }
        com.bytedance.sdk.open.aweme.c.a_.b.a(bVar.a());
        c0097a.openExtraData = bVar.a();
        Bundle bundle = new Bundle();
        c0097a.toBundle(bundle);
        bundle.putString("_aweme_open_sdk_params_ability_client_key", this.b);
        bundle.putString("_aweme_open_sdk_params_ability_caller_package", this.a.getPackageName());
        bundle.putString("_aweme_open_sdk_params__ability_caller_sdk_version", "1");
        bundle.putString("_aweme_params_caller_open_sdk_name", bVar.b());
        bundle.putString("_aweme_params_caller_open_sdk_version", bVar.c());
        if (TextUtils.isEmpty(c0097a.callerLocalEntry)) {
            bundle.putString("_bytedance_params_from_entry", this.a.getPackageName() + "." + bVar.d());
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(bVar.a, bVar.b));
        intent.putExtras(bundle);
        try {
            ZeusTransformUtils.startActivityForResult(activity2, intent, RoomErrorKt.ERROR_CODE_MEDIA_ERROR, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.sdk.open.aweme.d.a_.a(bVar.a, "common");
            return true;
        } catch (Exception e) {
            d.c("CommonAbilityImpl", "fail to startActivity", e);
            return false;
        }
    }
}
