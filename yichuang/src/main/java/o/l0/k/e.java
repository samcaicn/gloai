package o.l0.k;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import o.a0;
import o.e0;
import o.g0;
import o.i0;
import o.y;
import okhttp3.Protocol;
import okhttp3.internal.http2.ErrorCode;
import p.q;
import p.r;
import p.s;

/* compiled from: Http2ExchangeCodec.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e implements o.l0.i.c {

    /* renamed from: g, reason: collision with root package name */
    public static final List<String> f396g = o.l0.e.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h, reason: collision with root package name */
    public static final List<String> f397h = o.l0.e.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final a0.a a;
    public final o.l0.h.f b;
    public final d c;
    public volatile g d;
    public final Protocol e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f398f;

    public e(e0 e0Var, o.l0.h.f fVar, a0.a aVar, d dVar) {
        this.b = fVar;
        this.a = aVar;
        this.c = dVar;
        List<Protocol> u = e0Var.u();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.e = u.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    public static List<a> h(g0 g0Var) {
        y e = g0Var.e();
        ArrayList arrayList = new ArrayList(e.h() + 4);
        arrayList.add(new a(a.f366f, g0Var.g()));
        arrayList.add(new a(a.f367g, o.l0.i.i.c(g0Var.j())));
        String c = g0Var.c("Host");
        if (c != null) {
            arrayList.add(new a(a.f369i, c));
        }
        arrayList.add(new a(a.f368h, g0Var.j().D()));
        int h2 = e.h();
        for (int i2 = 0; i2 < h2; i2++) {
            String lowerCase = e.e(i2).toLowerCase(Locale.US);
            if (!f396g.contains(lowerCase) || (lowerCase.equals("te") && e.i(i2).equals(HttpHeaders.Values.TRAILERS))) {
                arrayList.add(new a(lowerCase, e.i(i2)));
            }
        }
        return arrayList;
    }

    public static i0.a i(y yVar, Protocol protocol) {
        y.a aVar = new y.a();
        int h2 = yVar.h();
        o.l0.i.k kVar = null;
        for (int i2 = 0; i2 < h2; i2++) {
            String e = yVar.e(i2);
            String i3 = yVar.i(i2);
            if (e.equals(":status")) {
                kVar = o.l0.i.k.a("HTTP/1.1 " + i3);
            } else if (!f397h.contains(e)) {
                o.l0.c.a.b(aVar, e, i3);
            }
        }
        if (kVar != null) {
            i0.a aVar2 = new i0.a();
            aVar2.o(protocol);
            aVar2.g(kVar.b);
            aVar2.l(kVar.c);
            aVar2.j(aVar.f());
            return aVar2;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // o.l0.i.c
    public void a() {
        this.d.h().close();
    }

    @Override // o.l0.i.c
    public void b(g0 g0Var) {
        if (this.d != null) {
            return;
        }
        this.d = this.c.Y(h(g0Var), g0Var.a() != null);
        if (!this.f398f) {
            s l2 = this.d.l();
            long a = this.a.a();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            l2.g(a, timeUnit);
            this.d.r().g(this.a.b(), timeUnit);
            return;
        }
        this.d.f(ErrorCode.CANCEL);
        throw new IOException("Canceled");
    }

    @Override // o.l0.i.c
    public r c(i0 i0Var) {
        return this.d.i();
    }

    @Override // o.l0.i.c
    public void cancel() {
        this.f398f = true;
        if (this.d != null) {
            this.d.f(ErrorCode.CANCEL);
        }
    }

    @Override // o.l0.i.c
    public o.l0.h.f connection() {
        return this.b;
    }

    @Override // o.l0.i.c
    public i0.a d(boolean z) {
        i0.a i2 = i(this.d.p(), this.e);
        if (z && o.l0.c.a.d(i2) == 100) {
            return null;
        }
        return i2;
    }

    @Override // o.l0.i.c
    public void e() {
        this.c.flush();
    }

    @Override // o.l0.i.c
    public long f(i0 i0Var) {
        return o.l0.i.e.b(i0Var);
    }

    @Override // o.l0.i.c
    public q g(g0 g0Var, long j2) {
        return this.d.h();
    }
}
