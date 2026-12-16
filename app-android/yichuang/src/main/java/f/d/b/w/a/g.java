package f.d.b.w.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g extends c {
    public g(Context context, b bVar, d dVar) {
        super(CrashType.CUSTOM_JAVA, context, bVar, dVar);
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
        aVar.e(a);
        return aVar;
    }
}
