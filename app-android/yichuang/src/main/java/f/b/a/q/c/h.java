package f.b.a.q.c;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;

/* compiled from: PathKeyframe.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h extends f.b.a.w.a<PointF> {

    @Nullable
    public Path o;
    public final f.b.a.w.a<PointF> p;

    public h(f.b.a.d dVar, f.b.a.w.a<PointF> aVar) {
        super(dVar, aVar.b, aVar.f779c, aVar.f780d, aVar.f781e, aVar.f782f);
        this.p = aVar;
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        T t;
        T t2 = this.f779c;
        boolean z = (t2 == 0 || (t = this.b) == 0 || !((PointF) t).equals(((PointF) t2).x, ((PointF) t2).y)) ? false : true;
        T t3 = this.f779c;
        if (t3 == 0 || z) {
            return;
        }
        f.b.a.w.a<PointF> aVar = this.p;
        this.o = f.b.a.v.h.d((PointF) this.b, (PointF) t3, aVar.m, aVar.n);
    }

    @Nullable
    public Path j() {
        return this.o;
    }
}
