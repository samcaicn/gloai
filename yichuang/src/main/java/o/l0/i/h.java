package o.l0.i;

import javax.annotation.Nullable;
import o.c0;
import o.j0;

/* compiled from: RealResponseBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class h extends j0 {

    @Nullable
    public final String b;
    public final long c;
    public final p.e d;

    public h(@Nullable String str, long j2, p.e eVar) {
        this.b = str;
        this.c = j2;
        this.d = eVar;
    }

    @Override // o.j0
    public long L() {
        return this.c;
    }

    @Override // o.j0
    public c0 M() {
        String str = this.b;
        if (str != null) {
            return c0.d(str);
        }
        return null;
    }

    @Override // o.j0
    public p.e Q() {
        return this.d;
    }
}
