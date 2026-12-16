package f.d.b.w.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import f.d.b.u.r;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h extends c {
    public h(Context context, b bVar, d dVar) {
        super(CrashType.DART, context, bVar, dVar);
    }

    @Override // f.d.b.w.a.c
    public f.d.b.k.a b(f.d.b.k.a aVar) {
        super.b(aVar);
        Header a = Header.a(this.b);
        Header.c(a);
        Header.h(a);
        a.k();
        a.m();
        a.o();
        a.q();
        aVar.e(a);
        r.a(aVar, a, this.a);
        return aVar;
    }
}
