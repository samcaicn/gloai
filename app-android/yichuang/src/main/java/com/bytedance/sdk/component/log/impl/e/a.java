package com.bytedance.sdk.component.log.impl.e;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MyTrack.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile b a;

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new f((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
        }
        return a;
    }
}
