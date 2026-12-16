package com.bytedance.lighten.loader;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.lighten.a.e;
import com.facebook.drawee.d.q;
import com.facebook.drawee.e.e;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.k.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FrescoImageLoaderImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p implements com.bytedance.lighten.a.i {
    private com.bytedance.lighten.a.c a;
    private ExecutorService b = com.ss.android.ugc.aweme.a.f.a(com.ss.android.ugc.aweme.a.h.a(com.ss.android.ugc.aweme.a.k.f).a("fresco-loader-io").a(2).a());

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(com.bytedance.lighten.a.c cVar) {
        this.a = (com.bytedance.lighten.a.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.lighten.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.lighten.a.i
    public void display(com.bytedance.lighten.a.r rVar) {
        if (ZeusTransformUtils.instanceOf(rVar.w(), SmartCircleImageView.class)) {
            ((SmartCircleImageView) ZeusTransformUtils.preCheckCast(rVar.w(), SmartCircleImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(rVar);
        } else if (ZeusTransformUtils.instanceOf(rVar.w(), SmartImageView.class)) {
            ((SmartImageView) ZeusTransformUtils.preCheckCast(rVar.w(), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(rVar);
        } else {
            if (rVar.x() != null) {
                k.a(rVar.x(), rVar);
                return;
            }
            throw new IllegalArgumentException("Lighten:needs SmartImageView or ImageView to display, use with(view)");
        }
    }

    @Override // com.bytedance.lighten.a.i
    public void loadBitmap(com.bytedance.lighten.a.r rVar) {
        Log.d("Lighten:", "loadBitmap");
        if (rVar.J() == null || rVar.J().b()) {
            a(com.facebook.imagepipeline.core.l.a().j().a(a(rVar, rVar.a()), (Object) null), rVar);
            return;
        }
        com.facebook.imagepipeline.k.b[] a = a(rVar);
        if (a.length == 0) {
            Log.d("Lighten:", "loadBitmap, url is empty");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (com.facebook.imagepipeline.k.b bVar : a) {
            if (bVar != null) {
                arrayList.add(com.facebook.drawee.backends.pipeline.c.c().a(bVar, (Object) null, b.EnumC0128b.FULL_FETCH));
            }
        }
        if (arrayList.isEmpty()) {
            Log.d("Lighten:", "loadBitmap, suppliers is empty");
        } else {
            a(com.facebook.b.f.a(arrayList).get(), rVar);
        }
    }

    @Override // com.bytedance.lighten.a.i
    public void download(com.bytedance.lighten.a.r rVar) {
        Uri parse;
        List<String> i = i(rVar);
        if (i.isEmpty()) {
            parse = rVar.a();
        } else {
            parse = Uri.parse((String) ZeusTransformUtils.preCheckCast(i.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        com.bytedance.lighten.a.c.j z = rVar.z();
        if (this.a.b(parse)) {
            if (z != null) {
                b(rVar).execute(new Runnable(this, parse, z) { // from class: com.bytedance.lighten.loader.p.1
                    final /* synthetic */ Uri a;
                    final /* synthetic */ com.bytedance.lighten.a.c.j b;
                    final /* synthetic */ p c;

                    {
                        com.bytedance.lighten.a.c.j jVar = (com.bytedance.lighten.a.c.j) ZeusTransformUtils.wrapperContextForParams(z, com.bytedance.lighten.a.c.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.c = this;
                        this.b = jVar;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        File a = this.c.a.a(this.a);
                        Log.d("Lighten:", "download: onCompleted, tid=" + Thread.currentThread() + " image path=" + a);
                        this.b.a(a);
                    }
                });
            }
        } else {
            com.facebook.imagepipeline.k.b a = com.facebook.imagepipeline.k.b.a(parse);
            com.facebook.imagepipeline.core.h j = com.facebook.imagepipeline.core.l.a().j();
            if (z == null) {
                j.d(a, null);
            } else {
                j.d(a, null).a(new com.facebook.b.b<Void>(this, parse, z) { // from class: com.bytedance.lighten.loader.p.2
                    final /* synthetic */ Uri a;
                    final /* synthetic */ com.bytedance.lighten.a.c.j b;
                    final /* synthetic */ p c;

                    {
                        com.bytedance.lighten.a.c.j jVar = (com.bytedance.lighten.a.c.j) ZeusTransformUtils.wrapperContextForParams(z, com.bytedance.lighten.a.c.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.c = this;
                        this.b = jVar;
                    }

                    @Override // com.facebook.b.b
                    public void onNewResultImpl(com.facebook.b.c<Void> cVar) {
                        if (((com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()) {
                            File a2 = this.c.a.a(this.a);
                            Log.d("Lighten:", "download: onCompleted, tid=" + Thread.currentThread() + " image path=" + a2);
                            this.b.a(a2);
                        }
                    }

                    @Override // com.facebook.b.b
                    public void onFailureImpl(com.facebook.b.c<Void> cVar) {
                        com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Log.d("Lighten:", "download: onFailed, tid=" + Thread.currentThread() + " ex=" + cVar2.f());
                        this.b.a(cVar2.f());
                    }
                }, b(rVar));
            }
        }
    }

    @Override // com.bytedance.lighten.a.i
    public void trimMemory(int i) {
        Log.d("Lighten:", "trimMemory: level=" + i);
        if (i == 5) {
            q.a().a(com.facebook.common.f.b.OnSystemLowMemoryWhileAppInForeground);
            a.b().a();
        } else if (i == 10) {
            q.a().a(com.facebook.common.f.b.OnCloseToDalvikHeapLimit);
            a.b().a();
        } else {
            if (i != 40) {
                return;
            }
            q.a().a(com.facebook.common.f.b.OnSystemLowMemoryWhileAppInBackground);
        }
    }

    @Override // com.bytedance.lighten.a.i
    public void trimDisk(final int i) {
        Log.d("Lighten:", "trimDisk: level=" + i);
        this.b.submit(new Runnable() { // from class: com.bytedance.lighten.loader.p.3
            @Override // java.lang.Runnable
            public void run() {
                Log.d("Lighten:", String.format("before trim, main-disk picture_count:%d, picture_size:%dkb, small-disk picture_count:%d, picture_size:%dkb", Long.valueOf(com.facebook.drawee.backends.pipeline.c.b().i().b()), Long.valueOf(com.facebook.drawee.backends.pipeline.c.b().i().a() / 1024), Long.valueOf(com.facebook.drawee.backends.pipeline.c.b().n().b()), Long.valueOf(com.facebook.drawee.backends.pipeline.c.b().n().a() / 1024)));
                int i2 = i;
                if (i2 == 1) {
                    com.facebook.drawee.backends.pipeline.c.b().i().d();
                    com.facebook.drawee.backends.pipeline.c.b().n().d();
                } else if (i2 == 2) {
                    com.facebook.drawee.backends.pipeline.c.b().i().e();
                    com.facebook.drawee.backends.pipeline.c.b().n().e();
                }
                Log.d("Lighten:", String.format("after trim, main-disk picture_count:%d, picture_size:%dkb, small-disk picture_count:%d, picture_size:%dkb", Long.valueOf(com.facebook.drawee.backends.pipeline.c.b().i().b()), Long.valueOf(com.facebook.drawee.backends.pipeline.c.b().i().a() / 1024), Long.valueOf(com.facebook.drawee.backends.pipeline.c.b().n().b()), Long.valueOf(com.facebook.drawee.backends.pipeline.c.b().n().a() / 1024)));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Executor b(com.bytedance.lighten.a.r rVar) {
        return rVar.u() != null ? rVar.u() : com.bytedance.lighten.a.d.b.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.facebook.imagepipeline.k.b[] a(com.bytedance.lighten.a.r rVar) {
        List<String> i = i(rVar);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = i.iterator();
        while (it.hasNext()) {
            arrayList.add(b(rVar, com.bytedance.lighten.a.d.c.a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))).s());
        }
        return arrayList.size() == 0 ? new com.facebook.imagepipeline.k.b[0] : (com.facebook.imagepipeline.k.b[]) arrayList.toArray(new com.facebook.imagepipeline.k.b[arrayList.size()]);
    }

    private static com.facebook.imagepipeline.k.c b(com.bytedance.lighten.a.r rVar, Uri uri) {
        com.facebook.imagepipeline.k.c a = com.facebook.imagepipeline.k.c.a(uri).b(rVar.f()).a(rVar.c());
        if (rVar.v() == com.bytedance.lighten.a.d.SMALL) {
            a.a(b.a.SMALL);
        }
        b(a, rVar);
        a(a, rVar);
        c(rVar);
        a.a(d(rVar)).a(h(rVar)).a(rVar.c());
        if (rVar.g() > 0 || rVar.h() > 0) {
            a.a(e(rVar));
        }
        f(rVar);
        g(rVar);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.facebook.imagepipeline.k.b a(com.bytedance.lighten.a.r rVar, Uri uri) {
        return b(rVar, uri).s();
    }

    private static void a(com.facebook.imagepipeline.k.c cVar, com.bytedance.lighten.a.r rVar) {
        if (rVar.s() == null || rVar.s().a() == null || rVar.s().a().isEmpty()) {
            return;
        }
        cVar.a(new g((com.bytedance.lighten.a.c.f) ZeusTransformUtils.preCheckCast(rVar.s().a().get(0), com.bytedance.lighten.a.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    private static void b(com.facebook.imagepipeline.k.c cVar, com.bytedance.lighten.a.r rVar) {
        if (rVar.q() != null) {
            cVar.a(new d(rVar.q()));
        }
    }

    private static void c(com.bytedance.lighten.a.r rVar) {
        SmartImageView smartImageView;
        com.facebook.drawee.e.e eVar;
        if (rVar.p() == null || (smartImageView = (SmartImageView) ZeusTransformUtils.preCheckCast(rVar.w(), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        com.bytedance.lighten.a.e p = rVar.p();
        if (((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c() != null) {
            eVar = ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        } else {
            eVar = new com.facebook.drawee.e.e();
        }
        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(a(eVar, p));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.facebook.drawee.e.e a(com.facebook.drawee.e.e eVar, com.bytedance.lighten.a.e eVar2) {
        if (eVar2 == null) {
            return eVar;
        }
        if (eVar == null) {
            eVar = new com.facebook.drawee.e.e();
        }
        if (eVar2.h() != null) {
            e.b h = eVar2.h();
            eVar.a(h.a(), h.b(), h.c(), h.d());
        }
        eVar.a(eVar2.b());
        eVar.a(eVar2.f());
        eVar.c(eVar2.c());
        eVar.b(eVar2.d());
        eVar.a(eVar2.e());
        eVar.d(eVar2.g());
        eVar.a(x.a(eVar2.i()));
        if (eVar2.i() != null) {
            if (eVar2.i() == e.c.OVERLAY_COLOR) {
                eVar.a(e.a.OVERLAY_COLOR);
            } else {
                eVar.a(e.a.BITMAP_ONLY);
            }
        }
        return eVar;
    }

    private static com.facebook.imagepipeline.common.b d(com.bytedance.lighten.a.r rVar) {
        com.facebook.imagepipeline.common.c b = com.facebook.imagepipeline.common.b.b();
        if (rVar.n() != null) {
            b.a(rVar.n());
        }
        b.a(rVar.d());
        if (rVar.e() >= 0) {
            b.a(rVar.e());
        }
        if (rVar.K() != com.bytedance.lighten.a.a.a.a()) {
            HashMap hashMap = new HashMap();
            hashMap.put("frame_scheduler_id", Integer.valueOf(rVar.K()));
            if (rVar.L() != null) {
                hashMap.put("frame_scheduler_listener", rVar.L());
            }
            b.a(hashMap);
        }
        return b.l();
    }

    private static com.facebook.imagepipeline.common.d e(com.bytedance.lighten.a.r rVar) {
        return new com.facebook.imagepipeline.common.d(rVar.g(), rVar.h());
    }

    private static void f(com.bytedance.lighten.a.r rVar) {
        SmartImageView smartImageView;
        if (rVar.B() || (smartImageView = (SmartImageView) ZeusTransformUtils.preCheckCast(rVar.w(), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        Drawable m = rVar.m();
        if (m == null) {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e((Drawable) null);
        } else {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e(new com.facebook.drawee.d.p(m, q.b.g));
        }
    }

    private static void g(com.bytedance.lighten.a.r rVar) {
        SmartImageView smartImageView = (SmartImageView) ZeusTransformUtils.preCheckCast(rVar.w(), SmartImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (smartImageView == null) {
            return;
        }
        if (rVar.j() > 0) {
            if (rVar.D() != null) {
                ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(rVar.j(), v.a(rVar.D()));
            } else {
                ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(rVar.j());
            }
        } else if (rVar.k() != null) {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(rVar.k());
        }
        if (rVar.l() > 0) {
            if (rVar.E() != null) {
                ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(rVar.l(), v.a(rVar.E()));
            } else {
                ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(rVar.l());
            }
        }
        if (rVar.o() != null) {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(v.a(rVar.o()));
        }
        if (rVar.F() > 0) {
            if (rVar.G() != null) {
                ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(rVar.F(), v.a(rVar.G()));
            } else {
                ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(rVar.F());
            }
        }
        if (rVar.i() > 0) {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(smartImageView.getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(rVar.i());
        }
    }

    private static Priority h(com.bytedance.lighten.a.r rVar) {
        com.bytedance.lighten.a.o r = rVar.r();
        if (r == com.bytedance.lighten.a.o.LOW) {
            return Priority.LOW;
        }
        if (r == com.bytedance.lighten.a.o.HIGH) {
            return Priority.HIGH;
        }
        return Priority.MEDIUM;
    }

    private void a(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar, com.bytedance.lighten.a.r rVar) {
        com.facebook.b.c cVar2 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.lighten.a.c.l A = rVar.A();
        if (A == null) {
            return;
        }
        cVar2.a(new com.facebook.imagepipeline.d.b(this, cVar2, rVar, A) { // from class: com.bytedance.lighten.loader.p.4
            final /* synthetic */ com.facebook.b.c a;
            final /* synthetic */ com.bytedance.lighten.a.r b;
            final /* synthetic */ com.bytedance.lighten.a.c.l c;
            final /* synthetic */ p d;

            {
                com.facebook.b.c cVar3 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar2, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.bytedance.lighten.a.c.l lVar = (com.bytedance.lighten.a.c.l) ZeusTransformUtils.wrapperContextForParams(A, com.bytedance.lighten.a.c.l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.d = this;
                this.a = cVar3;
                this.b = rVar;
                this.c = lVar;
            }

            @Override // com.facebook.imagepipeline.d.b
            public void onNewResultImpl(Bitmap bitmap) {
                if (!this.a.b() || bitmap == null) {
                    this.d.b(this.b).execute(new Runnable() { // from class: com.bytedance.lighten.loader.p.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            Log.d("Lighten:", "loadBitmap onFailed, tid=" + Thread.currentThread() + "ex=" + AnonymousClass4.this.a.f());
                            AnonymousClass4.this.c.a(AnonymousClass4.this.a.f());
                        }
                    });
                    return;
                }
                final Bitmap copy = bitmap.copy(bitmap.getConfig(), true);
                this.a.h();
                this.d.b(this.b).execute(new Runnable() { // from class: com.bytedance.lighten.loader.p.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d("Lighten:", "loadBitmap onCompleted, tid=" + Thread.currentThread());
                        AnonymousClass4.this.c.a(copy);
                    }
                });
            }

            @Override // com.facebook.b.b
            public void onFailureImpl(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar3) {
                com.facebook.b.c cVar4 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar3, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar4 == null) {
                    return;
                }
                final Throwable f = cVar4.f();
                this.d.b(this.b).execute(new Runnable() { // from class: com.bytedance.lighten.loader.p.4.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d("Lighten:", "loadBitmap onCompleted, tid=" + Thread.currentThread());
                        AnonymousClass4.this.c.a(f);
                    }
                });
            }

            @Override // com.facebook.b.b, com.facebook.b.e
            public void onProgressUpdate(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar3) {
                com.facebook.b.c cVar4 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar3, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar4 == null) {
                    return;
                }
                final float g = cVar4.g();
                this.d.b(this.b).execute(new Runnable() { // from class: com.bytedance.lighten.loader.p.4.4
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d("Lighten:", "loadBitmap onProgressUpdate, tid=" + Thread.currentThread());
                        AnonymousClass4.this.c.a(g);
                    }
                });
            }

            @Override // com.facebook.b.b, com.facebook.b.e
            public void onCancellation(com.facebook.b.c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar3) {
                com.facebook.b.c cVar4 = (com.facebook.b.c) ZeusTransformUtils.wrapperContextForParams(cVar3, com.facebook.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar4 == null) {
                    return;
                }
                cVar4.h();
                this.d.b(this.b).execute(new Runnable() { // from class: com.bytedance.lighten.loader.p.4.5
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d("Lighten:", "loadBitmap onCanceled, tid=" + Thread.currentThread());
                        AnonymousClass4.this.c.a();
                    }
                });
            }
        }, this.b);
    }

    private static List<String> i(com.bytedance.lighten.a.r rVar) {
        if (rVar.J() == null || rVar.J().b()) {
            return Collections.emptyList();
        }
        if (com.bytedance.lighten.a.p.a().e() == null || com.bytedance.lighten.a.p.a().e().a() == null) {
            return rVar.J().a();
        }
        return ((com.bytedance.lighten.a.a.a) ZeusTransformUtils.preCheckCast(com.bytedance.lighten.a.p.a().e().a().a(new com.bytedance.lighten.a.a.b(rVar.J(), rVar.H(), rVar.I())), com.bytedance.lighten.a.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }
}
