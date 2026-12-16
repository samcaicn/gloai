package com.facebook.imagepipeline.core;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.disk.d;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;

/* compiled from: DiskStorageCacheFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements f {
    private c a;

    public b(c cVar) {
        this.a = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static com.facebook.cache.disk.d a(com.facebook.cache.disk.b bVar, com.facebook.cache.disk.c cVar) {
        return a(bVar, (com.facebook.cache.disk.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.cache.disk.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), PThreadExecutorsUtils.newSingleThreadExecutor(new DefaultThreadFactory("DiskStorageCacheFactory")));
    }

    public static com.facebook.cache.disk.d a(com.facebook.cache.disk.b bVar, com.facebook.cache.disk.c cVar, Executor executor) {
        com.facebook.cache.disk.c cVar2 = (com.facebook.cache.disk.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.cache.disk.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return new com.facebook.cache.disk.d(cVar2, bVar.g(), new d.b(bVar.f(), bVar.e(), bVar.d()), bVar.i(), bVar.h(), bVar.j(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(bVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), executor2, bVar.k());
    }

    @Override // com.facebook.imagepipeline.core.f
    public com.facebook.cache.disk.h a(com.facebook.cache.disk.b bVar) {
        return a(bVar, this.a.a(bVar));
    }
}
