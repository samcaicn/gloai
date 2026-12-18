package glide.b_.a.q.c;

import android.graphics.Path;
import java.util.List;

/* compiled from: ShapeKeyframeAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l extends a<glide.b_.a.s.j.h, Path> {
    public final glide.b_.a.s.j.h i;
    public final Path j;

    public l(List<glide.b_.a.w.a<glide.b_.a.s.j.h>> list) {
        super(list);
        this.i = new glide.b_.a.s.j.h();
        this.j = new Path();
    }

    @Override // glide.b_.a.q.c.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Path i(glide.b_.a.w.a<glide.b_.a.s.j.h> aVar, float f2) {
        this.i.c(aVar.b, aVar.f779c, f2);
        glide.b_.a.v.g.h(this.i, this.j);
        return this.j;
    }
}
