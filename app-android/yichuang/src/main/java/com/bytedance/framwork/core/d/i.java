package com.bytedance.framwork.core.d;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MonitorHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private static String a;

    public static String a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a == null) {
            String replace = com.bytedance.framwork.core.b.f.i.a(context2).replace(context2.getPackageName(), "p").replace(":", "_");
            a = replace;
            a = replace.replace(".", "_");
        }
        return a;
    }
}
