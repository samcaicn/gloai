package f.a.e;

import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadScheduledThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.a.e.h;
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
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: Http2Connection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class g implements Closeable {
    static final /* synthetic */ boolean r = true;
    private static final ExecutorService s = new PThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), f.a.c.a("OkHttp Http2Connection", true));
    final boolean a;
    final b b;

    /* renamed from: d, reason: collision with root package name */
    final String f1463d;

    /* renamed from: e, reason: collision with root package name */
    int f1464e;

    /* renamed from: f, reason: collision with root package name */
    int f1465f;

    /* renamed from: g, reason: collision with root package name */
    boolean f1466g;
    final l h;
    long j;
    final m l;
    boolean m;
    final Socket n;
    final j o;
    final d p;
    final Set<Integer> q;
    private final ScheduledExecutorService t;
    private final ExecutorService u;
    private boolean v;
    final Map<Integer, i> c = new LinkedHashMap();
    long i = 0;
    m k = new m();

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static abstract class b {

        /* renamed from: f, reason: collision with root package name */
        public static final b f1480f = new b() { // from class: f.a.e.g.b.1
            @Override // f.a.e.g.b
            public void a(i iVar) throws IOException {
                iVar.a(f.a.e.b.REFUSED_STREAM);
            }
        };

        public void a(g gVar) {
        }

        public abstract void a(i iVar) throws IOException;
    }

    boolean c(int i) {
        return i != 0 && (i & 1) == 0;
    }

    g(a aVar) {
        m mVar = new m();
        this.l = mVar;
        this.m = false;
        this.q = new LinkedHashSet();
        this.h = aVar.f1478f;
        boolean z = aVar.f1479g;
        this.a = z;
        this.b = aVar.f1477e;
        this.f1465f = aVar.f1479g ? 1 : 2;
        if (aVar.f1479g) {
            this.f1465f += 2;
        }
        if (aVar.f1479g) {
            this.k.a(7, DownloadExpSwitchCode.BACK_PARTIAL);
        }
        String str = aVar.b;
        this.f1463d = str;
        PThreadScheduledThreadPoolExecutor pThreadScheduledThreadPoolExecutor = new PThreadScheduledThreadPoolExecutor(1, f.a.c.a(f.a.c.a("OkHttp %s Writer", str), false));
        this.t = pThreadScheduledThreadPoolExecutor;
        if (aVar.h != 0) {
            pThreadScheduledThreadPoolExecutor.scheduleAtFixedRate(new c(false, 0, 0), aVar.h, aVar.h, TimeUnit.MILLISECONDS);
        }
        this.u = new PThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f.a.c.a(f.a.c.a("OkHttp %s Push Observer", str), true));
        mVar.a(7, 65535);
        mVar.a(5, 16384);
        this.j = mVar.d();
        this.n = aVar.a;
        this.o = new j(aVar.f1476d, z);
        this.p = new d(new h(aVar.c, z));
    }

    synchronized i a(int i) {
        return (i) ZeusTransformUtils.preCheckCast(this.c.get(Integer.valueOf(i)), i.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized i b(int i) {
        i iVar;
        iVar = (i) ZeusTransformUtils.preCheckCast(this.c.remove(Integer.valueOf(i)), i.class, "com.byted.broadcast.lite");
        notifyAll();
        return iVar;
    }

    public synchronized int a() {
        return this.l.c(Integer.MAX_VALUE);
    }

    public i a(List<f.a.e.c> list, boolean z) throws IOException {
        return b(0, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b A[Catch: all -> 0x007d, TryCatch #1 {, blocks: (B:6:0x0011, B:8:0x0018, B:9:0x001d, B:11:0x0021, B:13:0x0033, B:15:0x003b, B:19:0x0045, B:21:0x004b, B:22:0x0054, B:36:0x0077, B:37:0x007c), top: B:5:0x0011, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private f.a.e.i b(int r11, java.util.List<f.a.e.c> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            java.util.List r12 = (java.util.List) r12
            r6 = r13 ^ 1
            r4 = 0
            f.a.e.j r7 = r10.o
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L80
            int r0 = r10.f1465f     // Catch: java.lang.Throwable -> L7d
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L1d
            f.a.e.b r0 = f.a.e.b.REFUSED_STREAM     // Catch: java.lang.Throwable -> L7d
            r10.a(r0)     // Catch: java.lang.Throwable -> L7d
        L1d:
            boolean r0 = r10.f1466g     // Catch: java.lang.Throwable -> L7d
            if (r0 != 0) goto L77
            int r8 = r10.f1465f     // Catch: java.lang.Throwable -> L7d
            int r0 = r8 + 2
            r10.f1465f = r0     // Catch: java.lang.Throwable -> L7d
            f.a.e.i r9 = new f.a.e.i     // Catch: java.lang.Throwable -> L7d
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L7d
            if (r13 == 0) goto L44
            long r0 = r10.j     // Catch: java.lang.Throwable -> L7d
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L44
            long r0 = r9.b     // Catch: java.lang.Throwable -> L7d
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L42
            goto L44
        L42:
            r13 = 0
            goto L45
        L44:
            r13 = 1
        L45:
            boolean r0 = r9.b()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L54
            java.util.Map<java.lang.Integer, f.a.e.i> r0 = r10.c     // Catch: java.lang.Throwable -> L7d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L7d
            r0.put(r1, r9)     // Catch: java.lang.Throwable -> L7d
        L54:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L7d
            if (r11 != 0) goto L5d
            f.a.e.j r0 = r10.o     // Catch: java.lang.Throwable -> L80
            r0.a(r6, r8, r11, r12)     // Catch: java.lang.Throwable -> L80
            goto L66
        L5d:
            boolean r0 = r10.a     // Catch: java.lang.Throwable -> L80
            if (r0 != 0) goto L6f
            f.a.e.j r0 = r10.o     // Catch: java.lang.Throwable -> L80
            r0.a(r11, r8, r12)     // Catch: java.lang.Throwable -> L80
        L66:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L80
            if (r13 == 0) goto L6e
            f.a.e.j r11 = r10.o
            r11.b()
        L6e:
            return r9
        L6f:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L80
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L80
            throw r11     // Catch: java.lang.Throwable -> L80
        L77:
            f.a.e.a r11 = new f.a.e.a     // Catch: java.lang.Throwable -> L7d
            r11.<init>()     // Catch: java.lang.Throwable -> L7d
            throw r11     // Catch: java.lang.Throwable -> L7d
        L7d:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L7d
            throw r11     // Catch: java.lang.Throwable -> L80
        L80:
            r11 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L80
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.e.g.b(int, java.util.List, boolean):f.a.e.i");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.o.c());
        r6 = r3;
        r8.j -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r9, boolean r10, g.c r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            f.a.e.j r12 = r8.o
            r12.a(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L60
            monitor-enter(r8)
        L12:
            long r3 = r8.j     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 > 0) goto L30
            java.util.Map<java.lang.Integer, f.a.e.i> r3 = r8.c     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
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
            f.a.e.j r3 = r8.o     // Catch: java.lang.Throwable -> L56
            int r3 = r3.c()     // Catch: java.lang.Throwable -> L56
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L56
            long r4 = r8.j     // Catch: java.lang.Throwable -> L56
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L56
            long r4 = r4 - r6
            r8.j = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            long r12 = r12 - r6
            f.a.e.j r4 = r8.o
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
        throw new UnsupportedOperationException("Method not decompiled: f.a.e.g.a(int, boolean, g.c, long):void");
    }

    void a(long j) {
        this.j += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final int i, final f.a.e.b bVar) {
        try {
            this.t.execute(new f.a.b("OkHttp %s stream %d", new Object[]{this.f1463d, Integer.valueOf(i)}) { // from class: f.a.e.g.1
                @Override // f.a.b
                public void c() {
                    try {
                        g.this.b(i, bVar);
                    } catch (IOException unused) {
                        g.this.f();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i, f.a.e.b bVar) throws IOException {
        this.o.a(i, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final int i, final long j) {
        try {
            this.t.execute(new f.a.b("OkHttp Window Update %s stream %d", new Object[]{this.f1463d, Integer.valueOf(i)}) { // from class: f.a.e.g.2
                @Override // f.a.b
                public void c() {
                    try {
                        g.this.o.a(i, j);
                    } catch (IOException unused) {
                        g.this.f();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    final class c extends f.a.b {
        final boolean a;
        final int c;

        /* renamed from: d, reason: collision with root package name */
        final int f1481d;

        c(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", g.this.f1463d, Integer.valueOf(i), Integer.valueOf(i2));
            this.a = z;
            this.c = i;
            this.f1481d = i2;
        }

        @Override // f.a.b
        public void c() {
            g.this.a(this.a, this.c, this.f1481d);
        }
    }

    void a(boolean z, int i, int i2) {
        boolean z2;
        if (!z) {
            synchronized (this) {
                z2 = this.v;
                this.v = true;
            }
            if (z2) {
                f();
                return;
            }
        }
        try {
            this.o.a(z, i, i2);
        } catch (IOException unused) {
            f();
        }
    }

    public void b() throws IOException {
        this.o.b();
    }

    public void a(f.a.e.b bVar) throws IOException {
        synchronized (this.o) {
            synchronized (this) {
                if (this.f1466g) {
                    return;
                }
                this.f1466g = true;
                this.o.a(this.f1464e, bVar, f.a.c.a);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(f.a.e.b.NO_ERROR, f.a.e.b.CANCEL);
    }

    void a(f.a.e.b bVar, f.a.e.b bVar2) throws IOException {
        if (!r && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        i[] iVarArr = null;
        try {
            a(bVar);
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        synchronized (this) {
            if (!this.c.isEmpty()) {
                iVarArr = (i[]) this.c.values().toArray(new i[this.c.size()]);
                this.c.clear();
            }
        }
        if (iVarArr != null) {
            for (i iVar : iVarArr) {
                try {
                    iVar.a(bVar2);
                } catch (IOException e3) {
                    if (e != null) {
                        e = e3;
                    }
                }
            }
        }
        try {
            this.o.close();
        } catch (IOException e4) {
            if (e == null) {
                e = e4;
            }
        }
        try {
            this.n.close();
        } catch (IOException e5) {
            e = e5;
        }
        this.t.shutdown();
        this.u.shutdown();
        if (e != null) {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            a(f.a.e.b.PROTOCOL_ERROR, f.a.e.b.PROTOCOL_ERROR);
        } catch (IOException unused) {
        }
    }

    public void c() throws IOException {
        a(true);
    }

    void a(boolean z) throws IOException {
        if (z) {
            this.o.a();
            this.o.b(this.k);
            if (this.k.d() != 65535) {
                this.o.a(0, r6 - 65535);
            }
        }
        new Thread(this.p).start();
    }

    public synchronized boolean d() {
        return this.f1466g;
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        Socket a;
        String b;
        g.e c;

        /* renamed from: d, reason: collision with root package name */
        g.d f1476d;

        /* renamed from: e, reason: collision with root package name */
        b f1477e = b.f1480f;

        /* renamed from: f, reason: collision with root package name */
        l f1478f = l.a;

        /* renamed from: g, reason: collision with root package name */
        boolean f1479g;
        int h;

        public a(boolean z) {
            this.f1479g = z;
        }

        public a a(Socket socket, String str, g.e eVar, g.d dVar) {
            g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
            g.d dVar2 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
            this.a = socket;
            this.b = str;
            this.c = eVar2;
            this.f1476d = dVar2;
            return this;
        }

        public a a(b bVar) {
            this.f1477e = bVar;
            return this;
        }

        public a a(int i) {
            this.h = i;
            return this;
        }

        public g a() {
            return new g(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class d extends f.a.b implements h.b {
        final h a;

        @Override // f.a.e.h.b
        public void a() {
        }

        @Override // f.a.e.h.b
        public void a(int i, int i2, int i3, boolean z) {
        }

        d(h hVar) {
            super("OkHttp %s", g.this.f1463d);
            this.a = hVar;
        }

        @Override // f.a.b
        public void c() {
            g gVar;
            f.a.e.b bVar = f.a.e.b.INTERNAL_ERROR;
            f.a.e.b bVar2 = f.a.e.b.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.a.a(this);
                        do {
                        } while (this.a.a(false, (h.b) this));
                        bVar = f.a.e.b.NO_ERROR;
                        bVar2 = f.a.e.b.CANCEL;
                        gVar = g.this;
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    bVar = f.a.e.b.PROTOCOL_ERROR;
                    bVar2 = f.a.e.b.PROTOCOL_ERROR;
                    gVar = g.this;
                }
                gVar.a(bVar, bVar2);
                f.a.c.a(this.a);
            } catch (Throwable th) {
                try {
                    g.this.a(bVar, bVar2);
                } catch (IOException unused3) {
                }
                f.a.c.a(this.a);
                throw th;
            }
        }

        @Override // f.a.e.h.b
        public void a(boolean z, int i, g.e eVar, int i2) throws IOException {
            g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
            if (g.this.c(i)) {
                g.this.a(i, eVar2, i2, z);
                return;
            }
            i a = g.this.a(i);
            if (a == null) {
                g.this.a(i, f.a.e.b.PROTOCOL_ERROR);
                eVar2.h(i2);
            } else {
                a.a(eVar2, i2);
                if (z) {
                    a.i();
                }
            }
        }

        @Override // f.a.e.h.b
        public void a(boolean z, int i, int i2, List<f.a.e.c> list) {
            List<f.a.e.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            if (g.this.c(i)) {
                g.this.a(i, list2, z);
                return;
            }
            synchronized (g.this) {
                i a = g.this.a(i);
                if (a == null) {
                    if (g.this.f1466g) {
                        return;
                    }
                    if (i <= g.this.f1464e) {
                        return;
                    }
                    if (i % 2 == g.this.f1465f % 2) {
                        return;
                    }
                    final i iVar = new i(i, g.this, false, z, list2);
                    g.this.f1464e = i;
                    g.this.c.put(Integer.valueOf(i), iVar);
                    g.s.execute(new f.a.b("OkHttp %s stream %d", new Object[]{g.this.f1463d, Integer.valueOf(i)}) { // from class: f.a.e.g.d.1
                        @Override // f.a.b
                        public void c() {
                            try {
                                g.this.b.a(iVar);
                            } catch (IOException e2) {
                                f.a.g.f.c().a(4, "Http2Connection.Listener failure for " + g.this.f1463d, e2);
                                try {
                                    iVar.a(f.a.e.b.PROTOCOL_ERROR);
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

        @Override // f.a.e.h.b
        public void a(int i, f.a.e.b bVar) {
            if (g.this.c(i)) {
                g.this.c(i, bVar);
                return;
            }
            i b = g.this.b(i);
            if (b != null) {
                b.c(bVar);
            }
        }

        @Override // f.a.e.h.b
        public void a(boolean z, m mVar) {
            i[] iVarArr;
            long j;
            int i;
            synchronized (g.this) {
                int d2 = g.this.l.d();
                if (z) {
                    g.this.l.a();
                }
                g.this.l.a(mVar);
                a(mVar);
                int d3 = g.this.l.d();
                iVarArr = null;
                if (d3 == -1 || d3 == d2) {
                    j = 0;
                } else {
                    j = d3 - d2;
                    if (!g.this.m) {
                        g.this.a(j);
                        g.this.m = true;
                    }
                    if (!g.this.c.isEmpty()) {
                        iVarArr = (i[]) g.this.c.values().toArray(new i[g.this.c.size()]);
                    }
                }
                g.s.execute(new f.a.b("OkHttp %s settings", g.this.f1463d) { // from class: f.a.e.g.d.2
                    @Override // f.a.b
                    public void c() {
                        g.this.b.a(g.this);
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

        private void a(final m mVar) {
            try {
                g.this.t.execute(new f.a.b("OkHttp %s ACK Settings", new Object[]{g.this.f1463d}) { // from class: f.a.e.g.d.3
                    @Override // f.a.b
                    public void c() {
                        try {
                            g.this.o.a(mVar);
                        } catch (IOException unused) {
                            g.this.f();
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // f.a.e.h.b
        public void a(boolean z, int i, int i2) {
            if (!z) {
                try {
                    g.this.t.execute(new c(true, i, i2));
                } catch (RejectedExecutionException unused) {
                }
            } else {
                synchronized (g.this) {
                    g.this.v = false;
                    g.this.notifyAll();
                }
            }
        }

        @Override // f.a.e.h.b
        public void a(int i, f.a.e.b bVar, g.f fVar) {
            i[] iVarArr;
            fVar.g();
            synchronized (g.this) {
                iVarArr = (i[]) g.this.c.values().toArray(new i[g.this.c.size()]);
                g.this.f1466g = true;
            }
            for (i iVar : iVarArr) {
                if (iVar.a() > i && iVar.c()) {
                    iVar.c(f.a.e.b.REFUSED_STREAM);
                    g.this.b(iVar.a());
                }
            }
        }

        @Override // f.a.e.h.b
        public void a(int i, long j) {
            if (i == 0) {
                synchronized (g.this) {
                    g.this.j += j;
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

        @Override // f.a.e.h.b
        public void a(int i, int i2, List<f.a.e.c> list) {
            g.this.a(i2, (List<f.a.e.c>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        }
    }

    void a(int i, List<f.a.e.c> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        synchronized (this) {
            if (this.q.contains(Integer.valueOf(i))) {
                a(i, f.a.e.b.PROTOCOL_ERROR);
                return;
            }
            this.q.add(Integer.valueOf(i));
            try {
                this.u.execute(new f.a.b(this, "OkHttp %s Push Request[%s]", new Object[]{this.f1463d, Integer.valueOf(i)}, i, list2) { // from class: f.a.e.g.3
                    final /* synthetic */ int a;
                    final /* synthetic */ List c;

                    /* renamed from: d, reason: collision with root package name */
                    final /* synthetic */ g f1469d;

                    {
                        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
                        this.f1469d = this;
                        this.c = list3;
                    }

                    @Override // f.a.b
                    public void c() {
                        if (this.f1469d.h.a(this.a, this.c)) {
                            try {
                                this.f1469d.o.a(this.a, f.a.e.b.CANCEL);
                                synchronized (this.f1469d) {
                                    this.f1469d.q.remove(Integer.valueOf(this.a));
                                }
                            } catch (IOException unused) {
                            }
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    void a(int i, List<f.a.e.c> list, boolean z) {
        try {
            this.u.execute(new f.a.b(this, "OkHttp %s Push Headers[%s]", new Object[]{this.f1463d, Integer.valueOf(i)}, i, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), z) { // from class: f.a.e.g.4
                final /* synthetic */ int a;
                final /* synthetic */ List c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ boolean f1470d;

                /* renamed from: e, reason: collision with root package name */
                final /* synthetic */ g f1471e;

                {
                    List list2 = (List) ZeusTransformUtils.wrapperContextForParams(r7, List.class, "com.byted.broadcast.lite");
                    this.f1471e = this;
                    this.c = list2;
                    this.f1470d = z;
                }

                @Override // f.a.b
                public void c() {
                    boolean a2 = this.f1471e.h.a(this.a, this.c, this.f1470d);
                    if (a2) {
                        try {
                            this.f1471e.o.a(this.a, f.a.e.b.CANCEL);
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    if (a2 || this.f1470d) {
                        synchronized (this.f1471e) {
                            this.f1471e.q.remove(Integer.valueOf(this.a));
                        }
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    void a(final int i, g.e eVar, final int i2, final boolean z) throws IOException {
        g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        final g.c cVar = new g.c();
        long j = i2;
        eVar2.a(j);
        eVar2.a(cVar, j);
        if (cVar.b() != j) {
            throw new IOException(cVar.b() + " != " + i2);
        }
        this.u.execute(new f.a.b("OkHttp %s Push Data[%s]", new Object[]{this.f1463d, Integer.valueOf(i)}) { // from class: f.a.e.g.5
            @Override // f.a.b
            public void c() {
                try {
                    boolean a2 = g.this.h.a(i, cVar, i2, z);
                    if (a2) {
                        g.this.o.a(i, f.a.e.b.CANCEL);
                    }
                    if (a2 || z) {
                        synchronized (g.this) {
                            g.this.q.remove(Integer.valueOf(i));
                        }
                    }
                } catch (IOException unused) {
                }
            }
        });
    }

    void c(final int i, final f.a.e.b bVar) {
        this.u.execute(new f.a.b("OkHttp %s Push Reset[%s]", new Object[]{this.f1463d, Integer.valueOf(i)}) { // from class: f.a.e.g.6
            @Override // f.a.b
            public void c() {
                g.this.h.a(i, bVar);
                synchronized (g.this) {
                    g.this.q.remove(Integer.valueOf(i));
                }
            }
        });
    }
}
