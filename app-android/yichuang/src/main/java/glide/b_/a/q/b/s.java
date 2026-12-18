package glide.b_.a.q.b;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import glide.b_.a.q.c.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TrimPathContent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class s implements c, a.b {
    public final boolean a;
    public final List<a.b> b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ShapeTrimPath.Type f701c;

    /* renamed from: d, reason: collision with root package name */
    public final glide.b_.a.q.c.a<?, Float> f702d;

    /* renamed from: e, reason: collision with root package name */
    public final glide.b_.a.q.c.a<?, Float> f703e;

    /* renamed from: f, reason: collision with root package name */
    public final glide.b_.a.q.c.a<?, Float> f704f;

    public s(glide.b_.a.s.k.a aVar, ShapeTrimPath shapeTrimPath) {
        shapeTrimPath.c();
        this.a = shapeTrimPath.g();
        this.f701c = shapeTrimPath.f();
        glide.b_.a.q.c.a<Float, Float> a = shapeTrimPath.e().a();
        this.f702d = a;
        glide.b_.a.q.c.a<Float, Float> a2 = shapeTrimPath.b().a();
        this.f703e = a2;
        glide.b_.a.q.c.a<Float, Float> a3 = shapeTrimPath.d().a();
        this.f704f = a3;
        aVar.h(a);
        aVar.h(a2);
        aVar.h(a3);
        a.a(this);
        a2.a(this);
        a3.a(this);
    }

    @Override // glide.b_.a.q.c.a.b
    public void a() {
        for (int i = 0; i < this.b.size(); i++) {
            this.b.get(i).a();
        }
    }

    @Override // glide.b_.a.q.b.c
    public void b(List<c> list, List<c> list2) {
    }

    public void c(a.b bVar) {
        this.b.add(bVar);
    }

    public glide.b_.a.q.c.a<?, Float> e() {
        return this.f703e;
    }

    public glide.b_.a.q.c.a<?, Float> g() {
        return this.f704f;
    }

    public glide.b_.a.q.c.a<?, Float> h() {
        return this.f702d;
    }

    public ShapeTrimPath.Type i() {
        return this.f701c;
    }

    public boolean j() {
        return this.a;
    }
}
