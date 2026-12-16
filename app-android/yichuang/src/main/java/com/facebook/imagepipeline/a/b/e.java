package com.facebook.imagepipeline.a.b;

import android.graphics.Bitmap;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.f.h;
import com.facebook.imagepipeline.a.c.d;
import com.facebook.imagepipeline.g.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AnimatedImageFactoryImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements d {
    static c a = a("com.facebook.animated.gif.GifImage");
    static c b = a("com.facebook.animated.webp.WebPImage");
    static c c = a("com.bytedance.fresco.animatedheif.HeifImage");
    private final com.facebook.imagepipeline.a.c.b d;
    private final com.facebook.imagepipeline.b.f e;

    private static c a(String str) {
        try {
            return (c) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName(str, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).newInstance(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable unused) {
            return null;
        }
    }

    public e(com.facebook.imagepipeline.a.c.b bVar, com.facebook.imagepipeline.b.f fVar) {
        this.d = (com.facebook.imagepipeline.a.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.imagepipeline.a.c.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = fVar;
    }

    @Override // com.facebook.imagepipeline.a.b.d
    public com.facebook.imagepipeline.g.c a(com.facebook.imagepipeline.g.e eVar, com.facebook.imagepipeline.common.b bVar, Bitmap.Config config) {
        com.facebook.imagepipeline.a.a.c b2;
        if (a == null) {
            throw new UnsupportedOperationException("To encode animated gif please add the dependency to the animated-gif module");
        }
        com.facebook.common.g.a<h> c2 = eVar.c();
        com.facebook.common.internal.h.a(c2);
        try {
            h hVar = (h) ZeusTransformUtils.preCheckCast(c2.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (hVar.c() != null) {
                b2 = a.b(hVar.c());
            } else {
                b2 = a.b(hVar.b(), hVar.a());
            }
            return a(bVar, b2, config, eVar.k());
        } finally {
            com.facebook.common.g.a.c(c2);
        }
    }

    @Override // com.facebook.imagepipeline.a.b.d
    public com.facebook.imagepipeline.g.c b(com.facebook.imagepipeline.g.e eVar, com.facebook.imagepipeline.common.b bVar, Bitmap.Config config) {
        com.facebook.imagepipeline.a.a.c b2;
        if (b == null) {
            throw new UnsupportedOperationException("To encode animated webp please add the dependency to the animated-webp module");
        }
        com.facebook.common.g.a<h> c2 = eVar.c();
        com.facebook.common.internal.h.a(c2);
        try {
            h hVar = (h) ZeusTransformUtils.preCheckCast(c2.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (hVar.c() != null) {
                b2 = b.b(hVar.c());
            } else {
                b2 = b.b(hVar.b(), hVar.a());
            }
            return a(bVar, b2, config, eVar.k());
        } finally {
            com.facebook.common.g.a.c(c2);
        }
    }

    @Override // com.facebook.imagepipeline.a.b.d
    public com.facebook.imagepipeline.g.c c(com.facebook.imagepipeline.g.e eVar, com.facebook.imagepipeline.common.b bVar, Bitmap.Config config) {
        com.facebook.imagepipeline.a.a.c b2;
        if (c == null) {
            throw new UnsupportedOperationException("To encode animated heif please add the dependency to the animated-heif module");
        }
        com.facebook.common.g.a<h> c2 = eVar.c();
        com.facebook.common.internal.h.a(c2);
        try {
            h hVar = (h) ZeusTransformUtils.preCheckCast(c2.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (hVar.c() != null) {
                b2 = c.b(hVar.c());
            } else {
                b2 = c.b(hVar.b(), hVar.a());
            }
            return a(bVar, b2, config, eVar.k());
        } finally {
            com.facebook.common.g.a.c(c2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.List, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.facebook.imagepipeline.a.a.f] */
    private com.facebook.imagepipeline.g.c a(com.facebook.imagepipeline.common.b bVar, com.facebook.imagepipeline.a.a.c cVar, Bitmap.Config config, com.facebook.d.c cVar2) {
        ?? r2;
        com.facebook.imagepipeline.a.a.c cVar3 = (com.facebook.imagepipeline.a.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.a.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.g.a<Bitmap> aVar = null;
        try {
            int c2 = bVar.d ? cVar3.c() - 1 : 0;
            if (bVar.f) {
                com.facebook.imagepipeline.g.d dVar = new com.facebook.imagepipeline.g.d(a(cVar3, bVar.h, c2), g.a, 0);
                com.facebook.common.g.a.c(null);
                com.facebook.common.g.a.a((Iterable<? extends com.facebook.common.g.a<?>>) null);
                return dVar;
            }
            r2 = bVar.e;
            try {
                if (r2 != 0) {
                    List<com.facebook.common.g.a<Bitmap>> a2 = a(cVar3, bVar.h);
                    int size = a2.size();
                    r2 = a2;
                    if (size > c2) {
                        aVar = com.facebook.common.g.a.b((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(a2.get(c2), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        r2 = a2;
                    }
                } else if (bVar.c > 0) {
                    List<com.facebook.common.g.a<Bitmap>> b2 = b(cVar3, bVar.h, bVar.c);
                    int size2 = b2.size();
                    r2 = b2;
                    if (size2 > c2) {
                        aVar = com.facebook.common.g.a.b((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(b2.get(c2), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        r2 = b2;
                    }
                } else {
                    r2 = 0;
                }
                if (bVar.b && aVar == null) {
                    aVar = a(cVar3, bVar.h, c2);
                }
                com.facebook.imagepipeline.g.a aVar2 = new com.facebook.imagepipeline.g.a(com.facebook.imagepipeline.a.a.e.b(cVar3).a(aVar).a(c2).a(r2).e(), bVar, cVar2);
                com.facebook.common.g.a.c(aVar);
                com.facebook.common.g.a.a((Iterable<? extends com.facebook.common.g.a<?>>) r2);
                return aVar2;
            } catch (Throwable th) {
                th = th;
                com.facebook.common.g.a.c(aVar);
                com.facebook.common.g.a.a((Iterable<? extends com.facebook.common.g.a<?>>) r2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r2 = 0;
        }
    }

    private com.facebook.common.g.a<Bitmap> a(com.facebook.imagepipeline.a.a.c cVar, Bitmap.Config config, int i) {
        com.facebook.imagepipeline.a.a.c cVar2 = (com.facebook.imagepipeline.a.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.a.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.g.a<Bitmap> a2 = a(cVar2.a(), cVar2.b(), config);
        new com.facebook.imagepipeline.a.c.d(this.d.a(com.facebook.imagepipeline.a.a.e.a(cVar2), null), new d.a() { // from class: com.facebook.imagepipeline.a.b.e.1
            @Override // com.facebook.imagepipeline.a.c.d.a
            public com.facebook.common.g.a<Bitmap> a(int i2) {
                return null;
            }

            @Override // com.facebook.imagepipeline.a.c.d.a
            public void a(int i2, Bitmap bitmap) {
            }
        }).a(i, (Bitmap) ZeusTransformUtils.preCheckCast(a2.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return a2;
    }

    private List<com.facebook.common.g.a<Bitmap>> a(com.facebook.imagepipeline.a.a.c cVar, Bitmap.Config config) {
        com.facebook.imagepipeline.a.a.a a2 = this.d.a(com.facebook.imagepipeline.a.a.e.a((com.facebook.imagepipeline.a.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.a.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), null);
        ArrayList arrayList = new ArrayList(a2.a());
        com.facebook.imagepipeline.a.c.d dVar = new com.facebook.imagepipeline.a.c.d(a2, new d.a(this, arrayList) { // from class: com.facebook.imagepipeline.a.b.e.2
            final /* synthetic */ List a;
            final /* synthetic */ e b;

            @Override // com.facebook.imagepipeline.a.c.d.a
            public void a(int i, Bitmap bitmap) {
            }

            {
                List list = (List) ZeusTransformUtils.wrapperContextForParams(arrayList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = list;
            }

            @Override // com.facebook.imagepipeline.a.c.d.a
            public com.facebook.common.g.a<Bitmap> a(int i) {
                return com.facebook.common.g.a.b((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(this.a.get(i), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
        for (int i = 0; i < a2.a(); i++) {
            com.facebook.common.g.a<Bitmap> a3 = a(a2.c(), a2.d(), config);
            dVar.a(i, (Bitmap) ZeusTransformUtils.preCheckCast(a3.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            arrayList.add(a3);
        }
        return arrayList;
    }

    private List<com.facebook.common.g.a<Bitmap>> b(com.facebook.imagepipeline.a.a.c cVar, Bitmap.Config config, int i) {
        com.facebook.imagepipeline.a.a.a a2 = this.d.a(com.facebook.imagepipeline.a.a.e.a((com.facebook.imagepipeline.a.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.a.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), null);
        int a3 = a2.a();
        if (i > a3) {
            i = a3;
        }
        if (ZeusTransformUtils.instanceOf(a2, com.facebook.imagepipeline.a.c.a.class)) {
            ((com.facebook.imagepipeline.a.c.a) ZeusTransformUtils.preCheckCast(a2, com.facebook.imagepipeline.a.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(1);
        }
        ArrayList arrayList = new ArrayList(i);
        com.facebook.imagepipeline.a.c.d dVar = new com.facebook.imagepipeline.a.c.d(a2, new d.a(this, arrayList) { // from class: com.facebook.imagepipeline.a.b.e.3
            final /* synthetic */ List a;
            final /* synthetic */ e b;

            @Override // com.facebook.imagepipeline.a.c.d.a
            public void a(int i2, Bitmap bitmap) {
            }

            {
                List list = (List) ZeusTransformUtils.wrapperContextForParams(arrayList, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = list;
            }

            @Override // com.facebook.imagepipeline.a.c.d.a
            public com.facebook.common.g.a<Bitmap> a(int i2) {
                return com.facebook.common.g.a.b((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(this.a.get(i2), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
        for (int i2 = 0; i2 < i; i2++) {
            com.facebook.common.g.a<Bitmap> a4 = a(a2.c(), a2.d(), config);
            try {
                dVar.a(i2, (Bitmap) ZeusTransformUtils.preCheckCast(a4.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                arrayList.add(a4);
            } catch (IllegalStateException e) {
                com.facebook.common.d.a.a("AnimatedImageFactoryImp", e, "preview decode failed", new Object[0]);
            }
        }
        return arrayList;
    }

    private com.facebook.common.g.a<Bitmap> a(int i, int i2, Bitmap.Config config) {
        com.facebook.common.g.a<Bitmap> a2 = this.e.a(i, i2, config);
        ((Bitmap) ZeusTransformUtils.preCheckCast(a2.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).eraseColor(0);
        if (Build.VERSION.SDK_INT >= 12) {
            ((Bitmap) ZeusTransformUtils.preCheckCast(a2.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setHasAlpha(true);
        }
        return a2;
    }
}
