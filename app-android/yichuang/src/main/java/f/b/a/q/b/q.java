package f.b.a.q.b;

import android.graphics.Path;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import f.b.a.q.c.a;
import java.util.List;

/* compiled from: ShapeContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class q implements m, a.b {
    public final boolean b;

    /* renamed from: c, reason: collision with root package name */
    public final f.b.a.f f697c;

    /* renamed from: d, reason: collision with root package name */
    public final f.b.a.q.c.a<?, Path> f698d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f699e;
    public final Path a = new Path();

    /* renamed from: f, reason: collision with root package name */
    public b f700f = new b();

    public q(f.b.a.f fVar, f.b.a.s.k.a aVar, f.b.a.s.j.k kVar) {
        kVar.b();
        this.b = kVar.d();
        this.f697c = fVar;
        f.b.a.q.c.a<f.b.a.s.j.h, Path> a = kVar.c().a();
        this.f698d = a;
        aVar.h(a);
        a.a(this);
    }

    @Override // f.b.a.q.c.a.b
    public void a() {
        c();
    }

    @Override // f.b.a.q.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.f700f.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    public final void c() {
        this.f699e = false;
        this.f697c.invalidateSelf();
    }

    @Override // f.b.a.q.b.m
    public Path getPath() {
        if (this.f699e) {
            return this.a;
        }
        this.a.reset();
        if (this.b) {
            this.f699e = true;
            return this.a;
        }
        this.a.set(this.f698d.h());
        this.a.setFillType(Path.FillType.EVEN_ODD);
        this.f700f.b(this.a);
        this.f699e = true;
        return this.a;
    }
}
