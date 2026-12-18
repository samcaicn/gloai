package glide.s_.a.i;

import com.meishe.nveffectkit.render.enumeration.NveRenderError;
import com.meishe.nveffectkit.render.enumeration.NveTextureType;

/* compiled from: NveRenderOutput.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public NveRenderError f81136a = NveRenderError.NO_ERROR;

    /* renamed from: b, reason: collision with root package name */
    public f f81137b = new f();

    /* renamed from: c, reason: collision with root package name */
    public b f81138c = new b();

    /* renamed from: d, reason: collision with root package name */
    public boolean f81139d;

    public void a() {
        if (this.f81139d) {
            f fVar = this.f81137b;
            if (fVar != null && fVar.c() >= 0) {
                glide.s_.a.l.e.d().c(this.f81137b.c());
                this.f81137b.j(-1);
                this.f81137b.l(NveTextureType.NV_COMMON_TEXTURE);
                this.f81137b.i(new e(0, 0));
            }
            if (this.f81138c != null) {
                this.f81138c = null;
            }
            this.f81139d = false;
        }
    }

    public NveRenderError b() {
        return this.f81136a;
    }

    public f c() {
        return this.f81137b;
    }

    public void d(NveRenderError nveRenderError) {
        this.f81136a = nveRenderError;
    }

    public void e(b bVar) {
        this.f81138c = bVar;
    }

    public void f(boolean z) {
        this.f81139d = z;
    }
}
