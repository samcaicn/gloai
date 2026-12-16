package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.concurrent.Executor;

/* compiled from: QualifiedResourceFetchProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class an extends z {
    private final ContentResolver a;

    @Override // com.facebook.imagepipeline.producers.z
    public String a() {
        return "QualifiedResourceFetchProducer";
    }

    public an(Executor executor, com.facebook.common.f.i iVar, ContentResolver contentResolver) {
        super((Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.a = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.z
    public com.facebook.imagepipeline.g.e a(com.facebook.imagepipeline.k.b bVar) throws IOException {
        return b(this.a.openInputStream(bVar.b()), -1);
    }
}
