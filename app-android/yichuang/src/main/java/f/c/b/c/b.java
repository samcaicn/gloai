package f.c.b.c;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ a b;

    public b(a aVar, Context context) {
        this.b = aVar;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            f.c.b.f.b a = new f.c.b.f.f.b().a(this.a);
            if (a != null) {
                this.b.f(a.b());
                this.b.n();
            }
        } catch (Throwable th) {
            f.c.b.j.d.b(th);
        }
    }
}
