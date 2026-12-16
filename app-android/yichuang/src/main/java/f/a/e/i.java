package f.a.e;

import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.r;
import g.s;
import g.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: Http2Stream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class i {
    static final /* synthetic */ boolean i = true;
    long a;
    long b;
    final int c;

    /* renamed from: d, reason: collision with root package name */
    final g f1488d;

    /* renamed from: e, reason: collision with root package name */
    final a f1489e;

    /* renamed from: f, reason: collision with root package name */
    final c f1490f;

    /* renamed from: g, reason: collision with root package name */
    final c f1491g;
    f.a.e.b h;
    private final List<f.a.e.c> j;
    private List<f.a.e.c> k;
    private boolean l;
    private final b m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(int i2, g gVar, boolean z, boolean z2, List<f.a.e.c> list) {
        List<f.a.e.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.a = 0L;
        this.f1490f = new c();
        this.f1491g = new c();
        this.h = null;
        Objects.requireNonNull(gVar, "connection == null");
        Objects.requireNonNull(list2, "requestHeaders == null");
        this.c = i2;
        this.f1488d = gVar;
        this.b = gVar.l.d();
        b bVar = new b(gVar.k.d());
        this.m = bVar;
        a aVar = new a();
        this.f1489e = aVar;
        bVar.b = z2;
        aVar.b = z;
        this.j = list2;
    }

    public int a() {
        return this.c;
    }

    public synchronized boolean b() {
        if (this.h != null) {
            return false;
        }
        if ((this.m.b || this.m.a) && (this.f1489e.b || this.f1489e.a)) {
            if (this.l) {
                return false;
            }
        }
        return true;
    }

    public boolean c() {
        return this.f1488d.a == ((this.c & 1) == 1);
    }

    public synchronized List<f.a.e.c> d() throws IOException {
        List<f.a.e.c> list;
        if (!c()) {
            throw new IllegalStateException("servers cannot read response headers");
        }
        this.f1490f.c();
        while (this.k == null && this.h == null) {
            try {
                l();
            } catch (Throwable th) {
                this.f1490f.b();
                throw th;
            }
        }
        this.f1490f.b();
        list = this.k;
        if (list != null) {
            this.k = null;
        } else {
            throw new n(this.h);
        }
        return list;
    }

    public t e() {
        return this.f1490f;
    }

    public t f() {
        return this.f1491g;
    }

    public s g() {
        return this.m;
    }

    public r h() {
        synchronized (this) {
            if (!this.l && !c()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f1489e;
    }

    public void a(f.a.e.b bVar) throws IOException {
        if (d(bVar)) {
            this.f1488d.b(this.c, bVar);
        }
    }

    public void b(f.a.e.b bVar) {
        if (d(bVar)) {
            this.f1488d.a(this.c, bVar);
        }
    }

    private boolean d(f.a.e.b bVar) {
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.h != null) {
                return false;
            }
            if (this.m.b && this.f1489e.b) {
                return false;
            }
            this.h = bVar;
            notifyAll();
            this.f1488d.b(this.c);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(List<f.a.e.c> list) {
        boolean z;
        List<f.a.e.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = true;
            this.l = true;
            if (this.k == null) {
                this.k = list2;
                z = b();
                notifyAll();
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.k);
                arrayList.add(null);
                arrayList.addAll(list2);
                this.k = arrayList;
            }
        }
        if (z) {
            return;
        }
        this.f1488d.b(this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(g.e eVar, int i2) throws IOException {
        g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.m.a(eVar2, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        boolean b2;
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.m.b = true;
            b2 = b();
            notifyAll();
        }
        if (b2) {
            return;
        }
        this.f1488d.b(this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c(f.a.e.b bVar) {
        if (this.h == null) {
            this.h = bVar;
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http2Stream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class b implements s {
        static final /* synthetic */ boolean c = true;
        boolean a;
        boolean b;

        /* renamed from: e, reason: collision with root package name */
        private final g.c f1495e = new g.c();

        /* renamed from: f, reason: collision with root package name */
        private final g.c f1496f = new g.c();

        /* renamed from: g, reason: collision with root package name */
        private final long f1497g;

        b(long j) {
            this.f1497g = j;
        }

        @Override // g.s
        public long a(g.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            synchronized (i.this) {
                b();
                c();
                if (this.f1496f.b() == 0) {
                    return -1L;
                }
                g.c cVar2 = this.f1496f;
                long a = cVar2.a(cVar, Math.min(j, cVar2.b()));
                i.this.a += a;
                if (i.this.a >= i.this.f1488d.k.d() / 2) {
                    i.this.f1488d.a(i.this.c, i.this.a);
                    i.this.a = 0L;
                }
                synchronized (i.this.f1488d) {
                    i.this.f1488d.i += a;
                    if (i.this.f1488d.i >= i.this.f1488d.k.d() / 2) {
                        i.this.f1488d.a(0, i.this.f1488d.i);
                        i.this.f1488d.i = 0L;
                    }
                }
                return a;
            }
        }

        private void b() throws IOException {
            i.this.f1490f.c();
            while (this.f1496f.b() == 0 && !this.b && !this.a && i.this.h == null) {
                try {
                    i.this.l();
                } finally {
                    i.this.f1490f.b();
                }
            }
        }

        void a(g.e eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
            if (!c && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (i.this) {
                    z = this.b;
                    z2 = true;
                    z3 = this.f1496f.b() + j > this.f1497g;
                }
                if (z3) {
                    eVar2.h(j);
                    i.this.b(f.a.e.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    eVar2.h(j);
                    return;
                }
                long a = eVar2.a(this.f1495e, j);
                if (a == -1) {
                    throw new EOFException();
                }
                j -= a;
                synchronized (i.this) {
                    if (this.f1496f.b() != 0) {
                        z2 = false;
                    }
                    this.f1496f.a(this.f1495e);
                    if (z2) {
                        i.this.notifyAll();
                    }
                }
            }
        }

        @Override // g.s
        public t a() {
            return i.this.f1490f;
        }

        @Override // g.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (i.this) {
                this.a = true;
                this.f1496f.v();
                i.this.notifyAll();
            }
            i.this.j();
        }

        private void c() throws IOException {
            if (this.a) {
                throw new IOException("stream closed");
            }
            if (i.this.h != null) {
                throw new n(i.this.h);
            }
        }
    }

    void j() throws IOException {
        boolean z;
        boolean b2;
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.m.b && this.m.a && (this.f1489e.b || this.f1489e.a);
            b2 = b();
        }
        if (z) {
            a(f.a.e.b.CANCEL);
        } else {
            if (b2) {
                return;
            }
            this.f1488d.b(this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class a implements r {
        static final /* synthetic */ boolean c = true;
        boolean a;
        boolean b;

        /* renamed from: e, reason: collision with root package name */
        private final g.c f1493e = new g.c();

        a() {
        }

        @Override // g.r
        public void a_(g.c cVar, long j) throws IOException {
            if (!c && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            this.f1493e.a_(cVar, j);
            while (this.f1493e.b() >= DownloadConstants.MK_DIR_MIN_SPACE) {
                a(false);
            }
        }

        private void a(boolean z) throws IOException {
            long min;
            synchronized (i.this) {
                i.this.f1491g.c();
                while (i.this.b <= 0 && !this.b && !this.a && i.this.h == null) {
                    try {
                        i.this.l();
                    } finally {
                    }
                }
                i.this.f1491g.b();
                i.this.k();
                min = Math.min(i.this.b, this.f1493e.b());
                i.this.b -= min;
            }
            i.this.f1491g.c();
            try {
                i.this.f1488d.a(i.this.c, z && min == this.f1493e.b(), this.f1493e, min);
            } finally {
            }
        }

        @Override // g.r, java.io.Flushable
        public void flush() throws IOException {
            if (!c && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                i.this.k();
            }
            while (this.f1493e.b() > 0) {
                a(false);
                i.this.f1488d.b();
            }
        }

        @Override // g.r
        public t a() {
            return i.this.f1491g;
        }

        @Override // g.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!c && Thread.holdsLock(i.this)) {
                throw new AssertionError();
            }
            synchronized (i.this) {
                if (this.a) {
                    return;
                }
                if (!i.this.f1489e.b) {
                    if (this.f1493e.b() > 0) {
                        while (this.f1493e.b() > 0) {
                            a(true);
                        }
                    } else {
                        i.this.f1488d.a(i.this.c, true, (g.c) null, 0L);
                    }
                }
                synchronized (i.this) {
                    this.a = true;
                }
                i.this.f1488d.b();
                i.this.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        this.b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    void k() throws IOException {
        if (this.f1489e.a) {
            throw new IOException("stream closed");
        }
        if (this.f1489e.b) {
            throw new IOException("stream finished");
        }
        if (this.h != null) {
            throw new n(this.h);
        }
    }

    void l() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class c extends g.a {
        c() {
        }

        @Override // g.a
        public void a() {
            i.this.b(f.a.e.b.CANCEL);
        }

        @Override // g.a
        public IOException a(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public void b() throws IOException {
            if (Y_()) {
                throw a((IOException) null);
            }
        }
    }
}
