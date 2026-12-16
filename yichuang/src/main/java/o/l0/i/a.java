package o.l0.i;

import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;
import o.a0;
import o.c0;
import o.g0;
import o.h0;
import o.i0;
import o.q;
import o.r;
import o.y;

/* compiled from: BridgeInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a implements a0 {
    public final r a;

    public a(r rVar) {
        this.a = rVar;
    }

    @Override // o.a0
    public i0 a(a0.a aVar) {
        g0 S = aVar.S();
        g0.a h2 = S.h();
        h0 a = S.a();
        if (a != null) {
            c0 b = a.b();
            if (b != null) {
                h2.e("Content-Type", b.toString());
            }
            long a2 = a.a();
            if (a2 != -1) {
                h2.e("Content-Length", Long.toString(a2));
                h2.i(HttpHeaders.Names.TRANSFER_ENCODING);
            } else {
                h2.e(HttpHeaders.Names.TRANSFER_ENCODING, HttpHeaders.Values.CHUNKED);
                h2.i("Content-Length");
            }
        }
        boolean z = false;
        if (S.c("Host") == null) {
            h2.e("Host", o.l0.e.r(S.j(), false));
        }
        if (S.c("Connection") == null) {
            h2.e("Connection", "Keep-Alive");
        }
        if (S.c("Accept-Encoding") == null && S.c("Range") == null) {
            z = true;
            h2.e("Accept-Encoding", "gzip");
        }
        List<q> b2 = this.a.b(S.j());
        if (!b2.isEmpty()) {
            h2.e(HttpHeaders.Names.COOKIE, b(b2));
        }
        if (S.c("User-Agent") == null) {
            h2.e("User-Agent", o.l0.f.a());
        }
        i0 c = aVar.c(h2.b());
        e.g(this.a, S.j(), c.N());
        i0.a R = c.R();
        R.r(S);
        if (z && "gzip".equalsIgnoreCase(c.L("Content-Encoding")) && e.c(c)) {
            p.i iVar = new p.i(c.a().Q());
            y.a f2 = c.N().f();
            f2.h("Content-Encoding");
            f2.h("Content-Length");
            R.j(f2.f());
            R.b(new h(c.L("Content-Type"), -1L, p.k.d(iVar)));
        }
        return R.c();
    }

    public final String b(List<q> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                sb.append("; ");
            }
            q qVar = list.get(i2);
            sb.append(qVar.c());
            sb.append('=');
            sb.append(qVar.k());
        }
        return sb.toString();
    }
}
