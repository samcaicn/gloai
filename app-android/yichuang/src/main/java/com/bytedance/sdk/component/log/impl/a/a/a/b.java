package com.bytedance.sdk.component.log.impl.a.a.a;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AdEventV3RepoImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends a {
    @Override // com.bytedance.sdk.component.log.impl.a.a.a.a
    public byte c() {
        return (byte) 2;
    }

    @Override // com.bytedance.sdk.component.log.impl.a.a.a.a
    public byte d() {
        return (byte) 3;
    }

    public b(Context context, com.bytedance.sdk.component.log.impl.c.b.a aVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aVar);
    }

    @Override // com.bytedance.sdk.component.log.impl.a.a.a.a
    public String b() {
        return i.d().b().c();
    }
}
