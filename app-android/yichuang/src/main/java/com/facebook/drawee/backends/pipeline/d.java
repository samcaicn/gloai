package com.facebook.drawee.backends.pipeline;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.facebook.common.internal.k;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.drawee.d.q;
import com.facebook.imagepipeline.c.p;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.Nullable;

/* compiled from: PipelineDraweeController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends com.facebook.drawee.b.a<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>, com.facebook.imagepipeline.g.f> {
    private static final Class<?> a = d.class;
    private final Resources b;
    private final com.facebook.imagepipeline.f.a c;

    @Nullable
    private final com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> d;

    @Nullable
    private final p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> e;
    private com.facebook.cache.a.d f;
    private k<com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>> g;
    private boolean h;

    @Nullable
    private com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> i;

    @Nullable
    private com.facebook.drawee.backends.pipeline.info.g j;

    @Nullable
    private Set<com.facebook.imagepipeline.h.c> k;

    @Nullable
    private com.facebook.drawee.backends.pipeline.info.b l;
    private com.facebook.drawee.backends.pipeline.a.a m;

    @Override // com.facebook.drawee.b.a
    public /* synthetic */ void a(@Nullable com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        d2((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(aVar, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.drawee.b.a
    public /* synthetic */ void a(String str, com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        a2(str, (com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(aVar, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.drawee.b.a
    public /* synthetic */ int b(@Nullable com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        return c2((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(aVar, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.drawee.b.a
    public /* synthetic */ com.facebook.imagepipeline.g.f c(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        return b2((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(aVar, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.drawee.b.a
    public /* synthetic */ Drawable d(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        return a2((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(aVar, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(android.content.res.Resources r3, com.facebook.drawee.a.a r4, com.facebook.imagepipeline.f.a r5, java.util.concurrent.Executor r6, @javax.annotation.Nullable com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> r7, @javax.annotation.Nullable com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> r8) {
        /*
            r2 = this;
            java.lang.Class<com.facebook.imagepipeline.f.a> r0 = com.facebook.imagepipeline.f.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.facebook.imagepipeline.f.a r5 = (com.facebook.imagepipeline.f.a) r5
            java.lang.Class<java.util.concurrent.Executor> r0 = java.util.concurrent.Executor.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.concurrent.Executor r6 = (java.util.concurrent.Executor) r6
            java.lang.Class<com.facebook.imagepipeline.c.p> r0 = com.facebook.imagepipeline.c.p.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            com.facebook.imagepipeline.c.p r7 = (com.facebook.imagepipeline.c.p) r7
            r0 = 0
            r2.<init>(r4, r6, r0, r0)
            r2.b = r3
            com.facebook.drawee.backends.pipeline.a r4 = new com.facebook.drawee.backends.pipeline.a
            r4.<init>(r3, r5)
            r2.c = r4
            r2.d = r8
            r2.e = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.backends.pipeline.d.<init>(android.content.res.Resources, com.facebook.drawee.a.a, com.facebook.imagepipeline.f.a, java.util.concurrent.Executor, com.facebook.imagepipeline.c.p, com.facebook.common.internal.d):void");
    }

    public void a(k<com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>> kVar, String str, com.facebook.cache.a.d dVar, Object obj, @Nullable com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> dVar2, @Nullable com.facebook.drawee.backends.pipeline.info.b bVar, com.facebook.imagepipeline.k.b bVar2) {
        k<com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>> kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.cache.a.d dVar3 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.drawee.backends.pipeline.info.b bVar3 = (com.facebook.drawee.backends.pipeline.info.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.drawee.backends.pipeline.info.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("PipelineDraweeController#initialize");
        }
        super.a(str, obj, bVar2);
        a(kVar2);
        this.f = dVar3;
        a(dVar2);
        a();
        a((com.facebook.imagepipeline.g.c) null);
        a(bVar3);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    public synchronized void a(@Nullable com.facebook.drawee.backends.pipeline.info.f fVar) {
        com.facebook.drawee.backends.pipeline.info.f fVar2 = (com.facebook.drawee.backends.pipeline.info.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.drawee.backends.pipeline.info.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.drawee.backends.pipeline.info.g gVar = this.j;
        if (gVar != null) {
            gVar.c();
        }
        if (fVar2 != null) {
            if (this.j == null) {
                this.j = new com.facebook.drawee.backends.pipeline.info.g(AwakeTimeSinceBootClock.get(), this);
            }
            this.j.a(fVar2);
            this.j.a(true);
        }
    }

    public void a(boolean z) {
        this.h = z;
    }

    public void a(@Nullable com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> dVar) {
        this.i = dVar;
    }

    public synchronized void a(com.facebook.imagepipeline.h.c cVar) {
        com.facebook.imagepipeline.h.c cVar2 = (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.k == null) {
            this.k = new HashSet();
        }
        this.k.add(cVar2);
    }

    public synchronized void b(com.facebook.imagepipeline.h.c cVar) {
        com.facebook.imagepipeline.h.c cVar2 = (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set<com.facebook.imagepipeline.h.c> set = this.k;
        if (set == null) {
            return;
        }
        set.remove(cVar2);
    }

    public synchronized void a(com.facebook.drawee.backends.pipeline.info.b bVar) {
        com.facebook.drawee.backends.pipeline.info.b bVar2 = (com.facebook.drawee.backends.pipeline.info.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.drawee.backends.pipeline.info.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(this.l, com.facebook.drawee.backends.pipeline.info.a.class)) {
            ((com.facebook.drawee.backends.pipeline.info.a) ZeusTransformUtils.preCheckCast(this.l, com.facebook.drawee.backends.pipeline.info.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(bVar2);
        } else {
            com.facebook.drawee.backends.pipeline.info.b bVar3 = this.l;
            if (bVar3 != null) {
                this.l = new com.facebook.drawee.backends.pipeline.info.a(bVar3, bVar2);
            } else {
                this.l = bVar2;
            }
        }
    }

    public synchronized void b(com.facebook.drawee.backends.pipeline.info.b bVar) {
        com.facebook.drawee.backends.pipeline.info.b bVar2 = (com.facebook.drawee.backends.pipeline.info.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.drawee.backends.pipeline.info.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(this.l, com.facebook.drawee.backends.pipeline.info.a.class)) {
            ((com.facebook.drawee.backends.pipeline.info.a) ZeusTransformUtils.preCheckCast(this.l, com.facebook.drawee.backends.pipeline.info.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(bVar2);
        } else {
            com.facebook.drawee.backends.pipeline.info.b bVar3 = this.l;
            if (bVar3 != null) {
                this.l = new com.facebook.drawee.backends.pipeline.info.a(bVar3, bVar2);
            } else {
                this.l = bVar2;
            }
        }
    }

    public void a() {
        synchronized (this) {
            this.l = null;
        }
    }

    private void a(k<com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>> kVar) {
        this.g = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a((com.facebook.imagepipeline.g.c) null);
    }

    public Resources getResources() {
        return this.b;
    }

    @Nullable
    public synchronized com.facebook.imagepipeline.h.c b() {
        com.facebook.drawee.backends.pipeline.info.c cVar = this.l != null ? new com.facebook.drawee.backends.pipeline.info.c(g(), this.l) : null;
        Set<com.facebook.imagepipeline.h.c> set = this.k;
        if (set == null) {
            return cVar;
        }
        com.facebook.imagepipeline.h.b bVar = new com.facebook.imagepipeline.h.b(set);
        if (cVar != null) {
            bVar.a(cVar);
        }
        return bVar;
    }

    @Override // com.facebook.drawee.b.a
    public com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> c() {
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("PipelineDraweeController#getDataSource");
        }
        if (com.facebook.common.d.a.a(2)) {
            com.facebook.common.d.a.a(a, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(this)));
        }
        com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar = (com.facebook.b.c) ZeusTransformUtils.preCheckCast(this.g.get(), com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return cVar;
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public Drawable a2(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("PipelineDraweeController#createDrawable");
            }
            h.b(com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar));
            com.facebook.imagepipeline.g.c cVar = (com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a(cVar);
            Drawable a2 = a(this.i, cVar);
            if (a2 != null) {
                return a2;
            }
            Drawable a3 = a(this.d, cVar);
            if (a3 != null) {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
                return a3;
            }
            Drawable b = this.c.b(cVar);
            if (b != null) {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
                return b;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + cVar);
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    private Drawable a(@Nullable com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> dVar, com.facebook.imagepipeline.g.c cVar) {
        Drawable b;
        if (dVar == null) {
            return null;
        }
        Iterator<com.facebook.imagepipeline.f.a> it = dVar.iterator();
        while (it.hasNext()) {
            com.facebook.imagepipeline.f.a aVar = (com.facebook.imagepipeline.f.a) ZeusTransformUtils.preCheckCast(it.next(), com.facebook.imagepipeline.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar.a(cVar) && (b = aVar.b(cVar)) != null) {
                return b;
            }
        }
        return null;
    }

    @Override // com.facebook.drawee.b.a, com.facebook.drawee.g.a
    public void a(@Nullable com.facebook.drawee.g.b bVar) {
        super.a((com.facebook.drawee.g.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.drawee.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a((com.facebook.imagepipeline.g.c) null);
    }

    private void a(@Nullable com.facebook.imagepipeline.g.c cVar) {
        com.facebook.drawee.d.p a2;
        if (this.h) {
            if (l() == null) {
                com.facebook.drawee.c.a aVar = new com.facebook.drawee.c.a();
                com.facebook.drawee.c.a.a aVar2 = new com.facebook.drawee.c.a.a(aVar);
                this.m = new com.facebook.drawee.backends.pipeline.a.a();
                a((com.facebook.drawee.b.e) aVar2);
                b((Drawable) aVar);
            }
            if (this.l == null) {
                a(this.m);
            }
            if (ZeusTransformUtils.instanceOf(l(), com.facebook.drawee.c.a.class)) {
                com.facebook.drawee.c.a aVar3 = (com.facebook.drawee.c.a) ZeusTransformUtils.preCheckCast(l(), com.facebook.drawee.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                aVar3.a(g());
                com.facebook.drawee.g.b k = k();
                q.b bVar = null;
                if (k != null && (a2 = q.a(k.a())) != null) {
                    bVar = a2.b();
                }
                aVar3.a(bVar);
                aVar3.b(this.m.a());
                if (cVar != null) {
                    aVar3.a(cVar.a(), cVar.b());
                    aVar3.a(cVar.d());
                } else {
                    aVar3.a();
                }
            }
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    public com.facebook.imagepipeline.g.f b2(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        h.b(com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar));
        return (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: c, reason: avoid collision after fix types in other method */
    public int c2(@Nullable com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        if (aVar != null) {
            return aVar.e();
        }
        return 0;
    }

    /* renamed from: d, reason: avoid collision after fix types in other method */
    public void d2(@Nullable com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        com.facebook.common.g.a.c(aVar);
    }

    @Override // com.facebook.drawee.b.a
    public void a(@Nullable Drawable drawable) {
        if (ZeusTransformUtils.instanceOf(drawable, com.facebook.c.a.a.class)) {
            ((com.facebook.c.a.a) ZeusTransformUtils.preCheckCast(drawable, com.facebook.c.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
    }

    @Override // com.facebook.drawee.b.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public com.facebook.common.g.a<com.facebook.imagepipeline.g.c> e() {
        com.facebook.cache.a.d dVar;
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("PipelineDraweeController#getCachedImage");
        }
        try {
            p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar = this.e;
            if (pVar != null && (dVar = this.f) != null) {
                com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a2 = pVar.a((p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c>) dVar);
                if (a2 != null && !((com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(a2.a(), com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h().c()) {
                    a2.close();
                    return null;
                }
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
                return a2;
            }
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            return null;
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(String str, com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        super.a(str, (String) aVar);
        synchronized (this) {
            com.facebook.drawee.backends.pipeline.info.b bVar = this.l;
            if (bVar != null) {
                bVar.a(str, 5, true);
            }
        }
    }

    @Override // com.facebook.drawee.b.a
    public String toString() {
        return com.facebook.common.internal.g.a(this).a("super", super.toString()).a("dataSourceSupplier", this.g).toString();
    }
}
