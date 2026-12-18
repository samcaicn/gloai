package com.facebook.imagepipeline.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: BufferedDiskCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    private static final Class<?> a = e.class;
    private final com.facebook.cache.disk.h b;
    private final com.facebook.common.f.i c;
    private final com.facebook.common.f.l d;
    private final Executor e;
    private final Executor f;
    private final v g;
    private final n h;

    static /* synthetic */ void a(e eVar, com.facebook.cache.a.d dVar, com.facebook.imagepipeline.g.e eVar2) {
        eVar.c((com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), eVar2);
    }

    static /* synthetic */ boolean a(e eVar, com.facebook.cache.a.d dVar) {
        return eVar.f((com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ com.facebook.common.f.h b(e eVar, com.facebook.cache.a.d dVar) throws IOException {
        return eVar.g((com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public e(com.facebook.cache.disk.h hVar, com.facebook.common.f.i iVar, com.facebook.common.f.l lVar, Executor executor, Executor executor2, n nVar) {
        com.facebook.cache.disk.h hVar2 = (com.facebook.cache.disk.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.facebook.cache.disk.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.i iVar2 = (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor3 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor4 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = hVar2;
        this.c = iVar2;
        this.d = lVar;
        this.e = executor3;
        this.f = executor4;
        this.h = nVar2;
        this.g = v.a();
    }

    public boolean a(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.g.c(dVar2) || this.b.c(dVar2);
    }

    public a.h<Boolean> b(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a(dVar2)) {
            return a.h.a(true);
        }
        return e(dVar2);
    }

    private a.h<Boolean> e(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            return a.h.call(new Callable<Boolean>(this, dVar2) { // from class: com.facebook.imagepipeline.c.e.1
                final /* synthetic */ com.facebook.cache.a.d a;
                final /* synthetic */ e b;

                {
                    com.facebook.cache.a.d dVar3 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.b = this;
                    this.a = dVar3;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Boolean call() throws Exception {
                    return Boolean.valueOf(e.a(this.b, this.a));
                }
            }, this.e);
        } catch (Exception e) {
            com.facebook.common.d.a_.a(a, e, "Failed to schedule disk-cache read for %s", dVar2.a());
            return a.h.a(e);
        }
    }

    public boolean c(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a(dVar2)) {
            return true;
        }
        return f(dVar2);
    }

    public a.h<com.facebook.imagepipeline.g.e> a(com.facebook.cache.a.d dVar, AtomicBoolean atomicBoolean) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("BufferedDiskCache#get");
            }
            com.facebook.imagepipeline.g.e b = this.g.b(dVar2);
            if (b != null) {
                return b(dVar2, b);
            }
            a.h<com.facebook.imagepipeline.g.e> b2 = b(dVar2, atomicBoolean);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            return b2;
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    private boolean f(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.g.e b = this.g.b(dVar2);
        if (b != null) {
            b.close();
            com.facebook.common.d.a_.a(a, "Found image for %s in staging area", dVar2.a());
            this.h.c(dVar2);
            return true;
        }
        com.facebook.common.d.a_.a(a, "Did not find image for %s in staging area", dVar2.a());
        this.h.e();
        try {
            return this.b.d(dVar2);
        } catch (Exception unused) {
            return false;
        }
    }

    private a.h<com.facebook.imagepipeline.g.e> b(com.facebook.cache.a.d dVar, AtomicBoolean atomicBoolean) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            return a.h.call(new Callable<com.facebook.imagepipeline.g.e>(this, atomicBoolean, dVar2) { // from class: com.facebook.imagepipeline.c.e.2
                final /* synthetic */ AtomicBoolean a;
                final /* synthetic */ com.facebook.cache.a.d b;
                final /* synthetic */ e c;

                {
                    com.facebook.cache.a.d dVar3 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.c = this;
                    this.b = dVar3;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public com.facebook.imagepipeline.g.e call() throws Exception {
                    try {
                        if (com.facebook.imagepipeline.l.b.b()) {
                            com.facebook.imagepipeline.l.b.a("BufferedDiskCache#getAsync");
                        }
                        if (!this.a.get()) {
                            com.facebook.imagepipeline.g.e b = this.c.g.b(this.b);
                            if (b != null) {
                                com.facebook.common.d.a_.a((Class<?>) e.a, "Found image for %s in staging area", this.b.a());
                                this.c.h.c(this.b);
                            } else {
                                com.facebook.common.d.a_.a((Class<?>) e.a, "Did not find image for %s in staging area", this.b.a());
                                this.c.h.e();
                                try {
                                    com.facebook.common.g.a a2 = com.facebook.common.g.a.a(e.b(this.c, this.b));
                                    try {
                                        b = new com.facebook.imagepipeline.g.e((com.facebook.common.g.a<com.facebook.common.f.h>) a2);
                                    } finally {
                                        com.facebook.common.g.a.c(a2);
                                    }
                                } catch (Exception unused) {
                                    if (com.facebook.imagepipeline.l.b.b()) {
                                        com.facebook.imagepipeline.l.b.a();
                                    }
                                    return null;
                                }
                            }
                            if (!Thread.interrupted()) {
                                return b;
                            }
                            com.facebook.common.d.a_.a((Class<?>) e.a, "Host thread was interrupted, decreasing reference count");
                            if (b != null) {
                                b.close();
                            }
                            throw new InterruptedException();
                        }
                        throw new CancellationException();
                    } finally {
                        if (com.facebook.imagepipeline.l.b.b()) {
                            com.facebook.imagepipeline.l.b.a();
                        }
                    }
                }
            }, this.e);
        } catch (Exception e) {
            com.facebook.common.d.a_.a(a, e, "Failed to schedule disk-cache read for %s", dVar2.a());
            return a.h.a(e);
        }
    }

    public void a(com.facebook.cache.a.d dVar, com.facebook.imagepipeline.g.e eVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("BufferedDiskCache#put");
            }
            com.facebook.common.internal.h.a(dVar2);
            com.facebook.common.internal.h.a(com.facebook.imagepipeline.g.e.e(eVar));
            this.g.a(dVar2, eVar);
            com.facebook.imagepipeline.g.e a2 = com.facebook.imagepipeline.g.e.a(eVar);
            try {
                this.f.execute(new Runnable(this, dVar2, a2) { // from class: com.facebook.imagepipeline.c.e.3
                    final /* synthetic */ com.facebook.cache.a.d a;
                    final /* synthetic */ com.facebook.imagepipeline.g.e b;
                    final /* synthetic */ e c;

                    {
                        com.facebook.cache.a.d dVar3 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.c = this;
                        this.a = dVar3;
                        this.b = a2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (com.facebook.imagepipeline.l.b.b()) {
                                com.facebook.imagepipeline.l.b.a("BufferedDiskCache#putAsync");
                            }
                            e.a(this.c, this.a, this.b);
                        } finally {
                            this.c.g.b(this.a, this.b);
                            com.facebook.imagepipeline.g.e.d(this.b);
                            if (com.facebook.imagepipeline.l.b.b()) {
                                com.facebook.imagepipeline.l.b.a();
                            }
                        }
                    }
                });
            } catch (Exception e) {
                com.facebook.common.d.a_.a(a, e, "Failed to schedule disk-cache write for %s", dVar2.a());
                this.g.b(dVar2, eVar);
                com.facebook.imagepipeline.g.e.d(a2);
            }
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    public a.h<Void> d(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(dVar2);
        this.g.a(dVar2);
        try {
            return a.h.call(new Callable<Void>(this, dVar2) { // from class: com.facebook.imagepipeline.c.e.4
                final /* synthetic */ com.facebook.cache.a.d a;
                final /* synthetic */ e b;

                {
                    com.facebook.cache.a.d dVar3 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.b = this;
                    this.a = dVar3;
                }

                @Override // java.util.concurrent.Callable
                public Void call() throws Exception {
                    try {
                        if (com.facebook.imagepipeline.l.b.b()) {
                            com.facebook.imagepipeline.l.b.a("BufferedDiskCache#remove");
                        }
                        this.b.g.a(this.a);
                        this.b.b.b(this.a);
                    } finally {
                        if (com.facebook.imagepipeline.l.b.b()) {
                            com.facebook.imagepipeline.l.b.a();
                        }
                    }
                }
            }, this.f);
        } catch (Exception e) {
            com.facebook.common.d.a_.a(a, e, "Failed to schedule disk-cache remove for %s", dVar2.a());
            return a.h.a(e);
        }
    }

    private a.h<com.facebook.imagepipeline.g.e> b(com.facebook.cache.a.d dVar, com.facebook.imagepipeline.g.e eVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.d.a_.a(a, "Found image for %s in staging area", dVar2.a());
        this.h.c(dVar2);
        return a.h.a(eVar);
    }

    private com.facebook.common.f.h g(com.facebook.cache.a.d dVar) throws IOException {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            Class<?> cls = a;
            com.facebook.common.d.a_.a(cls, "Disk cache read for %s", dVar2.a());
            com.facebook.a.a a2 = this.b.a(dVar2);
            if (a2 == null) {
                com.facebook.common.d.a_.a(cls, "Disk cache miss for %s", dVar2.a());
                this.h.f();
                return null;
            }
            com.facebook.common.d.a_.a(cls, "Found entry in disk cache for %s", dVar2.a());
            this.h.d(dVar2);
            InputStream a3 = a2.a();
            try {
                com.facebook.common.f.h a4 = this.c.a(a3, (int) a2.b());
                a3.close();
                com.facebook.common.d.a_.a(cls, "Successful read from disk cache for %s", dVar2.a());
                return a4;
            } catch (Throwable th) {
                a3.close();
                throw th;
            }
        } catch (IOException e) {
            com.facebook.common.d.a_.a(a, e, "Exception reading from cache for %s", dVar2.a());
            this.h.g();
            throw e;
        }
    }

    private void c(com.facebook.cache.a.d dVar, final com.facebook.imagepipeline.g.e eVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Class<?> cls = a;
        com.facebook.common.d.a_.a(cls, "About to write to disk-cache for key %s", dVar2.a());
        try {
            this.b.insert(dVar2, new com.facebook.cache.a.j() { // from class: com.facebook.imagepipeline.c.e.5
                @Override // com.facebook.cache.a.j
                public void a(OutputStream outputStream) throws IOException {
                    e.this.d.a(eVar.d(), outputStream);
                }
            });
            com.facebook.common.d.a_.a(cls, "Successful disk-cache write for key %s", dVar2.a());
        } catch (IOException e) {
            com.facebook.common.d.a_.a(a, e, "Failed to write to disk-cache for key %s", dVar2.a());
        }
    }
}
