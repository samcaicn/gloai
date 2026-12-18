package o.l0.k;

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
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import o.l0.k.f;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;

/* compiled from: Http2Connection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d implements Closeable {
    public static final ExecutorService y = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), o.l0.e.H("OkHttp Http2Connection", true));
    public final boolean a;
    public final j b;
    public final String d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f377f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f378g;

    /* renamed from: h, reason: collision with root package name */
    public final ScheduledExecutorService f379h;

    /* renamed from: i, reason: collision with root package name */
    public final ExecutorService f380i;

    /* renamed from: j, reason: collision with root package name */
    public final o.l0.k.j f381j;

    /* renamed from: r, reason: collision with root package name */
    public long f389r;

    /* renamed from: t, reason: collision with root package name */
    public final o.l0.k.k f391t;
    public final Socket u;
    public final o.l0.k.h v;
    public final l w;
    public final Set<Integer> x;
    public final Map<Integer, o.l0.k.g> c = new LinkedHashMap();

    /* renamed from: k, reason: collision with root package name */
    public long f382k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f383l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f384m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f385n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f386o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f387p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f388q = 0;

    /* renamed from: s, reason: collision with root package name */
    public o.l0.k.k f390s = new o.l0.k.k();

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends o.l0.d {
        public final /* synthetic */ int b;
        public final /* synthetic */ ErrorCode c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, int i2, ErrorCode errorCode) {
            super(str, objArr);
            this.b = i2;
            this.c = errorCode;
        }

        @Override // o.l0.d
        public void k() {
            try {
                d.this.o0(this.b, this.c);
            } catch (IOException e) {
                d.this.T(e);
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b extends o.l0.d {
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, int i2, long j2) {
            super(str, objArr);
            this.b = i2;
            this.c = j2;
        }

        @Override // o.l0.d
        public void k() {
            try {
                d.this.v.T(this.b, this.c);
            } catch (IOException e) {
                d.this.T(e);
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c extends o.l0.d {
        public c(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // o.l0.d
        public void k() {
            d.this.n0(false, 2, 0);
        }
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: o.l0.k.d$d, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0039d extends o.l0.d {
        public final /* synthetic */ int b;
        public final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0039d(String str, Object[] objArr, int i2, List list) {
            super(str, objArr);
            this.b = i2;
            this.c = list;
        }

        @Override // o.l0.d
        public void k() {
            if (d.this.f381j.a(this.b, this.c)) {
                try {
                    d.this.v.R(this.b, ErrorCode.CANCEL);
                    synchronized (d.this) {
                        d.this.x.remove(Integer.valueOf(this.b));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class e extends o.l0.d {
        public final /* synthetic */ int b;
        public final /* synthetic */ List c;
        public final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, int i2, List list, boolean z) {
            super(str, objArr);
            this.b = i2;
            this.c = list;
            this.d = z;
        }

        @Override // o.l0.d
        public void k() {
            boolean b = d.this.f381j.b(this.b, this.c, this.d);
            if (b) {
                try {
                    d.this.v.R(this.b, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (b || this.d) {
                synchronized (d.this) {
                    d.this.x.remove(Integer.valueOf(this.b));
                }
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class f extends o.l0.d {
        public final /* synthetic */ int b;
        public final /* synthetic */ p.c c;
        public final /* synthetic */ int d;
        public final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Object[] objArr, int i2, p.c cVar, int i3, boolean z) {
            super(str, objArr);
            this.b = i2;
            this.c = cVar;
            this.d = i3;
            this.e = z;
        }

        @Override // o.l0.d
        public void k() {
            try {
                boolean d = d.this.f381j.d(this.b, this.c, this.d, this.e);
                if (d) {
                    d.this.v.R(this.b, ErrorCode.CANCEL);
                }
                if (d || this.e) {
                    synchronized (d.this) {
                        d.this.x.remove(Integer.valueOf(this.b));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class g extends o.l0.d {
        public final /* synthetic */ int b;
        public final /* synthetic */ ErrorCode c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Object[] objArr, int i2, ErrorCode errorCode) {
            super(str, objArr);
            this.b = i2;
            this.c = errorCode;
        }

        @Override // o.l0.d
        public void k() {
            d.this.f381j.c(this.b, this.c);
            synchronized (d.this) {
                d.this.x.remove(Integer.valueOf(this.b));
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class h {
        public Socket a;
        public String b;
        public p.e c;
        public p.d d;
        public j e = j.a;

        /* renamed from: f, reason: collision with root package name */
        public o.l0.k.j f393f = o.l0.k.j.a;

        /* renamed from: g, reason: collision with root package name */
        public boolean f394g;

        /* renamed from: h, reason: collision with root package name */
        public int f395h;

        public h(boolean z) {
            this.f394g = z;
        }

        public d a() {
            return new d(this);
        }

        public h b(j jVar) {
            this.e = jVar;
            return this;
        }

        public h c(int i2) {
            this.f395h = i2;
            return this;
        }

        public h d(Socket socket, String str, p.e eVar, p.d dVar) {
            this.a = socket;
            this.b = str;
            this.c = eVar;
            this.d = dVar;
            return this;
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class i extends o.l0.d {
        public i() {
            super("OkHttp %s ping", d.this.d);
        }

        @Override // o.l0.d
        public void k() {
            boolean z;
            synchronized (d.this) {
                if (d.this.f383l < d.this.f382k) {
                    z = true;
                } else {
                    d.L(d.this);
                    z = false;
                }
            }
            if (z) {
                d.this.T(null);
            } else {
                d.this.n0(false, 1, 0);
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class j {
        public static final j a = new a();

        /* compiled from: Http2Connection.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class a extends j {
            @Override // o.l0.k.d.j
            public void b(o.l0.k.g gVar) {
                gVar.d(ErrorCode.REFUSED_STREAM, null);
            }
        }

        public void a(d dVar) {
        }

        public abstract void b(o.l0.k.g gVar);
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class k extends o.l0.d {
        public final boolean b;
        public final int c;
        public final int d;

        public k(boolean z, int i2, int i3) {
            super("OkHttp %s ping %08x%08x", d.this.d, Integer.valueOf(i2), Integer.valueOf(i3));
            this.b = z;
            this.c = i2;
            this.d = i3;
        }

        @Override // o.l0.d
        public void k() {
            d.this.n0(this.b, this.c, this.d);
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class l extends o.l0.d implements glide.b {
        public final o.l0.k.f b;

        /* compiled from: Http2Connection.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class a extends o.l0.d {
            public final /* synthetic */ o.l0.k.g b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object[] objArr, o.l0.k.g gVar) {
                super(str, objArr);
                this.b = gVar;
            }

            @Override // o.l0.d
            public void k() {
                try {
                    d.this.b.b(this.b);
                } catch (IOException e) {
                    o.l0.m.f.l().t(4, "Http2Connection.Listener failure for " + d.this.d, e);
                    try {
                        this.b.d(ErrorCode.PROTOCOL_ERROR, e);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* compiled from: Http2Connection.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class b extends o.l0.d {
            public final /* synthetic */ boolean b;
            public final /* synthetic */ o.l0.k.k c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object[] objArr, boolean z, o.l0.k.k kVar) {
                super(str, objArr);
                this.b = z;
                this.c = kVar;
            }

            @Override // o.l0.d
            public void k() {
                l.this.l(this.b, this.c);
            }
        }

        /* compiled from: Http2Connection.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class c extends o.l0.d {
            public c(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // o.l0.d
            public void k() {
                d dVar = d.this;
                dVar.b.a(dVar);
            }
        }

        public l(o.l0.k.f fVar) {
            super("OkHttp %s", d.this.d);
            this.b = fVar;
        }

        @Override // o.l0.k.f.b
        public void a() {
        }

        @Override // o.l0.k.f.b
        public void b(boolean z, o.l0.k.k kVar) {
            try {
                d.this.f379h.execute(new b("OkHttp %s ACK Settings", new Object[]{d.this.d}, z, kVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // o.l0.k.f.b
        public void c(boolean z, int i2, int i3, List<o.l0.k.a> list) {
            if (d.this.e0(i2)) {
                d.this.b0(i2, list, z);
                return;
            }
            synchronized (d.this) {
                o.l0.k.g U = d.this.U(i2);
                if (U == null) {
                    if (d.this.f378g) {
                        return;
                    }
                    d dVar = d.this;
                    if (i2 <= dVar.e) {
                        return;
                    }
                    if (i2 % 2 == dVar.f377f % 2) {
                        return;
                    }
                    o.l0.k.g gVar = new o.l0.k.g(i2, d.this, false, z, o.l0.e.J(list));
                    d dVar2 = d.this;
                    dVar2.e = i2;
                    dVar2.c.put(Integer.valueOf(i2), gVar);
                    d.y.execute(new a("OkHttp %s stream %d", new Object[]{d.this.d, Integer.valueOf(i2)}, gVar));
                    return;
                }
                U.n(o.l0.e.J(list), z);
            }
        }

        @Override // o.l0.k.f.b
        public void d(int i2, long j2) {
            if (i2 == 0) {
                synchronized (d.this) {
                    d dVar = d.this;
                    dVar.f389r += j2;
                    dVar.notifyAll();
                }
                return;
            }
            o.l0.k.g U = d.this.U(i2);
            if (U != null) {
                synchronized (U) {
                    U.a(j2);
                }
            }
        }

        @Override // o.l0.k.f.b
        public void e(boolean z, int i2, p.e eVar, int i3) {
            if (d.this.e0(i2)) {
                d.this.Z(i2, eVar, i3, z);
                return;
            }
            o.l0.k.g U = d.this.U(i2);
            if (U == null) {
                d.this.p0(i2, ErrorCode.PROTOCOL_ERROR);
                long j2 = i3;
                d.this.k0(j2);
                eVar.skip(j2);
                return;
            }
            U.m(eVar, i3);
            if (z) {
                U.n(o.l0.e.c, true);
            }
        }

        @Override // o.l0.k.f.b
        public void f(boolean z, int i2, int i3) {
            if (z) {
                synchronized (d.this) {
                    try {
                        if (i2 == 1) {
                            d.d(d.this);
                        } else if (i2 == 2) {
                            d.Q(d.this);
                        } else if (i2 == 3) {
                            d.R(d.this);
                            d.this.notifyAll();
                        }
                    } finally {
                    }
                }
                return;
            }
            try {
                d.this.f379h.execute(new k(true, i2, i3));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // o.l0.k.f.b
        public void g(int i2, int i3, int i4, boolean z) {
        }

        @Override // o.l0.k.f.b
        public void h(int i2, ErrorCode errorCode) {
            if (d.this.e0(i2)) {
                d.this.d0(i2, errorCode);
                return;
            }
            o.l0.k.g f0 = d.this.f0(i2);
            if (f0 != null) {
                f0.o(errorCode);
            }
        }

        @Override // o.l0.k.f.b
        public void i(int i2, int i3, List<o.l0.k.a> list) {
            d.this.c0(i3, list);
        }

        @Override // o.l0.k.f.b
        public void j(int i2, ErrorCode errorCode, ByteString byteString) {
            o.l0.k.g[] gVarArr;
            byteString.size();
            synchronized (d.this) {
                gVarArr = (o.l0.k.g[]) d.this.c.values().toArray(new o.l0.k.g[d.this.c.size()]);
                d.this.f378g = true;
            }
            for (o.l0.k.g gVar : gVarArr) {
                if (gVar.g() > i2 && gVar.j()) {
                    gVar.o(ErrorCode.REFUSED_STREAM);
                    d.this.f0(gVar.g());
                }
            }
        }

        @Override // o.l0.d
        public void k() {
            ErrorCode errorCode;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.b.d(this);
                    do {
                    } while (this.b.c(false, this));
                    errorCode = ErrorCode.NO_ERROR;
                    try {
                        d.this.S(errorCode, ErrorCode.CANCEL, null);
                    } catch (IOException e2) {
                        e = e2;
                        ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                        errorCode = d.this;
                        errorCode.S(errorCode3, errorCode3, e);
                        errorCode2 = this.b;
                        o.l0.e.f(errorCode2);
                    }
                } catch (Throwable th) {
                    th = th;
                    d.this.S(errorCode, errorCode2, e);
                    o.l0.e.f(this.b);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode2;
                d.this.S(errorCode, errorCode2, e);
                o.l0.e.f(this.b);
                throw th;
            }
            errorCode2 = this.b;
            o.l0.e.f(errorCode2);
        }

        public void l(boolean z, o.l0.k.k kVar) {
            o.l0.k.g[] gVarArr;
            long j2;
            synchronized (d.this.v) {
                synchronized (d.this) {
                    int d = d.this.f391t.d();
                    if (z) {
                        d.this.f391t.a();
                    }
                    d.this.f391t.h(kVar);
                    int d2 = d.this.f391t.d();
                    gVarArr = null;
                    if (d2 == -1 || d2 == d) {
                        j2 = 0;
                    } else {
                        j2 = d2 - d;
                        if (!d.this.c.isEmpty()) {
                            gVarArr = (o.l0.k.g[]) d.this.c.values().toArray(new o.l0.k.g[d.this.c.size()]);
                        }
                    }
                }
                try {
                    d dVar = d.this;
                    dVar.v.a(dVar.f391t);
                } catch (IOException e) {
                    d.this.T(e);
                }
            }
            if (gVarArr != null) {
                for (o.l0.k.g gVar : gVarArr) {
                    synchronized (gVar) {
                        gVar.a(j2);
                    }
                }
            }
            d.y.execute(new c("OkHttp %s settings", d.this.d));
        }
    }

    public d(h hVar) {
        o.l0.k.k kVar = new o.l0.k.k();
        this.f391t = kVar;
        this.x = new LinkedHashSet();
        this.f381j = hVar.f393f;
        boolean z = hVar.f394g;
        this.a = z;
        this.b = hVar.e;
        int i2 = z ? 1 : 2;
        this.f377f = i2;
        if (z) {
            this.f377f = i2 + 2;
        }
        if (z) {
            this.f390s.i(7, 16777216);
        }
        String str = hVar.b;
        this.d = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, o.l0.e.H(o.l0.e.p("OkHttp %s Writer", str), false));
        this.f379h = scheduledThreadPoolExecutor;
        if (hVar.f395h != 0) {
            i iVar = new i();
            int i3 = hVar.f395h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(iVar, i3, i3, TimeUnit.MILLISECONDS);
        }
        this.f380i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), o.l0.e.H(o.l0.e.p("OkHttp %s Push Observer", str), true));
        kVar.i(7, 65535);
        kVar.i(5, 16384);
        this.f389r = kVar.d();
        this.u = hVar.a;
        this.v = new o.l0.k.h(hVar.d, z);
        this.w = new l(new o.l0.k.f(hVar.c, z));
    }

    public static /* synthetic */ long L(d dVar) {
        long j2 = dVar.f382k;
        dVar.f382k = 1 + j2;
        return j2;
    }

    public static /* synthetic */ long Q(d dVar) {
        long j2 = dVar.f385n;
        dVar.f385n = 1 + j2;
        return j2;
    }

    public static /* synthetic */ long R(d dVar) {
        long j2 = dVar.f386o;
        dVar.f386o = 1 + j2;
        return j2;
    }

    public static /* synthetic */ long d(d dVar) {
        long j2 = dVar.f383l;
        dVar.f383l = 1 + j2;
        return j2;
    }

    public void S(ErrorCode errorCode, ErrorCode errorCode2, @Nullable IOException iOException) {
        try {
            h0(errorCode);
        } catch (IOException unused) {
        }
        o.l0.k.g[] gVarArr = null;
        synchronized (this) {
            if (!this.c.isEmpty()) {
                gVarArr = (o.l0.k.g[]) this.c.values().toArray(new o.l0.k.g[this.c.size()]);
                this.c.clear();
            }
        }
        if (gVarArr != null) {
            for (o.l0.k.g gVar : gVarArr) {
                try {
                    gVar.d(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.v.close();
        } catch (IOException unused3) {
        }
        try {
            this.u.close();
        } catch (IOException unused4) {
        }
        this.f379h.shutdown();
        this.f380i.shutdown();
    }

    public final void T(@Nullable IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        S(errorCode, errorCode, iOException);
    }

    public synchronized o.l0.k.g U(int i2) {
        return this.c.get(Integer.valueOf(i2));
    }

    public synchronized boolean V(long j2) {
        if (this.f378g) {
            return false;
        }
        if (this.f385n < this.f384m) {
            if (j2 >= this.f387p) {
                return false;
            }
        }
        return true;
    }

    public synchronized int W() {
        return this.f391t.e(Integer.MAX_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041 A[Catch: all -> 0x0073, TryCatch #0 {, blocks: (B:6:0x0007, B:8:0x000e, B:9:0x0013, B:11:0x0017, B:13:0x0029, B:15:0x0031, B:19:0x003b, B:21:0x0041, B:22:0x004a, B:36:0x006d, B:37:0x0072), top: B:5:0x0007, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o.l0.k.g X(int r11, java.util.List<o.l0.k.a> r12, boolean r13) {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            o.l0.k.h r7 = r10.v
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L76
            int r0 = r10.f377f     // Catch: java.lang.Throwable -> L73
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L13
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: java.lang.Throwable -> L73
            r10.h0(r0)     // Catch: java.lang.Throwable -> L73
        L13:
            boolean r0 = r10.f378g     // Catch: java.lang.Throwable -> L73
            if (r0 != 0) goto L6d
            int r8 = r10.f377f     // Catch: java.lang.Throwable -> L73
            int r0 = r8 + 2
            r10.f377f = r0     // Catch: java.lang.Throwable -> L73
            o.l0.k.g r9 = new o.l0.k.g     // Catch: java.lang.Throwable -> L73
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L73
            if (r13 == 0) goto L3a
            long r0 = r10.f389r     // Catch: java.lang.Throwable -> L73
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L3a
            long r0 = r9.b     // Catch: java.lang.Throwable -> L73
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L38
            goto L3a
        L38:
            r13 = 0
            goto L3b
        L3a:
            r13 = 1
        L3b:
            boolean r0 = r9.k()     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L4a
            java.util.Map<java.lang.Integer, o.l0.k.g> r0 = r10.c     // Catch: java.lang.Throwable -> L73
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L73
            r0.put(r1, r9)     // Catch: java.lang.Throwable -> L73
        L4a:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L73
            if (r11 != 0) goto L53
            o.l0.k.h r11 = r10.v     // Catch: java.lang.Throwable -> L76
            r11.N(r6, r8, r12)     // Catch: java.lang.Throwable -> L76
            goto L5c
        L53:
            boolean r0 = r10.a     // Catch: java.lang.Throwable -> L76
            if (r0 != 0) goto L65
            o.l0.k.h r0 = r10.v     // Catch: java.lang.Throwable -> L76
            r0.Q(r11, r8, r12)     // Catch: java.lang.Throwable -> L76
        L5c:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L76
            if (r13 == 0) goto L64
            o.l0.k.h r11 = r10.v
            r11.flush()
        L64:
            return r9
        L65:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L76
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L76
            throw r11     // Catch: java.lang.Throwable -> L76
        L6d:
            okhttp3.internal.http2.ConnectionShutdownException r11 = new okhttp3.internal.http2.ConnectionShutdownException     // Catch: java.lang.Throwable -> L73
            r11.<init>()     // Catch: java.lang.Throwable -> L73
            throw r11     // Catch: java.lang.Throwable -> L73
        L73:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L73
            throw r11     // Catch: java.lang.Throwable -> L76
        L76:
            r11 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L76
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: o.l0.k.d.X(int, java.util.List, boolean):o.l0.k.g");
    }

    public o.l0.k.g Y(List<o.l0.k.a> list, boolean z) {
        return X(0, list, z);
    }

    public void Z(int i2, p.e eVar, int i3, boolean z) {
        p.c cVar = new p.c();
        long j2 = i3;
        eVar.F(j2);
        eVar.b(cVar, j2);
        if (cVar.e0() == j2) {
            a0(new f("OkHttp %s Push Data[%s]", new Object[]{this.d, Integer.valueOf(i2)}, i2, cVar, i3, z));
            return;
        }
        throw new IOException(cVar.e0() + " != " + i3);
    }

    public final synchronized void a0(o.l0.d dVar) {
        if (!this.f378g) {
            this.f380i.execute(dVar);
        }
    }

    public void b0(int i2, List<o.l0.k.a> list, boolean z) {
        try {
            a0(new e("OkHttp %s Push Headers[%s]", new Object[]{this.d, Integer.valueOf(i2)}, i2, list, z));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void c0(int i2, List<o.l0.k.a> list) {
        synchronized (this) {
            if (this.x.contains(Integer.valueOf(i2))) {
                p0(i2, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.x.add(Integer.valueOf(i2));
            try {
                a0(new C0039d("OkHttp %s Push Request[%s]", new Object[]{this.d, Integer.valueOf(i2)}, i2, list));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        S(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public void d0(int i2, ErrorCode errorCode) {
        a0(new g("OkHttp %s Push Reset[%s]", new Object[]{this.d, Integer.valueOf(i2)}, i2, errorCode));
    }

    public boolean e0(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    public synchronized o.l0.k.g f0(int i2) {
        o.l0.k.g remove;
        remove = this.c.remove(Integer.valueOf(i2));
        notifyAll();
        return remove;
    }

    public void flush() {
        this.v.flush();
    }

    public void g0() {
        synchronized (this) {
            long j2 = this.f385n;
            long j3 = this.f384m;
            if (j2 < j3) {
                return;
            }
            this.f384m = j3 + 1;
            this.f387p = System.nanoTime() + 1000000000;
            try {
                this.f379h.execute(new c("OkHttp %s ping", this.d));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public void h0(ErrorCode errorCode) {
        synchronized (this.v) {
            synchronized (this) {
                if (this.f378g) {
                    return;
                }
                this.f378g = true;
                this.v.M(this.e, errorCode, o.l0.e.a);
            }
        }
    }

    public void i0() {
        j0(true);
    }

    public void j0(boolean z) {
        if (z) {
            this.v.c();
            this.v.S(this.f390s);
            if (this.f390s.d() != 65535) {
                this.v.T(0, r6 - 65535);
            }
        }
        new Thread(this.w).start();
    }

    public synchronized void k0(long j2) {
        long j3 = this.f388q + j2;
        this.f388q = j3;
        if (j3 >= this.f390s.d() / 2) {
            q0(0, this.f388q);
            this.f388q = 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.v.O());
        r6 = r3;
        r8.f389r -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l0(int r9, boolean r10, p.c r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            o.l0.k.h r12 = r8.v
            r12.d(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L67
            monitor-enter(r8)
        L12:
            long r3 = r8.f389r     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 > 0) goto L30
            java.util.Map<java.lang.Integer, o.l0.k.g> r3 = r8.c     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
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
            o.l0.k.h r3 = r8.v     // Catch: java.lang.Throwable -> L56
            int r3 = r3.O()     // Catch: java.lang.Throwable -> L56
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L56
            long r4 = r8.f389r     // Catch: java.lang.Throwable -> L56
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L56
            long r4 = r4 - r6
            r8.f389r = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            long r12 = r12 - r6
            o.l0.k.h r4 = r8.v
            if (r10 == 0) goto L51
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L51
            r5 = 1
            goto L52
        L51:
            r5 = 0
        L52:
            r4.d(r5, r9, r11, r3)
            goto Ld
        L56:
            r9 = move-exception
            goto L65
        L58:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L56
            r9.interrupt()     // Catch: java.lang.Throwable -> L56
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L56
            r9.<init>()     // Catch: java.lang.Throwable -> L56
            throw r9     // Catch: java.lang.Throwable -> L56
        L65:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            throw r9
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.l0.k.d.l0(int, boolean, p.c, long):void");
    }

    public void m0(int i2, boolean z, List<o.l0.k.a> list) {
        this.v.N(z, i2, list);
    }

    public void n0(boolean z, int i2, int i3) {
        try {
            this.v.P(z, i2, i3);
        } catch (IOException e2) {
            T(e2);
        }
    }

    public void o0(int i2, ErrorCode errorCode) {
        this.v.R(i2, errorCode);
    }

    public void p0(int i2, ErrorCode errorCode) {
        try {
            this.f379h.execute(new a("OkHttp %s stream %d", new Object[]{this.d, Integer.valueOf(i2)}, i2, errorCode));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void q0(int i2, long j2) {
        try {
            this.f379h.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.d, Integer.valueOf(i2)}, i2, j2));
        } catch (RejectedExecutionException unused) {
        }
    }
}
