package f.w.a.f.h;

import o.c0;
import o.j0;
import p.r;

/* compiled from: DownloadResponseBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class h extends j0 {
    public j0 b;
    public p.e c;
    public k d;

    /* compiled from: DownloadResponseBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends p.g {
        public long b;

        public a(r rVar) {
            super(rVar);
            this.b = 0L;
        }

        public long b(p.c cVar, long j) {
            long b = super.b(cVar, j);
            this.b += b != -1 ? b : 0L;
            if (h.this.d != null && b != -1) {
                h.this.d.onProgress((int) ((this.b * 100) / h.this.b.L()));
            }
            return b;
        }
    }

    public h(j0 j0Var, k kVar) {
        this.b = j0Var;
        this.d = kVar;
    }

    public long L() {
        return this.b.L();
    }

    public c0 M() {
        return this.b.M();
    }

    public p.e Q() {
        if (this.c == null) {
            this.c = p.k.d(U(this.b.Q()));
        }
        return this.c;
    }

    public final r U(r rVar) {
        return new a(rVar);
    }
}
