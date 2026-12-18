package com.bytedance.sdk.open.douyin;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.init.DouYinSdkContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class d {
    private static b a;

    public static com.bytedance.sdk.open.douyin.a_.a a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a == null || activity2 == null) {
            return null;
        }
        DouYinSdkContext.inst().setContext(activity2);
        return new com.bytedance.sdk.open.douyin.impl.a(activity2, a.a);
    }

    public static boolean a() {
        return DouYinSdkContext.inst().isBoe();
    }

    @Deprecated
    public static boolean a(b bVar) {
        if (bVar == null || TextUtils.isEmpty(bVar.a)) {
            return false;
        }
        a = bVar;
        DouYinSdkContext.inst().setClientKey(bVar.a);
        return true;
    }
}
