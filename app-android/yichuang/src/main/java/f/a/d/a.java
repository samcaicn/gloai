package f.a.d;

import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.a.b.g;
import f.a.c.h;
import f.a.c.i;
import f.a.c.k;
import f.aa;
import f.ac;
import f.ad;
import f.s;
import f.t;
import f.x;
import g.l;
import g.r;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: Http1Codec.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a implements f.a.c.c {
    final x a;
    final g b;
    final g.e c;

    /* renamed from: d, reason: collision with root package name */
    final g.d f1430d;

    /* renamed from: e, reason: collision with root package name */
    int f1431e;

    /* renamed from: f, reason: collision with root package name */
    private long f1432f;

    public a(x xVar, g gVar, g.e eVar, g.d dVar) {
        g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        g.d dVar2 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
        this.f1431e = 0;
        this.f1432f = 262144L;
        this.a = xVar;
        this.b = gVar;
        this.c = eVar2;
        this.f1430d = dVar2;
    }

    @Override // f.a.c.c
    public r a(aa aaVar, long j) {
        if (DownloadUtils.VALUE_CHUNKED.equalsIgnoreCase(aaVar.b(DownloadUtils.TRANSFER_ENCODING))) {
            return e();
        }
        if (j != -1) {
            return a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // f.a.c.c
    public void c() {
        f.a.b.c c2 = this.b.c();
        if (c2 != null) {
            c2.c();
        }
    }

    @Override // f.a.c.c
    public void a(aa aaVar) throws IOException {
        a(aaVar.c(), i.a(aaVar, this.b.c().a().b().type()));
    }

    @Override // f.a.c.c
    public ad a(ac acVar) throws IOException {
        this.b.c.responseBodyStart(this.b.b);
        String a = acVar.a(DownloadUtils.CONTENT_TYPE);
        if (!f.a.c.e.c(acVar)) {
            return new h(a, 0L, l.a(b(0L)));
        }
        if (DownloadUtils.VALUE_CHUNKED.equalsIgnoreCase(acVar.a(DownloadUtils.TRANSFER_ENCODING))) {
            return new h(a, -1L, l.a(a(acVar.a().a())));
        }
        long a2 = f.a.c.e.a(acVar);
        if (a2 != -1) {
            return new h(a, a2, l.a(b(a2)));
        }
        return new h(a, -1L, l.a(f()));
    }

    @Override // f.a.c.c
    public void a() throws IOException {
        this.f1430d.flush();
    }

    @Override // f.a.c.c
    public void b() throws IOException {
        this.f1430d.flush();
    }

    public void a(s sVar, String str) throws IOException {
        if (this.f1431e != 0) {
            throw new IllegalStateException("state: " + this.f1431e);
        }
        this.f1430d.b(str).b("\r\n");
        int a = sVar.a();
        for (int i = 0; i < a; i++) {
            this.f1430d.b(sVar.a(i)).b(": ").b(sVar.b(i)).b("\r\n");
        }
        this.f1430d.b("\r\n");
        this.f1431e = 1;
    }

    @Override // f.a.c.c
    public ac.a a(boolean z) throws IOException {
        int i = this.f1431e;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.f1431e);
        }
        try {
            k a = k.a(g());
            ac.a a2 = new ac.a().a(a.a).a(a.b).a(a.c).a(d());
            if (z && a.b == 100) {
                return null;
            }
            if (a.b == 100) {
                this.f1431e = 3;
                return a2;
            }
            this.f1431e = 4;
            return a2;
        } catch (EOFException e2) {
            IOException iOException = new IOException("unexpected end of stream on " + this.b);
            iOException.initCause(e2);
            throw iOException;
        }
    }

    private String g() throws IOException {
        String e2 = this.c.e(this.f1432f);
        this.f1432f -= e2.length();
        return e2;
    }

    public s d() throws IOException {
        s.a aVar = new s.a();
        while (true) {
            String g2 = g();
            if (g2.length() != 0) {
                f.a.a.a.a(aVar, g2);
            } else {
                return aVar.a();
            }
        }
    }

    public r e() {
        if (this.f1431e != 1) {
            throw new IllegalStateException("state: " + this.f1431e);
        }
        this.f1431e = 2;
        return new b();
    }

    public r a(long j) {
        if (this.f1431e != 1) {
            throw new IllegalStateException("state: " + this.f1431e);
        }
        this.f1431e = 2;
        return new d(j);
    }

    public g.s b(long j) throws IOException {
        if (this.f1431e != 4) {
            throw new IllegalStateException("state: " + this.f1431e);
        }
        this.f1431e = 5;
        return new e(j);
    }

    public g.s a(t tVar) throws IOException {
        if (this.f1431e != 4) {
            throw new IllegalStateException("state: " + this.f1431e);
        }
        this.f1431e = 5;
        return new c(tVar);
    }

    public g.s f() throws IOException {
        if (this.f1431e != 4) {
            throw new IllegalStateException("state: " + this.f1431e);
        }
        g gVar = this.b;
        if (gVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.f1431e = 5;
        gVar.e();
        return new f();
    }

    void a(g.i iVar) {
        g.t a = iVar.a();
        iVar.a(g.t.c);
        a.f();
        a.ab_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class d implements r {
        private final g.i b;
        private boolean c;

        /* renamed from: d, reason: collision with root package name */
        private long f1437d;

        d(long j) {
            this.b = new g.i(a.this.f1430d.a());
            this.f1437d = j;
        }

        @Override // g.r
        public g.t a() {
            return this.b;
        }

        @Override // g.r
        public void a_(g.c cVar, long j) throws IOException {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            f.a.c.a(cVar.b(), 0L, j);
            if (j > this.f1437d) {
                throw new ProtocolException("expected " + this.f1437d + " bytes but received " + j);
            }
            a.this.f1430d.a_(cVar, j);
            this.f1437d -= j;
        }

        @Override // g.r, java.io.Flushable
        public void flush() throws IOException {
            if (this.c) {
                return;
            }
            a.this.f1430d.flush();
        }

        @Override // g.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.c) {
                return;
            }
            this.c = true;
            if (this.f1437d > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            a.this.a(this.b);
            a.this.f1431e = 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class b implements r {
        private final g.i b;
        private boolean c;

        b() {
            this.b = new g.i(a.this.f1430d.a());
        }

        @Override // g.r
        public g.t a() {
            return this.b;
        }

        @Override // g.r
        public void a_(g.c cVar, long j) throws IOException {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            a.this.f1430d.m(j);
            a.this.f1430d.b("\r\n");
            a.this.f1430d.a_(cVar, j);
            a.this.f1430d.b("\r\n");
        }

        @Override // g.r, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.c) {
                return;
            }
            a.this.f1430d.flush();
        }

        @Override // g.r, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.c) {
                return;
            }
            this.c = true;
            a.this.f1430d.b("0\r\n\r\n");
            a.this.a(this.b);
            a.this.f1431e = 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* renamed from: f.a.d.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public abstract class AbstractC0069a implements g.s {
        protected final g.i a;
        protected boolean b;
        protected long c;

        private AbstractC0069a() {
            this.a = new g.i(a.this.c.a());
            this.c = 0L;
        }

        @Override // g.s
        public g.t a() {
            return this.a;
        }

        @Override // g.s
        public long a(g.c cVar, long j) throws IOException {
            try {
                long a = a.this.c.a(cVar, j);
                if (a > 0) {
                    this.c += a;
                }
                return a;
            } catch (IOException e2) {
                a(false, e2);
                throw e2;
            }
        }

        public final void a(boolean z, IOException iOException) throws IOException {
            if (a.this.f1431e == 6) {
                return;
            }
            if (a.this.f1431e != 5) {
                throw new IllegalStateException("state: " + a.this.f1431e);
            }
            a.this.a(this.a);
            a.this.f1431e = 6;
            if (a.this.b != null) {
                a.this.b.a(!z, a.this, this.c, iOException);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class e extends AbstractC0069a {

        /* renamed from: f, reason: collision with root package name */
        private long f1439f;

        e(long j) throws IOException {
            super();
            this.f1439f = j;
            if (j == 0) {
                a(true, (IOException) null);
            }
        }

        @Override // f.a.d.a.AbstractC0069a, g.s
        public long a(g.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.f1439f;
            if (j2 == 0) {
                return -1L;
            }
            long a = super.a(cVar, Math.min(j2, j));
            if (a == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, (IOException) protocolException);
                throw protocolException;
            }
            long j3 = this.f1439f - a;
            this.f1439f = j3;
            if (j3 == 0) {
                a(true, (IOException) null);
            }
            return a;
        }

        @Override // g.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            if (this.f1439f != 0 && !f.a.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, (IOException) null);
            }
            this.b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class c extends AbstractC0069a {

        /* renamed from: f, reason: collision with root package name */
        private final t f1435f;

        /* renamed from: g, reason: collision with root package name */
        private long f1436g;
        private boolean h;

        c(t tVar) {
            super();
            this.f1436g = -1L;
            this.h = true;
            this.f1435f = tVar;
        }

        @Override // f.a.d.a.AbstractC0069a, g.s
        public long a(g.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (!this.h) {
                return -1L;
            }
            long j2 = this.f1436g;
            if (j2 == 0 || j2 == -1) {
                b();
                if (!this.h) {
                    return -1L;
                }
            }
            long a = super.a(cVar, Math.min(j, this.f1436g));
            if (a == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, (IOException) protocolException);
                throw protocolException;
            }
            this.f1436g -= a;
            return a;
        }

        private void b() throws IOException {
            if (this.f1436g != -1) {
                a.this.c.t();
            }
            try {
                this.f1436g = a.this.c.q();
                String trim = a.this.c.t().trim();
                if (this.f1436g < 0 || !(trim.isEmpty() || trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f1436g + trim + "\"");
                }
                if (this.f1436g == 0) {
                    this.h = false;
                    f.a.c.e.a(a.this.a.g(), this.f1435f, a.this.d());
                    a(true, (IOException) null);
                }
            } catch (NumberFormatException e2) {
                throw new ProtocolException(e2.getMessage());
            }
        }

        @Override // g.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            if (this.h && !f.a.c.a(this, 100, TimeUnit.MILLISECONDS)) {
                a(false, (IOException) null);
            }
            this.b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http1Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class f extends AbstractC0069a {

        /* renamed from: f, reason: collision with root package name */
        private boolean f1441f;

        f() {
            super();
        }

        @Override // f.a.d.a.AbstractC0069a, g.s
        public long a(g.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (this.f1441f) {
                return -1L;
            }
            long a = super.a(cVar, j);
            if (a != -1) {
                return a;
            }
            this.f1441f = true;
            a(true, (IOException) null);
            return -1L;
        }

        @Override // g.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.b) {
                return;
            }
            if (!this.f1441f) {
                a(false, (IOException) null);
            }
            this.b = true;
        }
    }
}
