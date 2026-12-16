package com.bytedance.bdinstall.k;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DeviceParamProviderCreator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f extends e {
    public static void b(Context context, r rVar, ai aiVar) {
        com.bytedance.bdinstall.j.a gVar;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k a = a(context2, rVar, aiVar);
        if (rVar.b()) {
            gVar = new g(context2, a);
        } else {
            gVar = new c(context2, a);
        }
        com.bytedance.bdinstall.j.c cVar = (com.bytedance.bdinstall.j.c) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.c.class, aiVar.b()), com.bytedance.bdinstall.j.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar != null) {
            gVar = (com.bytedance.bdinstall.j.a) ZeusTransformUtils.preCheckCast(cVar.a(com.bytedance.bdinstall.j.a.class, gVar), com.bytedance.bdinstall.j.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.a.class, gVar, aiVar.b());
    }
}
