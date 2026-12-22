package f.b_.a.q.c;

import android.graphics.Path;
import java.util.List;

/* compiled from: ShapeKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l extends a<f.b_.a.s.j.h, Path> {
    public final f.b_.a.s.j.h i;
    public final Path j;

    public l(List<f.b_.a.w.a<f.b_.a.s.j.h>> list) {
        super(list);
        this.i = new f.b_.a.s.j.h();
        this.j = new Path();
    }

    @Override // f.b_.a.q.c.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Path i(f.b_.a.w.a<f.b_.a.s.j.h> aVar, float f2) {
        this.i.c(aVar.b, aVar.f779c, f2);
        f.b_.a.v.g.h(this.i, this.j);
        return this.j;
    }
}
