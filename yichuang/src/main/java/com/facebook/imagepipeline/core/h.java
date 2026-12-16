package com.facebook.imagepipeline.core;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.c.p;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.k.b;
import com.facebook.imagepipeline.producers.aj;
import com.facebook.imagepipeline.producers.at;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* compiled from: ImagePipeline.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    private static final CancellationException a = new CancellationException("Prefetching is not enabled");
    private final AtomicLong b;
    private final HashMap<String, com.facebook.imagepipeline.c.e> c;
    private final com.facebook.common.internal.k<Boolean> d;
    private final l e;
    private com.facebook.imagepipeline.h.c f;

    public h(l lVar, com.facebook.common.internal.k<Boolean> kVar) {
        com.facebook.common.internal.k<Boolean> kVar2 = (com.facebook.common.internal.k) ZeusTransformUtils.wrapperContextForParams(kVar, com.facebook.common.internal.k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new AtomicLong();
        this.e = lVar;
        this.d = kVar2;
        this.c = lVar.q();
    }

    private String c() {
        return String.valueOf(this.b.getAndIncrement());
    }

    public com.facebook.common.internal.k<com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>> a(final com.facebook.imagepipeline.k.b bVar, final Object obj, final b.EnumC0128b enumC0128b) {
        return new com.facebook.common.internal.k<com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>>() { // from class: com.facebook.imagepipeline.core.h.1
            @Override // com.facebook.common.internal.k
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> get() {
                return h.this.b(bVar, obj, enumC0128b);
            }

            public String toString() {
                return com.facebook.common.internal.g.a(this).a(AppConstants.BUNDLE_URI, bVar.b()).toString();
            }
        };
    }

    public com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a(com.facebook.imagepipeline.k.b bVar, Object obj) {
        return b(bVar, obj, b.EnumC0128b.FULL_FETCH);
    }

    public com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> b(com.facebook.imagepipeline.k.b bVar, Object obj, b.EnumC0128b enumC0128b) {
        return a(bVar, obj, enumC0128b, null);
    }

    public com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a(com.facebook.imagepipeline.k.b bVar, Object obj, b.EnumC0128b enumC0128b, @Nullable com.facebook.imagepipeline.h.c cVar) {
        try {
            return a(this.e.m().c(bVar), bVar, enumC0128b, obj, (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (Exception e) {
            return com.facebook.b.d.a(e);
        }
    }

    public com.facebook.b.c<com.facebook.common.g.a<com.facebook.common.f.h>> b(com.facebook.imagepipeline.k.b bVar, Object obj) {
        return a(bVar, obj, (com.facebook.imagepipeline.h.c) null);
    }

    public com.facebook.b.c<com.facebook.common.g.a<com.facebook.common.f.h>> a(com.facebook.imagepipeline.k.b bVar, Object obj, @Nullable com.facebook.imagepipeline.h.c cVar) {
        com.facebook.imagepipeline.h.c cVar2 = (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(bVar.b());
        try {
            aj<com.facebook.common.g.a<com.facebook.common.f.h>> a2 = this.e.m().a(bVar);
            if (bVar.g() != null) {
                bVar = com.facebook.imagepipeline.k.c.a(bVar).a((com.facebook.imagepipeline.common.d) null).s();
            }
            return a(a2, bVar, b.EnumC0128b.FULL_FETCH, obj, cVar2);
        } catch (Exception e) {
            return com.facebook.b.d.a(e);
        }
    }

    public com.facebook.b.c<Void> c(com.facebook.imagepipeline.k.b bVar, Object obj) {
        aj<Void> d;
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.e.b().n().get(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            return com.facebook.b.d.a(a);
        }
        try {
            if (((Boolean) ZeusTransformUtils.preCheckCast(this.d.get(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                d = this.e.m().b(bVar);
            } else {
                d = this.e.m().d(bVar);
            }
            return a(d, bVar, b.EnumC0128b.FULL_FETCH, obj, Priority.MEDIUM);
        } catch (Exception e) {
            return com.facebook.b.d.a(e);
        }
    }

    public com.facebook.b.c<Void> d(com.facebook.imagepipeline.k.b bVar, Object obj) {
        return a(bVar, obj, Priority.MEDIUM);
    }

    public com.facebook.b.c<Void> a(com.facebook.imagepipeline.k.b bVar, Object obj, Priority priority) {
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.e.b().n().get(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            return com.facebook.b.d.a(a);
        }
        try {
            return a(this.e.m().b(bVar), bVar, b.EnumC0128b.FULL_FETCH, obj, priority);
        } catch (Exception e) {
            return com.facebook.b.d.a(e);
        }
    }

    public boolean a(Uri uri) {
        if (uri == null) {
            return false;
        }
        return a(com.facebook.imagepipeline.k.b.a(uri));
    }

    public p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> a() {
        return this.e.e();
    }

    public boolean a(com.facebook.imagepipeline.k.b bVar) {
        if (bVar == null) {
            return false;
        }
        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a2 = this.e.e().a((com.facebook.imagepipeline.c.o<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c>) this.e.b().c().a(bVar, null));
        try {
            return com.facebook.common.g.a.a((com.facebook.common.g.a<?>) a2);
        } finally {
            com.facebook.common.g.a.c(a2);
        }
    }

    public boolean b(Uri uri) {
        return a(uri, b.a.SMALL) || a(uri, b.a.DEFAULT) || a(uri, b.a.CUSTOM);
    }

    public boolean a(Uri uri, b.a aVar) {
        return b(com.facebook.imagepipeline.k.c.a(uri).a(aVar).s());
    }

    public boolean b(com.facebook.imagepipeline.k.b bVar) {
        com.facebook.cache.a.d c = this.e.b().c().c(bVar, null);
        int i = AnonymousClass2.a[bVar.a().ordinal()];
        if (i == 1) {
            return this.e.h().c(c);
        }
        if (i == 2) {
            return this.e.p().c(c);
        }
        if (i == 3 && !d()) {
            if (!TextUtils.isEmpty(bVar.o())) {
                com.facebook.imagepipeline.c.e eVar = (com.facebook.imagepipeline.c.e) ZeusTransformUtils.preCheckCast(this.c.get(bVar.o()), com.facebook.imagepipeline.c.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eVar != null) {
                    return eVar.c(c);
                }
                return false;
            }
            Iterator<com.facebook.imagepipeline.c.e> it = this.c.values().iterator();
            while (it.hasNext()) {
                if (((com.facebook.imagepipeline.c.e) ZeusTransformUtils.preCheckCast(it.next(), com.facebook.imagepipeline.c.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImagePipeline.java */
    /* renamed from: com.facebook.imagepipeline.core.h$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.a.values().length];
            a = iArr;
            try {
                iArr[b.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.a.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.a.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public com.facebook.b.c<Boolean> c(Uri uri) {
        return c(com.facebook.imagepipeline.k.b.a(uri));
    }

    public com.facebook.b.c<Boolean> c(com.facebook.imagepipeline.k.b bVar) {
        com.facebook.cache.a.d c = this.e.b().c().c(bVar, null);
        final com.facebook.b.h k = com.facebook.b.h.k();
        this.e.h().b(c).b(new a.f<Boolean, a.h<Boolean>>(this, c) { // from class: com.facebook.imagepipeline.core.h.5
            final /* synthetic */ com.facebook.cache.a.d a;
            final /* synthetic */ h b;

            {
                com.facebook.cache.a.d dVar = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(c, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = dVar;
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public a.h<Boolean> a(a.h<Boolean> hVar) throws Exception {
                if (hVar.c() || hVar.d() || !((Boolean) ZeusTransformUtils.preCheckCast(hVar.e(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                    return this.b.e.p().b(this.a);
                }
                return a.h.a(true);
            }
        }).b(new a.f<Boolean, a.h<Boolean>>(this, bVar, c) { // from class: com.facebook.imagepipeline.core.h.4
            final /* synthetic */ com.facebook.imagepipeline.k.b a;
            final /* synthetic */ com.facebook.cache.a.d b;
            final /* synthetic */ h c;

            {
                com.facebook.cache.a.d dVar = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(c, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c = this;
                this.b = dVar;
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public a.h<Boolean> a(a.h<Boolean> hVar) throws Exception {
                com.facebook.imagepipeline.c.e eVar;
                if (hVar.c() || hVar.d() || !((Boolean) ZeusTransformUtils.preCheckCast(hVar.e(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                    if (!this.c.d() && (eVar = (com.facebook.imagepipeline.c.e) ZeusTransformUtils.preCheckCast(this.c.c.get(this.a.o()), com.facebook.imagepipeline.c.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                        return eVar.b(this.b);
                    }
                    return a.h.a(false);
                }
                return a.h.a(true);
            }
        }).a(new a.f<Boolean, Void>() { // from class: com.facebook.imagepipeline.core.h.3
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(a.h<Boolean> hVar) throws Exception {
                k.setResult(Boolean.valueOf((hVar.c() || hVar.d() || !((Boolean) ZeusTransformUtils.preCheckCast(hVar.e(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) ? false : true));
                return null;
            }
        });
        return k;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <T> com.facebook.b.c<com.facebook.common.g.a<T>> a(com.facebook.imagepipeline.producers.aj<com.facebook.common.g.a<T>> r11, com.facebook.imagepipeline.k.b r12, com.facebook.imagepipeline.k.b.EnumC0128b r13, java.lang.Object r14, @javax.annotation.Nullable com.facebook.imagepipeline.h.c r15) {
        /*
            r10 = this;
            java.lang.Class<com.facebook.imagepipeline.producers.aj> r0 = com.facebook.imagepipeline.producers.aj.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r0, r1)
            com.facebook.imagepipeline.producers.aj r11 = (com.facebook.imagepipeline.producers.aj) r11
            java.lang.Class<com.facebook.imagepipeline.h.c> r0 = com.facebook.imagepipeline.h.c.class
            java.lang.Object r15 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r15, r0, r1)
            com.facebook.imagepipeline.h.c r15 = (com.facebook.imagepipeline.h.c) r15
            boolean r0 = com.facebook.imagepipeline.l.b.b()
            if (r0 == 0) goto L1d
            java.lang.String r0 = "ImagePipeline#submitFetchRequest"
            com.facebook.imagepipeline.l.b.a(r0)
        L1d:
            com.facebook.imagepipeline.h.c r15 = r10.a(r12, r15)
            com.facebook.imagepipeline.k.b$b r0 = r12.n()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            com.facebook.imagepipeline.k.b$b r6 = com.facebook.imagepipeline.k.b.EnumC0128b.a(r0, r13)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            com.facebook.imagepipeline.producers.at r13 = new com.facebook.imagepipeline.producers.at     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            java.lang.String r3 = r10.c()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            r7 = 0
            boolean r0 = r12.k()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            if (r0 != 0) goto L44
            android.net.Uri r0 = r12.b()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            boolean r0 = com.facebook.common.j.f.b(r0)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            if (r0 != 0) goto L41
            goto L44
        L41:
            r0 = 0
            r8 = 0
            goto L46
        L44:
            r0 = 1
            r8 = 1
        L46:
            com.facebook.imagepipeline.common.Priority r9 = r12.m()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            r1 = r13
            r2 = r12
            r4 = r15
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            com.facebook.b.c r11 = com.facebook.imagepipeline.d.d.a(r11, r13, r15)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            boolean r12 = com.facebook.imagepipeline.l.b.b()
            if (r12 == 0) goto L5e
            com.facebook.imagepipeline.l.b.a()
        L5e:
            return r11
        L5f:
            r11 = move-exception
            goto L70
        L61:
            r11 = move-exception
            com.facebook.b.c r11 = com.facebook.b.d.a(r11)     // Catch: java.lang.Throwable -> L5f
            boolean r12 = com.facebook.imagepipeline.l.b.b()
            if (r12 == 0) goto L6f
            com.facebook.imagepipeline.l.b.a()
        L6f:
            return r11
        L70:
            boolean r12 = com.facebook.imagepipeline.l.b.b()
            if (r12 == 0) goto L79
            com.facebook.imagepipeline.l.b.a()
        L79:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.core.h.a(com.facebook.imagepipeline.producers.aj, com.facebook.imagepipeline.k.b, com.facebook.imagepipeline.k.b$b, java.lang.Object, com.facebook.imagepipeline.h.c):com.facebook.b.c");
    }

    private com.facebook.b.c<Void> a(aj<Void> ajVar, com.facebook.imagepipeline.k.b bVar, b.EnumC0128b enumC0128b, Object obj, Priority priority) {
        aj ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.h.c a2 = a(bVar, (com.facebook.imagepipeline.h.c) null);
        try {
            return com.facebook.imagepipeline.d.e.a(ajVar2, new at(bVar, c(), a2, obj, b.EnumC0128b.a(bVar.n(), enumC0128b), true, false, priority), a2);
        } catch (Exception e) {
            return com.facebook.b.d.a(e);
        }
    }

    private com.facebook.imagepipeline.h.c a(com.facebook.imagepipeline.k.b bVar, @Nullable com.facebook.imagepipeline.h.c cVar) {
        com.facebook.imagepipeline.h.c cVar2 = (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.f == null) {
            this.f = new com.facebook.imagepipeline.h.b(this.e.b().u());
        }
        if (cVar2 == null) {
            if (bVar.v() == null) {
                return this.f;
            }
            return new com.facebook.imagepipeline.h.b(this.f, bVar.v());
        }
        if (bVar.v() == null) {
            return new com.facebook.imagepipeline.h.b(this.f, cVar2);
        }
        return new com.facebook.imagepipeline.h.b(this.f, cVar2, bVar.v());
    }

    public com.facebook.imagepipeline.c.f b() {
        return this.e.b().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        HashMap<String, com.facebook.imagepipeline.c.e> hashMap = this.c;
        return hashMap == null || hashMap.isEmpty();
    }
}
