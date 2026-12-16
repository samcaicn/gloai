package com.facebook.b;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* compiled from: AbstractDataSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a<T> implements c<T> {

    @Nullable
    private T c = null;
    private Throwable d = null;
    private float e = 0.0f;
    private boolean b = false;
    private EnumC0111a a = EnumC0111a.IN_PROGRESS;
    private final ConcurrentLinkedQueue<Pair<e<T>, Executor>> f = new ConcurrentLinkedQueue<>();

    public void a(@Nullable T t) {
    }

    @Override // com.facebook.b.c
    public boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractDataSource.java */
    /* renamed from: com.facebook.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0111a {
        IN_PROGRESS,
        SUCCESS,
        FAILURE;

        public static EnumC0111a valueOf(String str) {
            return (EnumC0111a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0111a.class, str), EnumC0111a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    @Override // com.facebook.b.c
    public synchronized boolean a() {
        return this.b;
    }

    @Override // com.facebook.b.c
    public synchronized boolean b() {
        return this.a != EnumC0111a.IN_PROGRESS;
    }

    @Override // com.facebook.b.c
    public synchronized boolean c() {
        return this.c != null;
    }

    @Override // com.facebook.b.c
    @Nullable
    public synchronized T d() {
        return this.c;
    }

    public synchronized boolean e() {
        return this.a == EnumC0111a.FAILURE;
    }

    @Override // com.facebook.b.c
    @Nullable
    public synchronized Throwable f() {
        return this.d;
    }

    @Override // com.facebook.b.c
    public synchronized float g() {
        return this.e;
    }

    @Override // com.facebook.b.c
    public boolean h() {
        synchronized (this) {
            if (this.b) {
                return false;
            }
            this.b = true;
            T t = this.c;
            this.c = null;
            if (t != null) {
                a((a<T>) t);
            }
            if (!b()) {
                k();
            }
            synchronized (this) {
                this.f.clear();
            }
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.b.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.facebook.b.e<T> r3, java.util.concurrent.Executor r4) {
        /*
            r2 = this;
            java.lang.Class<com.facebook.b.e> r0 = com.facebook.b.e.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.facebook.b.e r3 = (com.facebook.b.e) r3
            java.lang.Class<java.util.concurrent.Executor> r0 = java.util.concurrent.Executor.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            java.util.concurrent.Executor r4 = (java.util.concurrent.Executor) r4
            com.facebook.common.internal.h.a(r3)
            com.facebook.common.internal.h.a(r4)
            monitor-enter(r2)
            boolean r0 = r2.b     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L21
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            return
        L21:
            com.facebook.b.a$a r0 = r2.a     // Catch: java.lang.Throwable -> L55
            com.facebook.b.a$a r1 = com.facebook.b.a.EnumC0111a.IN_PROGRESS     // Catch: java.lang.Throwable -> L55
            if (r0 != r1) goto L30
            java.util.concurrent.ConcurrentLinkedQueue<android.util.Pair<com.facebook.b.e<T>, java.util.concurrent.Executor>> r0 = r2.f     // Catch: java.lang.Throwable -> L55
            android.util.Pair r1 = android.util.Pair.create(r3, r4)     // Catch: java.lang.Throwable -> L55
            r0.add(r1)     // Catch: java.lang.Throwable -> L55
        L30:
            boolean r0 = r2.c()     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L45
            boolean r0 = r2.b()     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L45
            boolean r0 = r2.l()     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L43
            goto L45
        L43:
            r0 = 0
            goto L46
        L45:
            r0 = 1
        L46:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L54
            boolean r0 = r2.e()
            boolean r1 = r2.l()
            r2.a(r3, r4, r0, r1)
        L54:
            return
        L55:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.b.a.a(com.facebook.b.e, java.util.concurrent.Executor):void");
    }

    private void k() {
        boolean e = e();
        boolean l = l();
        Iterator<Pair<e<T>, Executor>> it = this.f.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            a((e) ZeusTransformUtils.preCheckCast(pair.first, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Executor) ZeusTransformUtils.preCheckCast(pair.second, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), e, l);
        }
    }

    private void a(e<T> eVar, Executor executor, boolean z, boolean z2) {
        ((Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).execute(new Runnable(this, z, (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z2) { // from class: com.facebook.b.a.1
            final /* synthetic */ boolean a;
            final /* synthetic */ e b;
            final /* synthetic */ boolean c;
            final /* synthetic */ a d;

            {
                e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(r5, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.d = this;
                this.b = eVar2;
                this.c = z2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a) {
                    this.b.onFailure(this.d);
                } else if (this.c) {
                    this.b.onCancellation(this.d);
                } else {
                    this.b.onNewResult(this.d);
                }
            }
        });
    }

    private synchronized boolean l() {
        boolean z;
        if (a()) {
            z = b() ? false : true;
        }
        return z;
    }

    public boolean setResult(@Nullable T t, boolean z) {
        boolean a = a((a<T>) t, z);
        if (a) {
            k();
        }
        return a;
    }

    public boolean a(Throwable th) {
        boolean b = b(th);
        if (b) {
            k();
        }
        return b;
    }

    public boolean a(float f) {
        boolean b = b(f);
        if (b) {
            i();
        }
        return b;
    }

    private boolean a(@Nullable T t, boolean z) {
        T t2;
        T t3 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (!this.b && this.a == EnumC0111a.IN_PROGRESS) {
                            if (z) {
                                this.a = EnumC0111a.SUCCESS;
                                this.e = 1.0f;
                            }
                            T t4 = this.c;
                            if (t4 != t) {
                                try {
                                    this.c = t;
                                    t2 = t4;
                                } catch (Throwable th) {
                                    th = th;
                                    t3 = t4;
                                    throw th;
                                }
                            } else {
                                t2 = null;
                            }
                            return true;
                        }
                        if (t != null) {
                            a((a<T>) t);
                        }
                        return false;
                    } catch (Throwable th2) {
                        t3 = t;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } finally {
            if (t3 != null) {
                a((a<T>) t3);
            }
        }
    }

    private synchronized boolean b(Throwable th) {
        if (!this.b && this.a == EnumC0111a.IN_PROGRESS) {
            this.a = EnumC0111a.FAILURE;
            this.d = th;
            return true;
        }
        return false;
    }

    private synchronized boolean b(float f) {
        if (!this.b && this.a == EnumC0111a.IN_PROGRESS) {
            if (f < this.e) {
                return false;
            }
            this.e = f;
            return true;
        }
        return false;
    }

    public void i() {
        Iterator<Pair<e<T>, Executor>> it = this.f.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ((Executor) ZeusTransformUtils.preCheckCast(pair.second, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).execute(new Runnable(this, (e) ZeusTransformUtils.preCheckCast(pair.first, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.facebook.b.a.2
                final /* synthetic */ e a;
                final /* synthetic */ a b;

                {
                    e eVar = (e) ZeusTransformUtils.wrapperContextForParams(r4, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.b = this;
                    this.a = eVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.a.onProgressUpdate(this.b);
                }
            });
        }
    }
}
