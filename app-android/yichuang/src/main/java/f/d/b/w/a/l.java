package f.d.b.w.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.NativeCrashCollector;
import f.d.b.u.r;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l extends c {
    public l(Context context, b bVar, d dVar) {
        super(CrashType.NATIVE, context, bVar, dVar);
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
        }
        return a;
    }

    @Override // f.d.b.w.a.c
    public boolean d() {
        return false;
    }

    @Override // f.d.b.w.a.c
    public int e() {
        return NativeCrashCollector.a();
    }

    @Override // f.d.b.w.a.c
    public boolean j() {
        return false;
    }

    @Override // f.d.b.w.a.c
    public void n(f.d.b.k.a aVar) {
    }
}
