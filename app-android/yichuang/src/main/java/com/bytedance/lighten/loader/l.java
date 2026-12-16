package com.bytedance.lighten.loader;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: FrescoCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class l implements com.bytedance.lighten.a.c {
    @Override // com.bytedance.lighten.a.c
    public File a(Uri uri) {
        File c;
        com.facebook.cache.a.d c2 = com.facebook.imagepipeline.c.j.a().c(com.facebook.imagepipeline.k.b.a(uri), null);
        com.facebook.a.a a = com.facebook.drawee.backends.pipeline.c.b().i().a(c2);
        if (a == null) {
            a = com.facebook.drawee.backends.pipeline.c.b().n().a(c2);
        }
        if (ZeusTransformUtils.instanceOf(a, com.facebook.a.b.class) && (c = ((com.facebook.a.b) ZeusTransformUtils.preCheckCast(a, com.facebook.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c()) != null && c.exists()) {
            return c;
        }
        return null;
    }

    @Override // com.bytedance.lighten.a.c
    public boolean b(Uri uri) {
        com.facebook.cache.a.d c = com.facebook.imagepipeline.c.j.a().c(com.facebook.imagepipeline.k.b.a(uri), null);
        return com.facebook.imagepipeline.core.l.a().i().d(c) || com.facebook.imagepipeline.core.l.a().n().d(c);
    }
}
