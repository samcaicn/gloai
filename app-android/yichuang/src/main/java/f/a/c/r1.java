package f.a.c;

import android.graphics.SurfaceTexture;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class r1 implements Runnable {
    public /* synthetic */ SurfaceTexture a;
    public /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f546c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ List f547d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ p f548e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ r f549f;

    public r1(r rVar, SurfaceTexture surfaceTexture, int i, int i2, List list, p pVar) {
        this.f549f = rVar;
        this.a = surfaceTexture;
        this.b = i;
        this.f546c = i2;
        this.f547d = list;
        this.f548e = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        l6 l6Var;
        List list2;
        list = this.f549f.A;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((y1) it.next()).g(this.a)) {
                s.d("addDisplayView error. has add..");
                return;
            }
        }
        l6Var = this.f549f.b;
        y1 y1Var = new y1(l6Var, this.a, this.b, this.f546c, (List<o>) this.f547d, this.f548e);
        if (y1Var.h()) {
            list2 = this.f549f.A;
            list2.add(y1Var);
        }
    }
}
