package com.bytedance.sdk.component.a.b.a_.e;

import android.os.SystemClock;
import com.bytedance.android.livesdkapi.depend.live.ILivePlayController;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.sdk.component.a.b.a_.e.h;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: Http2Connection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class g implements Closeable {
    static final ExecutorService a = new PThreadPoolExecutor(0, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.bytedance.sdk.component.a.b.a_.c_.a("OkHttp Http2Connection", true));
    static final /* synthetic */ boolean s = true;
    final boolean b;
    final b c;
    final String e;
    int f;
    int g;
    boolean h;
    final m i;
    long k;
    final n m;
    boolean n;
    final Socket o;
    final j p;
    final c q;
    final Set<Integer> r;
    private final ExecutorService t;
    private Map<Integer, l> u;
    private int v;
    final Map<Integer, i> d = new LinkedHashMap();
    long j = 0;
    n l = new n();

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class b {
        public static final b f = new b() { // from class: com.bytedance.sdk.component.a.b.a_.e.g.b.1
            @Override // com.bytedance.sdk.component.a.b.a_.e.g.b
            public void a(i iVar) throws IOException {
                iVar.a(com.bytedance.sdk.component.a.b.a_.e.b.REFUSED_STREAM);
            }
        };

        public void a(g gVar) {
        }

        public abstract void a(i iVar) throws IOException;
    }

    boolean d(int i) {
        return i != 0 && (i & 1) == 0;
    }

    g(a aVar) {
        n nVar = new n();
        this.m = nVar;
        this.n = false;
        this.r = new LinkedHashSet();
        this.i = aVar.f;
        boolean z = aVar.g;
        this.b = z;
        this.c = aVar.e;
        this.g = aVar.g ? 1 : 2;
        if (aVar.g) {
            this.g += 2;
        }
        this.v = aVar.g ? 1 : 2;
        if (aVar.g) {
            this.l.a(7, 16777216);
        }
        String str = aVar.b;
        this.e = str;
        this.t = new PThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.bytedance.sdk.component.a.b.a_.c_.a(com.bytedance.sdk.component.a.b.a_.c_.a("OkHttp %s Push Observer", str), true));
        nVar.a(7, ILivePlayController.VIDEO_SIZE_MASK);
        nVar.a(5, 16384);
        this.k = nVar.d();
        this.o = aVar.a;
        this.p = new j(aVar.d, z);
        this.q = new c(new h(aVar.c, z));
    }

    synchronized i a(int i) {
        return (i) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(i)), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized i b(int i) {
        i iVar;
        iVar = (i) ZeusTransformUtils.preCheckCast(this.d.remove(Integer.valueOf(i)), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        notifyAll();
        return iVar;
    }

    public synchronized int a() {
        return this.m.c(CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
    }

    public i a(List<com.bytedance.sdk.component.a.b.a_.e.c> list, boolean z) throws IOException {
        return b(0, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f A[Catch: all -> 0x0071, TryCatch #0 {, blocks: (B:6:0x0011, B:8:0x0015, B:10:0x0027, B:12:0x002f, B:16:0x0039, B:18:0x003f, B:19:0x0048, B:33:0x006b, B:34:0x0070), top: B:5:0x0011, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.sdk.component.a.b.a_.e.i b(int r11, java.util.List<com.bytedance.sdk.component.a.b.a_.e.c> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            java.util.List r12 = (java.util.List) r12
            r6 = r13 ^ 1
            r4 = 0
            com.bytedance.sdk.component.a.b.a_.e.j r7 = r10.p
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L74
            boolean r0 = r10.h     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L6b
            int r8 = r10.g     // Catch: java.lang.Throwable -> L71
            int r0 = r8 + 2
            r10.g = r0     // Catch: java.lang.Throwable -> L71
            com.bytedance.sdk.component.a.b.a_.e.i r9 = new com.bytedance.sdk.component.a.b.a_.e.i     // Catch: java.lang.Throwable -> L71
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L71
            if (r13 == 0) goto L38
            long r0 = r10.k     // Catch: java.lang.Throwable -> L71
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L38
            long r0 = r9.b     // Catch: java.lang.Throwable -> L71
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L36
            goto L38
        L36:
            r13 = 0
            goto L39
        L38:
            r13 = 1
        L39:
            boolean r0 = r9.b()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L48
            java.util.Map<java.lang.Integer, com.bytedance.sdk.component.a.b.a_.e.i> r0 = r10.d     // Catch: java.lang.Throwable -> L71
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L71
            r0.put(r1, r9)     // Catch: java.lang.Throwable -> L71
        L48:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L71
            if (r11 != 0) goto L51
            com.bytedance.sdk.component.a.b.a_.e.j r0 = r10.p     // Catch: java.lang.Throwable -> L74
            r0.a(r6, r8, r11, r12)     // Catch: java.lang.Throwable -> L74
            goto L5a
        L51:
            boolean r0 = r10.b     // Catch: java.lang.Throwable -> L74
            if (r0 != 0) goto L63
            com.bytedance.sdk.component.a.b.a_.e.j r0 = r10.p     // Catch: java.lang.Throwable -> L74
            r0.a(r11, r8, r12)     // Catch: java.lang.Throwable -> L74
        L5a:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L74
            if (r13 == 0) goto L62
            com.bytedance.sdk.component.a.b.a_.e.j r11 = r10.p
            r11.b()
        L62:
            return r9
        L63:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L74
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L74
            throw r11     // Catch: java.lang.Throwable -> L74
        L6b:
            com.bytedance.sdk.component.a.b.a_.e.a r11 = new com.bytedance.sdk.component.a.b.a_.e.a     // Catch: java.lang.Throwable -> L71
            r11.<init>()     // Catch: java.lang.Throwable -> L71
            throw r11     // Catch: java.lang.Throwable -> L71
        L71:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L71
            throw r11     // Catch: java.lang.Throwable -> L74
        L74:
            r11 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L74
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.a.b.a_.e.g.b(int, java.util.List, boolean):com.bytedance.sdk.component.a.b.a_.e.i");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.p.c());
        r6 = r3;
        r8.k -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r9, boolean r10, com.bytedance.sdk.component.a.a.c r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            com.bytedance.sdk.component.a.b.a_.e.j r12 = r8.p
            r12.a(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L60
            monitor-enter(r8)
        L12:
            long r3 = r8.k     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 > 0) goto L30
            java.util.Map<java.lang.Integer, com.bytedance.sdk.component.a.b.a_.e.i> r3 = r8.d     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            if (r3 == 0) goto L28
            r8.wait()     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            goto L12
        L28:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            throw r9     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
        L30:
            long r3 = java.lang.Math.min(r12, r3)     // Catch: java.lang.Throwable -> L56
            int r4 = (int) r3     // Catch: java.lang.Throwable -> L56
            com.bytedance.sdk.component.a.b.a_.e.j r3 = r8.p     // Catch: java.lang.Throwable -> L56
            int r3 = r3.c()     // Catch: java.lang.Throwable -> L56
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L56
            long r4 = r8.k     // Catch: java.lang.Throwable -> L56
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L56
            long r4 = r4 - r6
            r8.k = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            long r12 = r12 - r6
            com.bytedance.sdk.component.a.b.a_.e.j r4 = r8.p
            if (r10 == 0) goto L51
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L51
            r5 = 1
            goto L52
        L51:
            r5 = 0
        L52:
            r4.a(r5, r9, r11, r3)
            goto Ld
        L56:
            r9 = move-exception
            goto L5e
        L58:
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L56
            r9.<init>()     // Catch: java.lang.Throwable -> L56
            throw r9     // Catch: java.lang.Throwable -> L56
        L5e:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            throw r9
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.a.b.a_.e.g.a(int, boolean, com.bytedance.sdk.component.a.a.c, long):void");
    }

    void a(long j) {
        this.k += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final int i, final com.bytedance.sdk.component.a.b.a_.e.b bVar) {
        a.execute(new com.bytedance.sdk.component.a.b.a_.b("OkHttp %s stream %d", new Object[]{this.e, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.1
            @Override // com.bytedance.sdk.component.a.b.a_.b
            public void b() {
                try {
                    g.this.b(i, bVar);
                } catch (IOException unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i, com.bytedance.sdk.component.a.b.a_.e.b bVar) throws IOException {
        this.p.a(i, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final int i, final long j) {
        a.execute(new com.bytedance.sdk.component.a.b.a_.b("OkHttp Window Update %s stream %d", new Object[]{this.e, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.2
            @Override // com.bytedance.sdk.component.a.b.a_.b
            public void b() {
                try {
                    g.this.p.a(i, j);
                } catch (IOException unused) {
                }
            }
        });
    }

    void a(final boolean z, final int i, final int i2, final l lVar) {
        a.execute(new com.bytedance.sdk.component.a.b.a_.b("OkHttp %s ping %08x%08x", new Object[]{this.e, Integer.valueOf(i), Integer.valueOf(i2)}) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.3
            @Override // com.bytedance.sdk.component.a.b.a_.b
            public void b() {
                try {
                    g.this.b(z, i, i2, lVar);
                } catch (IOException unused) {
                }
            }
        });
    }

    void b(boolean z, int i, int i2, l lVar) throws IOException {
        synchronized (this.p) {
            if (lVar != null) {
                lVar.a();
            }
            this.p.a(z, i, i2);
        }
    }

    synchronized l c(int i) {
        Map<Integer, l> map;
        map = this.u;
        return map != null ? (l) ZeusTransformUtils.preCheckCast(map.remove(Integer.valueOf(i)), l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
    }

    public void b() throws IOException {
        this.p.b();
    }

    public void a(com.bytedance.sdk.component.a.b.a_.e.b bVar) throws IOException {
        synchronized (this.p) {
            synchronized (this) {
                if (this.h) {
                    return;
                }
                this.h = true;
                this.p.a(this.f, bVar, com.bytedance.sdk.component.a.b.a_.c_.a);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(com.bytedance.sdk.component.a.b.a_.e.b.NO_ERROR, com.bytedance.sdk.component.a.b.a_.e.b.CANCEL);
    }

    void a(com.bytedance.sdk.component.a.b.a_.e.b bVar, com.bytedance.sdk.component.a.b.a_.e.b bVar2) throws IOException {
        i[] iVarArr;
        if (!s && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        l[] lVarArr = null;
        try {
            a(bVar);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        synchronized (this) {
            if (this.d.isEmpty()) {
                iVarArr = null;
            } else {
                iVarArr = (i[]) this.d.values().toArray(new i[this.d.size()]);
                this.d.clear();
            }
            Map<Integer, l> map = this.u;
            if (map != null) {
                l[] lVarArr2 = (l[]) map.values().toArray(new l[this.u.size()]);
                this.u = null;
                lVarArr = lVarArr2;
            }
        }
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                try {
                    iVar.a(bVar2);
                } catch (IOException e2) {
                    if (e != null) {
                        e = e2;
                    }
                }
            }
        }
        if (lVarArr != null) {
            for (l lVar : lVarArr) {
                lVar.c();
            }
        }
        try {
            this.p.close();
        } catch (IOException e3) {
            if (e == null) {
                e = e3;
            }
        }
        try {
            this.o.close();
        } catch (IOException e4) {
            e = e4;
        }
        if (e != null) {
            throw e;
        }
    }

    public void c() throws IOException {
        a(true);
    }

    void a(boolean z) throws IOException {
        if (z) {
            this.p.a();
            this.p.b(this.l);
            if (this.l.d() != 65535) {
                this.p.a(0, r6 - ILivePlayController.VIDEO_SIZE_MASK);
            }
        }
        Thread thread = new Thread(this.q);
        thread.setName("tt_pangle_thread_http2_connection" + SystemClock.uptimeMillis());
        thread.start();
    }

    public synchronized boolean d() {
        return this.h;
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        Socket a;
        String b;
        com.bytedance.sdk.component.a.a.e c;
        com.bytedance.sdk.component.a.a.d d;
        b e = b.f;
        m f = m.a;
        boolean g;

        public a(boolean z) {
            this.g = z;
        }

        public a a(Socket socket, String str, com.bytedance.sdk.component.a.a.e eVar, com.bytedance.sdk.component.a.a.d dVar) {
            com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.sdk.component.a.a.d dVar2 = (com.bytedance.sdk.component.a.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.sdk.component.a.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = socket;
            this.b = str;
            this.c = eVar2;
            this.d = dVar2;
            return this;
        }

        public a a(b bVar) {
            this.e = bVar;
            return this;
        }

        public g a() {
            return new g(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class c extends com.bytedance.sdk.component.a.b.a_.b implements h.b {
        final h a;

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a() {
        }

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a(int i, int i2, int i3, boolean z) {
        }

        c(h hVar) {
            super("OkHttp %s", g.this.e);
            this.a = hVar;
        }

        @Override // com.bytedance.sdk.component.a.b.a_.b
        public void b() {
            g gVar;
            com.bytedance.sdk.component.a.b.a_.e.b bVar = com.bytedance.sdk.component.a.b.a_.e.b.INTERNAL_ERROR;
            com.bytedance.sdk.component.a.b.a_.e.b bVar2 = com.bytedance.sdk.component.a.b.a_.e.b.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.a.a(this);
                        do {
                        } while (this.a.a(false, (h.b) this));
                        bVar = com.bytedance.sdk.component.a.b.a_.e.b.NO_ERROR;
                        bVar2 = com.bytedance.sdk.component.a.b.a_.e.b.CANCEL;
                        gVar = g.this;
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    bVar = com.bytedance.sdk.component.a.b.a_.e.b.PROTOCOL_ERROR;
                    bVar2 = com.bytedance.sdk.component.a.b.a_.e.b.PROTOCOL_ERROR;
                    gVar = g.this;
                }
                gVar.a(bVar, bVar2);
                com.bytedance.sdk.component.a.b.a_.c_.a(this.a);
            } catch (Throwable th) {
                try {
                    g.this.a(bVar, bVar2);
                } catch (IOException unused3) {
                }
                com.bytedance.sdk.component.a.b.a_.c_.a(this.a);
                throw th;
            }
        }

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a(boolean z, int i, com.bytedance.sdk.component.a.a.e eVar, int i2) throws IOException {
            com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (g.this.d(i)) {
                g.this.a(i, eVar2, i2, z);
                return;
            }
            i a = g.this.a(i);
            if (a == null) {
                g.this.a(i, com.bytedance.sdk.component.a.b.a_.e.b.PROTOCOL_ERROR);
                eVar2.h(i2);
            } else {
                a.a(eVar2, i2);
                if (z) {
                    a.i();
                }
            }
        }

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a(boolean z, int i, int i2, List<com.bytedance.sdk.component.a.b.a_.e.c> list) {
            List<com.bytedance.sdk.component.a.b.a_.e.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (g.this.d(i)) {
                g.this.a(i, list2, z);
                return;
            }
            synchronized (g.this) {
                i a = g.this.a(i);
                if (a == null) {
                    if (g.this.h) {
                        return;
                    }
                    if (i <= g.this.f) {
                        return;
                    }
                    if (i % 2 == g.this.g % 2) {
                        return;
                    }
                    final i iVar = new i(i, g.this, false, z, list2);
                    g.this.f = i;
                    g.this.d.put(Integer.valueOf(i), iVar);
                    g.a.execute(new com.bytedance.sdk.component.a.b.a_.b("OkHttp %s stream %d", new Object[]{g.this.e, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.c.1
                        @Override // com.bytedance.sdk.component.a.b.a_.b
                        public void b() {
                            try {
                                g.this.c.a(iVar);
                            } catch (IOException e) {
                                com.bytedance.sdk.component.a.b.a_.g.e.b().a(4, "Http2Connection.Listener failure for " + g.this.e, e);
                                try {
                                    iVar.a(com.bytedance.sdk.component.a.b.a_.e.b.PROTOCOL_ERROR);
                                } catch (IOException unused) {
                                }
                            }
                        }
                    });
                    return;
                }
                a.a(list2);
                if (z) {
                    a.i();
                }
            }
        }

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a(int i, com.bytedance.sdk.component.a.b.a_.e.b bVar) {
            if (g.this.d(i)) {
                g.this.c(i, bVar);
                return;
            }
            i b = g.this.b(i);
            if (b != null) {
                b.c(bVar);
            }
        }

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a(boolean z, n nVar) {
            i[] iVarArr;
            long j;
            int i;
            synchronized (g.this) {
                int d = g.this.m.d();
                if (z) {
                    g.this.m.a();
                }
                g.this.m.a(nVar);
                a(nVar);
                int d2 = g.this.m.d();
                iVarArr = null;
                if (d2 == -1 || d2 == d) {
                    j = 0;
                } else {
                    j = d2 - d;
                    if (!g.this.n) {
                        g.this.a(j);
                        g.this.n = true;
                    }
                    if (!g.this.d.isEmpty()) {
                        iVarArr = (i[]) g.this.d.values().toArray(new i[g.this.d.size()]);
                    }
                }
                g.a.execute(new com.bytedance.sdk.component.a.b.a_.b("OkHttp %s settings", g.this.e) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.c.2
                    @Override // com.bytedance.sdk.component.a.b.a_.b
                    public void b() {
                        g.this.c.a(g.this);
                    }
                });
            }
            if (iVarArr == null || j == 0) {
                return;
            }
            for (i iVar : iVarArr) {
                synchronized (iVar) {
                    iVar.a(j);
                }
            }
        }

        private void a(final n nVar) {
            g.a.execute(new com.bytedance.sdk.component.a.b.a_.b("OkHttp %s ACK Settings", new Object[]{g.this.e}) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.c.3
                @Override // com.bytedance.sdk.component.a.b.a_.b
                public void b() {
                    try {
                        g.this.p.a(nVar);
                    } catch (IOException unused) {
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a(boolean z, int i, int i2) {
            if (z) {
                l c = g.this.c(i);
                if (c != null) {
                    c.b();
                    return;
                }
                return;
            }
            g.this.a(true, i, i2, (l) null);
        }

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a(int i, com.bytedance.sdk.component.a.b.a_.e.b bVar, com.bytedance.sdk.component.a.a.f fVar) {
            i[] iVarArr;
            fVar.g();
            synchronized (g.this) {
                iVarArr = (i[]) g.this.d.values().toArray(new i[g.this.d.size()]);
                g.this.h = true;
            }
            for (i iVar : iVarArr) {
                if (iVar.a() > i && iVar.c()) {
                    iVar.c(com.bytedance.sdk.component.a.b.a_.e.b.REFUSED_STREAM);
                    g.this.b(iVar.a());
                }
            }
        }

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a(int i, long j) {
            if (i == 0) {
                synchronized (g.this) {
                    g.this.k += j;
                    g.this.notifyAll();
                }
                return;
            }
            i a = g.this.a(i);
            if (a != null) {
                synchronized (a) {
                    a.a(j);
                }
            }
        }

        @Override // com.bytedance.sdk.component.a.b.a_.e.h.b
        public void a(int i, int i2, List<com.bytedance.sdk.component.a.b.a_.e.c> list) {
            g.this.a(i2, (List<com.bytedance.sdk.component.a.b.a_.e.c>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    void a(int i, List<com.bytedance.sdk.component.a.b.a_.e.c> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this) {
            if (this.r.contains(Integer.valueOf(i))) {
                a(i, com.bytedance.sdk.component.a.b.a_.e.b.PROTOCOL_ERROR);
            } else {
                this.r.add(Integer.valueOf(i));
                this.t.execute(new com.bytedance.sdk.component.a.b.a_.b(this, "OkHttp %s Push Request[%s]", new Object[]{this.e, Integer.valueOf(i)}, i, list2) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.4
                    final /* synthetic */ int a;
                    final /* synthetic */ List c;
                    final /* synthetic */ g d;

                    {
                        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.d = this;
                        this.c = list3;
                    }

                    @Override // com.bytedance.sdk.component.a.b.a_.b
                    public void b() {
                        if (this.d.i.a(this.a, this.c)) {
                            try {
                                this.d.p.a(this.a, com.bytedance.sdk.component.a.b.a_.e.b.CANCEL);
                                synchronized (this.d) {
                                    this.d.r.remove(Integer.valueOf(this.a));
                                }
                            } catch (IOException unused) {
                            }
                        }
                    }
                });
            }
        }
    }

    void a(int i, List<com.bytedance.sdk.component.a.b.a_.e.c> list, boolean z) {
        this.t.execute(new com.bytedance.sdk.component.a.b.a_.b(this, "OkHttp %s Push Headers[%s]", new Object[]{this.e, Integer.valueOf(i)}, i, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.5
            final /* synthetic */ int a;
            final /* synthetic */ List c;
            final /* synthetic */ boolean d;
            final /* synthetic */ g e;

            {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(r7, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.e = this;
                this.c = list2;
                this.d = z;
            }

            @Override // com.bytedance.sdk.component.a.b.a_.b
            public void b() {
                boolean a2 = this.e.i.a(this.a, this.c, this.d);
                if (a2) {
                    try {
                        this.e.p.a(this.a, com.bytedance.sdk.component.a.b.a_.e.b.CANCEL);
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (a2 || this.d) {
                    synchronized (this.e) {
                        this.e.r.remove(Integer.valueOf(this.a));
                    }
                }
            }
        });
    }

    void a(final int i, com.bytedance.sdk.component.a.a.e eVar, final int i2, final boolean z) throws IOException {
        com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        final com.bytedance.sdk.component.a.a.c cVar = new com.bytedance.sdk.component.a.a.c();
        long j = i2;
        eVar2.a(j);
        eVar2.a(cVar, j);
        if (cVar.b() != j) {
            throw new IOException(cVar.b() + " != " + i2);
        }
        this.t.execute(new com.bytedance.sdk.component.a.b.a_.b("OkHttp %s Push Data[%s]", new Object[]{this.e, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.6
            @Override // com.bytedance.sdk.component.a.b.a_.b
            public void b() {
                try {
                    boolean a2 = g.this.i.a(i, cVar, i2, z);
                    if (a2) {
                        g.this.p.a(i, com.bytedance.sdk.component.a.b.a_.e.b.CANCEL);
                    }
                    if (a2 || z) {
                        synchronized (g.this) {
                            g.this.r.remove(Integer.valueOf(i));
                        }
                    }
                } catch (IOException unused) {
                }
            }
        });
    }

    void c(final int i, final com.bytedance.sdk.component.a.b.a_.e.b bVar) {
        this.t.execute(new com.bytedance.sdk.component.a.b.a_.b("OkHttp %s Push Reset[%s]", new Object[]{this.e, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.a.b.a_.e.g.7
            @Override // com.bytedance.sdk.component.a.b.a_.b
            public void b() {
                g.this.i.a(i, bVar);
                synchronized (g.this) {
                    g.this.r.remove(Integer.valueOf(i));
                }
            }
        });
    }
}
