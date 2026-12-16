package f.d.b.w.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import f.d.b.u.r;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k extends c {
    public k(Context context, b bVar, d dVar) {
        super(CrashType.LAUNCH, context, bVar, dVar);
    }

    @Override // f.d.b.w.a.c
    public f.d.b.k.a a(int i, f.d.b.k.a aVar) {
        f.d.b.k.a a = super.a(i, aVar);
        if (i == 0) {
            Header a2 = Header.a(this.b);
            a2.k();
            a.e(a2);
            r.a(a, a2, this.a);
        } else if (i == 1) {
            Header J = a.J();
            J.m();
            J.o();
        } else if (i == 2) {
            Header.c(a.J());
            try {
                a.J().s().put("launch_did", f.d.b.q.a.a(this.b));
            } catch (Throwable unused) {
            }
        } else if (i == 5) {
            Header.h(a.J());
        }
        return a;
    }
}
