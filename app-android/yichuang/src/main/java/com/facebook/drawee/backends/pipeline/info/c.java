package com.facebook.drawee.backends.pipeline.info;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: ImageOriginRequestListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends com.facebook.imagepipeline.h.a {
    private String a;

    @Nullable
    private final b b;

    public c(String str, @Nullable b bVar) {
        this.b = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b(str);
    }

    public void b(String str) {
        this.a = str;
    }

    @Override // com.facebook.imagepipeline.h.a, com.facebook.imagepipeline.producers.am
    public void a(String str, String str2, boolean z) {
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(this.a, d.a(str2), z);
        }
    }
}
