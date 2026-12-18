package glide.d_.b.w.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import glide.d_.b.u.r;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a extends c {
    public a(Context context, b bVar, d dVar) {
        super(CrashType.ANR, context, bVar, dVar);
    }

    @Override // glide.d_.b.w.a.c
    public glide.d_.b.k.a b(glide.d_.b.k.a aVar) {
        super.b(aVar);
        Header a = Header.a(this.b);
        Header.c(a);
        Header.h(a);
        a.k();
        a.m();
        a.o();
        aVar.e(a);
        aVar.l("process_name", glide.d_.b.u.a.j(this.b));
        r.a(aVar, a, this.a);
        return aVar;
    }

    @Override // glide.d_.b.w.a.c
    public boolean d() {
        return true;
    }
}
