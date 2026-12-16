package com.bytedance.lighten.loader;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FrescoImageLoaderDelegate implements com.bytedance.lighten.a.n {
    private com.bytedance.lighten.a.c mFrescoCache;
    private com.bytedance.lighten.a.i mImpl;

    @Override // com.bytedance.lighten.a.n
    public void init(com.bytedance.lighten.a.q qVar) {
        com.bytedance.lighten.a.h.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(qVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (qVar.n()) {
            com.facebook.imagepipeline.core.i a = t.a(qVar);
            com.facebook.drawee.backends.pipeline.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(qVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a);
            s.a().a(a);
            com.facebook.common.d.a.b(qVar.d());
        }
        l lVar = new l();
        this.mFrescoCache = lVar;
        this.mImpl = new p(lVar);
    }

    @Override // com.bytedance.lighten.a.n
    public com.bytedance.lighten.a.s load(int i) {
        return new com.bytedance.lighten.a.s(Uri.parse("res://" + com.bytedance.lighten.a.p.a + "/" + i));
    }

    public com.bytedance.lighten.a.s load(File file) {
        return new com.bytedance.lighten.a.s(Uri.fromFile(file));
    }

    @Override // com.bytedance.lighten.a.n
    public com.bytedance.lighten.a.s load(String str) {
        return new com.bytedance.lighten.a.s(str);
    }

    public com.bytedance.lighten.a.s load(Uri uri) {
        return new com.bytedance.lighten.a.s(uri);
    }

    @Override // com.bytedance.lighten.a.n
    public com.bytedance.lighten.a.s load(com.bytedance.lighten.a.a.a aVar) {
        return new com.bytedance.lighten.a.s(aVar);
    }

    public com.bytedance.lighten.a.c getCache() {
        return this.mFrescoCache;
    }

    @Override // com.bytedance.lighten.a.i
    public void trimMemory(int i) {
        this.mImpl.trimMemory(i);
    }

    @Override // com.bytedance.lighten.a.i
    public void trimDisk(int i) {
        this.mImpl.trimDisk(i);
    }

    @Override // com.bytedance.lighten.a.i
    public void display(com.bytedance.lighten.a.r rVar) {
        this.mImpl.display(rVar);
    }

    @Override // com.bytedance.lighten.a.i
    public void loadBitmap(com.bytedance.lighten.a.r rVar) {
        this.mImpl.loadBitmap(rVar);
    }

    @Override // com.bytedance.lighten.a.i
    public void download(com.bytedance.lighten.a.r rVar) {
        this.mImpl.download(rVar);
    }
}
