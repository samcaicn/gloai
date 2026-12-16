package com.bytedance.lighten.loader;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Callable;
import javax.annotation.Nullable;

/* compiled from: BitmapCacheManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private com.facebook.imagepipeline.c.h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> a;
    private j b;
    private int c;

    private a() {
        this.c = x.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.lighten.a.h.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        c();
        d();
    }

    public void a(final String str, com.facebook.imagepipeline.g.a aVar) {
        final com.facebook.common.g.a<Bitmap> b;
        if (TextUtils.isEmpty(str) || aVar == null || aVar.f() == null || (b = aVar.f().b()) == null || !b.d()) {
            return;
        }
        a.h.call(new Callable<Object>() { // from class: com.bytedance.lighten.loader.a.1
            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                if (!b.d()) {
                    return null;
                }
                com.facebook.common.g.a<Bitmap> a = com.facebook.imagepipeline.core.l.a().k().a((Bitmap) ZeusTransformUtils.preCheckCast(b.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                com.facebook.common.g.a a2 = com.facebook.common.g.a.a(new com.facebook.imagepipeline.g.d(a, com.facebook.imagepipeline.g.g.a, 0));
                com.facebook.common.g.a a3 = a.this.a.a((com.facebook.imagepipeline.c.h) new com.facebook.cache.a.i(str), a2);
                com.facebook.common.g.a.c(a);
                com.facebook.common.g.a.c(a3);
                com.facebook.common.g.a.c(a2);
                return null;
            }
        }, this.b);
    }

    public com.facebook.common.g.a<Bitmap> a(String str) {
        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a = this.a.a((com.facebook.imagepipeline.c.h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c>) new com.facebook.cache.a.i(str));
        if (a != null) {
            return a(a);
        }
        return null;
    }

    public void a() {
        com.facebook.imagepipeline.c.h<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> hVar = this.a;
        if (hVar != null) {
            try {
                hVar.a();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static a b() {
        return C0080a.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BitmapCacheManager.java */
    /* renamed from: com.bytedance.lighten.loader.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class C0080a {
        private static final a a = new a();
    }

    private void c() {
        this.a = new com.facebook.imagepipeline.c.h<>(new com.facebook.imagepipeline.c.w<com.facebook.imagepipeline.g.c>() { // from class: com.bytedance.lighten.loader.a.2
            @Override // com.facebook.imagepipeline.c.w
            public /* synthetic */ int a(com.facebook.imagepipeline.g.c cVar) {
                return a2((com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(cVar, com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(com.facebook.imagepipeline.g.c cVar) {
                return cVar.d();
            }
        }, new com.facebook.imagepipeline.c.d(), new com.facebook.imagepipeline.c.i((ActivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.lighten.a.h.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("activity"), ActivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.lighten.loader.a.3
            @Override // com.facebook.imagepipeline.c.i, com.facebook.common.internal.k
            /* renamed from: a */
            public com.facebook.imagepipeline.c.q get() {
                return new com.facebook.imagepipeline.c.q(a.this.c, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
            }
        });
    }

    private void d() {
        this.b = new j(com.ss.android.ugc.aweme.a.f.a(com.ss.android.ugc.aweme.a.h.a(com.ss.android.ugc.aweme.a.k.e).a("bitmap-cache").a()), 10);
    }

    private com.facebook.common.g.a<Bitmap> a(@Nullable com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        com.facebook.imagepipeline.g.d dVar;
        try {
            if (com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar) && ZeusTransformUtils.instanceOf(aVar.a(), com.facebook.imagepipeline.g.d.class) && (dVar = (com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                return dVar.g();
            }
            return null;
        } finally {
            com.facebook.common.g.a.c(aVar);
        }
    }
}
