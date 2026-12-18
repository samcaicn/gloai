package glide.w_.a.f;

import o.c0;
import o.h0;
import p.k;
import p.q;

/* compiled from: FileRequestBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public b f81432a;

    /* renamed from: b, reason: collision with root package name */
    public h0 f81433b;

    /* renamed from: c, reason: collision with root package name */
    public p.d f81434c;

    /* compiled from: FileRequestBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends p.f {

        /* renamed from: b, reason: collision with root package name */
        public long f81435b;

        /* renamed from: c, reason: collision with root package name */
        public long f81436c;

        public a(q qVar) {
            super(qVar);
            this.f81435b = 0L;
            this.f81436c = 0L;
        }

        @Override // p.f, p.q
        public void t(p.c cVar, long j2) {
            super.t(cVar, j2);
            if (this.f81436c == 0) {
                this.f81436c = d.this.a();
            }
            this.f81435b += j2;
            if (d.this.f81432a != null) {
                d.this.f81432a.onProgress((int) (((((float) this.f81435b) * 1.0f) / ((float) this.f81436c)) * 100.0f));
            }
        }
    }

    /* compiled from: FileRequestBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void onProgress(int i2);
    }

    public d(h0 h0Var) {
        this.f81433b = h0Var;
    }

    @Override // o.h0
    public long a() {
        return this.f81433b.a();
    }

    @Override // o.h0
    public c0 b() {
        return this.f81433b.b();
    }

    @Override // o.h0
    public void j(p.d dVar) {
        if (this.f81434c == null) {
            this.f81434c = k.c(m(dVar));
        }
        this.f81433b.j(this.f81434c);
        this.f81434c.flush();
    }

    public void l(b bVar) {
        this.f81432a = bVar;
    }

    public final q m(q qVar) {
        return new a(qVar);
    }
}
