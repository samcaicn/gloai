package f.a.c;

import android.view.Surface;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class s1 implements Runnable {
    public /* synthetic */ Surface a;
    public /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f559c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ List f560d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ p f561e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ r f562f;

    public s1(r rVar, Surface surface, int i, int i2, List list, p pVar) {
        this.f562f = rVar;
        this.a = surface;
        this.b = i;
        this.f559c = i2;
        this.f560d = list;
        this.f561e = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        l6 l6Var;
        List list2;
        list = this.f562f.A;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((y1) it.next()).f601c == this.a) {
                s.d("addDisplayView error. has add..");
                return;
            }
        }
        l6Var = this.f562f.b;
        y1 y1Var = new y1(l6Var, this.a, this.b, this.f559c, (List<o>) this.f560d, this.f561e);
        if (y1Var.h()) {
            list2 = this.f562f.A;
            list2.add(y1Var);
        }
    }
}
