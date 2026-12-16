package com.bytedance.sdk.component.log.impl.a.a;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.a.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DBAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends b {
    private static volatile a a;

    @Override // com.bytedance.sdk.component.log.impl.a.a.b
    public /* bridge */ /* synthetic */ b.C0092b a() {
        return super.a();
    }

    public static a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a(context2);
                }
            }
        }
        return a;
    }

    private a(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
