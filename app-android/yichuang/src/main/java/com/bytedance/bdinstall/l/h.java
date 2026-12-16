package com.bytedance.bdinstall.l;

import android.content.Context;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InstallPmsUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    public static boolean a(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "android.permission.READ_PHONE_STATE");
    }

    private static boolean a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        try {
            return context2.checkSelfPermission(str) == 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
