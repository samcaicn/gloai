package com.facebook.fresco.animation.factory;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.a.d;
import com.facebook.common.internal.k;
import com.facebook.fresco.animation.bitmap.BitmapAnimationBackend;
import com.facebook.imagepipeline.a.a.e;
import com.facebook.imagepipeline.a.c.b;
import com.facebook.imagepipeline.b.f;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.g.c;
import com.facebook.imagepipeline.g.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: ExperimentalBitmapAnimationDrawableFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements com.facebook.imagepipeline.f.a {
    private final b a;
    private final ScheduledExecutorService b;
    private final ExecutorService c;
    private final com.facebook.common.time.b d;
    private final f e;
    private final h<d, c> f;
    private final k<Integer> g;
    private final k<Integer> h;

    public a(b bVar, ScheduledExecutorService scheduledExecutorService, ExecutorService executorService, com.facebook.common.time.b bVar2, f fVar, h<d, c> hVar, k<Integer> kVar, k<Integer> kVar2) {
        b bVar3 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) ZeusTransformUtils.wrapperContextForParams(scheduledExecutorService, ScheduledExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.time.b bVar4 = (com.facebook.common.time.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.facebook.common.time.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k<Integer> kVar3 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k<Integer> kVar4 = (k) ZeusTransformUtils.wrapperContextForParams(kVar2, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = bVar3;
        this.b = scheduledExecutorService2;
        this.c = executorService2;
        this.d = bVar4;
        this.e = fVar;
        this.f = hVar;
        this.g = kVar3;
        this.h = kVar4;
    }

    @Override // com.facebook.imagepipeline.f.a
    public boolean a(c cVar) {
        return ZeusTransformUtils.instanceOf(cVar, com.facebook.imagepipeline.g.a.class);
    }

    @Override // com.facebook.imagepipeline.f.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.facebook.fresco.animation.b.a b(c cVar) {
        com.facebook.imagepipeline.g.a aVar = (com.facebook.imagepipeline.g.a) ZeusTransformUtils.preCheckCast(cVar, com.facebook.imagepipeline.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return new com.facebook.fresco.animation.b.a(a(aVar), aVar.g().k, cVar.j());
    }

    private com.facebook.fresco.animation.a.a a(com.facebook.imagepipeline.g.a aVar) {
        com.facebook.fresco.animation.bitmap.b.d dVar;
        com.facebook.fresco.animation.bitmap.b.b bVar;
        e f = aVar.f();
        com.facebook.imagepipeline.a.a.a a = a(f);
        com.facebook.fresco.animation.bitmap.a b = b(f);
        com.facebook.fresco.animation.bitmap.c.b bVar2 = new com.facebook.fresco.animation.bitmap.c.b(b, a);
        int i = aVar.g().c;
        if (i <= 0) {
            i = ((Integer) ZeusTransformUtils.preCheckCast(this.h.get(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        if (i <= 0 || com.facebook.d.b.d(aVar.j())) {
            dVar = null;
            bVar = null;
        } else {
            com.facebook.fresco.animation.bitmap.b.d dVar2 = new com.facebook.fresco.animation.bitmap.b.d(i);
            bVar = a(bVar2, aVar.g().h);
            dVar = dVar2;
        }
        BitmapAnimationBackend bitmapAnimationBackend = new BitmapAnimationBackend(this.e, b, new com.facebook.fresco.animation.bitmap.c.a(a), bVar2, dVar, bVar);
        bitmapAnimationBackend.a(aVar.g().h);
        return com.facebook.fresco.animation.a.c.a(bitmapAnimationBackend, this.d, this.b);
    }

    private com.facebook.fresco.animation.bitmap.b.b a(com.facebook.fresco.animation.bitmap.b bVar, Bitmap.Config config) {
        return new com.facebook.fresco.animation.bitmap.b.c(this.e, (com.facebook.fresco.animation.bitmap.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.fresco.animation.bitmap.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), config, this.c);
    }

    private com.facebook.imagepipeline.a.a.a a(e eVar) {
        com.facebook.imagepipeline.a.a.c a = eVar.a();
        return this.a.a(eVar, new Rect(0, 0, a.a(), a.b()));
    }

    private com.facebook.fresco.animation.bitmap.a b(e eVar) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.g.get(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        if (intValue == 1) {
            return new com.facebook.fresco.animation.bitmap.a.a(c(eVar), true);
        }
        if (intValue == 2) {
            return new com.facebook.fresco.animation.bitmap.a.a(c(eVar), false);
        }
        if (intValue == 3) {
            return new com.facebook.fresco.animation.bitmap.a.b();
        }
        return new com.facebook.fresco.animation.bitmap.a.c();
    }

    private com.facebook.imagepipeline.a.c.c c(e eVar) {
        com.facebook.imagepipeline.a.c.c cVar = new com.facebook.imagepipeline.a.c.c(new C0125a(eVar.hashCode()), this.f);
        int d = eVar.d();
        if (d > 0) {
            for (int i = 0; i < d; i++) {
                if (eVar.b(i)) {
                    a(cVar, i, eVar.a(i));
                }
            }
        }
        return cVar;
    }

    private void a(com.facebook.imagepipeline.a.c.c cVar, int i, com.facebook.common.g.a<Bitmap> aVar) {
        com.facebook.common.g.a<c> aVar2 = null;
        try {
            aVar2 = com.facebook.common.g.a.a(new com.facebook.imagepipeline.g.d(aVar, g.a, 0));
            cVar.a(i, aVar2);
        } finally {
            com.facebook.common.g.a.c(aVar2);
        }
    }

    /* compiled from: ExperimentalBitmapAnimationDrawableFactory.java */
    /* renamed from: com.facebook.fresco.animation.factory.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0125a implements d {
        private final String a;

        public C0125a(int i) {
            this.a = "anim://" + i;
        }

        @Override // com.facebook.cache.a.d
        public String a() {
            return this.a;
        }

        public String toString() {
            return this.a;
        }

        @Override // com.facebook.cache.a.d
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0125a c0125a = (C0125a) ZeusTransformUtils.preCheckCast(obj, C0125a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = this.a;
            String str2 = c0125a.a;
            return str != null ? str.equals(str2) : str2 == null;
        }

        @Override // com.facebook.cache.a.d
        public int hashCode() {
            String str = this.a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }
    }
}
