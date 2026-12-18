package glide.s_.a.k;

import com.meishe.nveffectkit.shape.NveShapeTypeEnum;
import glide.s_.a.l.d;
import java.util.HashMap;

/* compiled from: NveShape.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends glide.s_.a.d.b {

    /* renamed from: c, reason: collision with root package name */
    public HashMap<NveShapeTypeEnum, b> f81149c = new HashMap<>();

    @Override // glide.s_.a.d.b
    public void d(boolean z) {
        super.d(z);
        glide.s_.a.c.k.a.c().a(this);
    }

    public HashMap<NveShapeTypeEnum, b> f() {
        return this.f81149c;
    }

    public void g(NveShapeTypeEnum nveShapeTypeEnum, float f2) {
        if (this.f81149c.isEmpty() || !this.f81149c.containsKey(nveShapeTypeEnum)) {
            return;
        }
        b bVar = this.f81149c.get(nveShapeTypeEnum);
        if (bVar == null) {
            d.c("NvShape", "setDegreeByType: shapeData is NULL!");
        } else {
            bVar.c(f2);
            glide.s_.a.c.k.a.c().e(nveShapeTypeEnum, bVar);
        }
    }

    public void h(NveShapeTypeEnum nveShapeTypeEnum, b bVar) {
        if (bVar == null) {
            return;
        }
        this.f81149c.put(nveShapeTypeEnum, bVar);
        glide.s_.a.c.k.a.c().f(nveShapeTypeEnum, bVar);
        glide.s_.a.c.k.a.c().e(nveShapeTypeEnum, bVar);
    }
}
