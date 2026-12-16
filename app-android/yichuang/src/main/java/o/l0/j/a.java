package o.l0.j;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import o.e0;
import o.g0;
import o.i0;
import o.l0.i.i;
import o.l0.i.k;
import o.y;
import o.z;
import p.h;
import p.q;
import p.r;
import p.s;

/* compiled from: Http1ExchangeCodec.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a implements o.l0.i.c {
    public final e0 a;
    public final o.l0.h.f b;
    public final p.e c;
    public final p.d d;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f362f = 262144;

    /* renamed from: g, reason: collision with root package name */
    public y f363g;

    /* compiled from: Http1ExchangeCodec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public abstract class b implements r {
        public final h a;
        public boolean b;

        public b() {
            this.a = new h(a.this.c.e());
        }

        public final void a() {
            if (a.this.e == 6) {
                return;
            }
            if (a.this.e == 5) {
                a.this.r(this.a);
                a.this.e = 6;
            } else {
                throw new IllegalStateException("state: " + a.this.e);
            }
        }

        @Override // p.r
        public long b(p.c cVar, long j2) {
            try {
                return a.this.c.b(cVar, j2);
            } catch (IOException e) {
                a.this.b.p();
                a();
                throw e;
            }
        }

        @Override // p.r
        public s e() {
            return this.a;
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class c implements q {
        public final h a;
        public boolean b;

        public c() {
            this.a = new h(a.this.d.e());
        }

        @Override // p.q, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            a.this.d.r("0\r\n\r\n");
            a.this.r(this.a);
            a.this.e = 3;
        }

        @Override // p.q
        public s e() {
            return this.a;
        }

        @Override // p.q, java.io.Flushable
        public synchronized void flush() {
            if (this.b) {
                return;
            }
            a.this.d.flush();
        }

        @Override // p.q
        public void t(p.c cVar, long j2) {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (j2 == 0) {
                return;
            }
            a.this.d.w(j2);
            a.this.d.r("\r\n");
            a.this.d.t(cVar, j2);
            a.this.d.r("\r\n");
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class d extends b {
        public final z d;
        public long e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f364f;

        public d(z zVar) {
            super();
            this.e = -1L;
            this.f364f = true;
            this.d = zVar;
        }

        @Override // o.l0.j.a.b, p.r
        public long b(p.c cVar, long j2) {
            if (j2 >= 0) {
                if (!this.b) {
                    if (!this.f364f) {
                        return -1L;
                    }
                    long j3 = this.e;
                    if (j3 == 0 || j3 == -1) {
                        c();
                        if (!this.f364f) {
                            return -1L;
                        }
                    }
                    long b = super.b(cVar, Math.min(j2, this.e));
                    if (b == -1) {
                        a.this.b.p();
                        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                        a();
                        throw protocolException;
                    }
                    this.e -= b;
                    return b;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }

        public final void c() {
            if (this.e != -1) {
                a.this.c.y();
            }
            try {
                this.e = a.this.c.I();
                String trim = a.this.c.y().trim();
                if (this.e < 0 || !(trim.isEmpty() || trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.e + trim + "\"");
                }
                if (this.e == 0) {
                    this.f364f = false;
                    a aVar = a.this;
                    aVar.f363g = aVar.y();
                    o.l0.i.e.g(a.this.a.i(), this.d, a.this.f363g);
                    a();
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.b) {
                return;
            }
            if (this.f364f && !o.l0.e.o(this, 100, TimeUnit.MILLISECONDS)) {
                a.this.b.p();
                a();
            }
            this.b = true;
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class e extends b {
        public long d;

        public e(long j2) {
            super();
            this.d = j2;
            if (j2 == 0) {
                a();
            }
        }

        @Override // o.l0.j.a.b, p.r
        public long b(p.c cVar, long j2) {
            if (j2 >= 0) {
                if (!this.b) {
                    long j3 = this.d;
                    if (j3 == 0) {
                        return -1L;
                    }
                    long b = super.b(cVar, Math.min(j3, j2));
                    if (b == -1) {
                        a.this.b.p();
                        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                        a();
                        throw protocolException;
                    }
                    long j4 = this.d - b;
                    this.d = j4;
                    if (j4 == 0) {
                        a();
                    }
                    return b;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }

        @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.b) {
                return;
            }
            if (this.d != 0 && !o.l0.e.o(this, 100, TimeUnit.MILLISECONDS)) {
                a.this.b.p();
                a();
            }
            this.b = true;
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class f implements q {
        public final h a;
        public boolean b;

        public f() {
            this.a = new h(a.this.d.e());
        }

        @Override // p.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            a.this.r(this.a);
            a.this.e = 3;
        }

        @Override // p.q
        public s e() {
            return this.a;
        }

        @Override // p.q, java.io.Flushable
        public void flush() {
            if (this.b) {
                return;
            }
            a.this.d.flush();
        }

        @Override // p.q
        public void t(p.c cVar, long j2) {
            if (!this.b) {
                o.l0.e.e(cVar.e0(), 0L, j2);
                a.this.d.t(cVar, j2);
                return;
            }
            throw new IllegalStateException("closed");
        }
    }

    /* compiled from: Http1ExchangeCodec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class g extends b {
        public boolean d;

        public g(a aVar) {
            super();
        }

        @Override // o.l0.j.a.b, p.r
        public long b(p.c cVar, long j2) {
            if (j2 >= 0) {
                if (!this.b) {
                    if (this.d) {
                        return -1L;
                    }
                    long b = super.b(cVar, j2);
                    if (b != -1) {
                        return b;
                    }
                    this.d = true;
                    a();
                    return -1L;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }

        @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.b) {
                return;
            }
            if (!this.d) {
                a();
            }
            this.b = true;
        }
    }

    public a(e0 e0Var, o.l0.h.f fVar, p.e eVar, p.d dVar) {
        this.a = e0Var;
        this.b = fVar;
        this.c = eVar;
        this.d = dVar;
    }

    public void A(y yVar, String str) {
        if (this.e == 0) {
            this.d.r(str).r("\r\n");
            int h2 = yVar.h();
            for (int i2 = 0; i2 < h2; i2++) {
                this.d.r(yVar.e(i2)).r(": ").r(yVar.i(i2)).r("\r\n");
            }
            this.d.r("\r\n");
            this.e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.e);
    }

    @Override // o.l0.i.c
    public void a() {
        this.d.flush();
    }

    @Override // o.l0.i.c
    public void b(g0 g0Var) {
        A(g0Var.e(), i.a(g0Var, this.b.q().b().type()));
    }

    @Override // o.l0.i.c
    public r c(i0 i0Var) {
        if (!o.l0.i.e.c(i0Var)) {
            return u(0L);
        }
        if (HttpHeaders.Values.CHUNKED.equalsIgnoreCase(i0Var.L(HttpHeaders.Names.TRANSFER_ENCODING))) {
            return t(i0Var.V().j());
        }
        long b2 = o.l0.i.e.b(i0Var);
        if (b2 != -1) {
            return u(b2);
        }
        return w();
    }

    @Override // o.l0.i.c
    public void cancel() {
        o.l0.h.f fVar = this.b;
        if (fVar != null) {
            fVar.c();
        }
    }

    @Override // o.l0.i.c
    public o.l0.h.f connection() {
        return this.b;
    }

    @Override // o.l0.i.c
    public i0.a d(boolean z) {
        int i2 = this.e;
        if (i2 != 1 && i2 != 3) {
            throw new IllegalStateException("state: " + this.e);
        }
        try {
            k a = k.a(x());
            i0.a aVar = new i0.a();
            aVar.o(a.a);
            aVar.g(a.b);
            aVar.l(a.c);
            aVar.j(y());
            if (z && a.b == 100) {
                return null;
            }
            if (a.b == 100) {
                this.e = 3;
                return aVar;
            }
            this.e = 4;
            return aVar;
        } catch (EOFException e2) {
            o.l0.h.f fVar = this.b;
            throw new IOException("unexpected end of stream on " + (fVar != null ? fVar.q().a().l().B() : "unknown"), e2);
        }
    }

    @Override // o.l0.i.c
    public void e() {
        this.d.flush();
    }

    @Override // o.l0.i.c
    public long f(i0 i0Var) {
        if (!o.l0.i.e.c(i0Var)) {
            return 0L;
        }
        if (HttpHeaders.Values.CHUNKED.equalsIgnoreCase(i0Var.L(HttpHeaders.Names.TRANSFER_ENCODING))) {
            return -1L;
        }
        return o.l0.i.e.b(i0Var);
    }

    @Override // o.l0.i.c
    public q g(g0 g0Var, long j2) {
        if (g0Var.a() != null && g0Var.a().h()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (HttpHeaders.Values.CHUNKED.equalsIgnoreCase(g0Var.c(HttpHeaders.Names.TRANSFER_ENCODING))) {
            return s();
        }
        if (j2 != -1) {
            return v();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public final void r(h hVar) {
        s i2 = hVar.i();
        hVar.j(s.d);
        i2.a();
        i2.b();
    }

    public final q s() {
        if (this.e == 1) {
            this.e = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public final r t(z zVar) {
        if (this.e == 4) {
            this.e = 5;
            return new d(zVar);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public final r u(long j2) {
        if (this.e == 4) {
            this.e = 5;
            return new e(j2);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public final q v() {
        if (this.e == 1) {
            this.e = 2;
            return new f();
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public final r w() {
        if (this.e == 4) {
            this.e = 5;
            this.b.p();
            return new g();
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public final String x() {
        String q2 = this.c.q(this.f362f);
        this.f362f -= q2.length();
        return q2;
    }

    public final y y() {
        y.a aVar = new y.a();
        while (true) {
            String x = x();
            if (x.length() != 0) {
                o.l0.c.a.a(aVar, x);
            } else {
                return aVar.f();
            }
        }
    }

    public void z(i0 i0Var) {
        long b2 = o.l0.i.e.b(i0Var);
        if (b2 == -1) {
            return;
        }
        r u = u(b2);
        o.l0.e.E(u, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        u.close();
    }
}
