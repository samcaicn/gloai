package com.bytedance.sdk.component.log.impl;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AdLogManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static volatile List<e> a = new ArrayList();

    public static void a(a aVar, Context context) {
        d.a_.a(aVar, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        com.bytedance.sdk.component.log.impl.b.c.a("init  end");
    }

    public static List<e> a() {
        return a;
    }

    public static void a(com.bytedance.sdk.component.log.impl.c_.a aVar) {
        d.a_.a((com.bytedance.sdk.component.log.impl.c_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c_.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
