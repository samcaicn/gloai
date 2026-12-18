package glide.s_.a.b;

import com.meishe.nveffectkit.beauty.NveBeautyBlurTypeEnum;
import com.meishe.nveffectkit.beauty.NveBeautyWhiteningTypeEnum;
import glide.s_.a.c.c.e;
import glide.s_.a.c.c.f;
import glide.s_.a.d.b;

/* compiled from: NveBeauty.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a extends b {

    /* renamed from: c, reason: collision with root package name */
    public NveBeautyBlurTypeEnum f81056c = NveBeautyBlurTypeEnum.BuffingSkin;

    /* renamed from: d, reason: collision with root package name */
    public float f81057d;

    /* renamed from: e, reason: collision with root package name */
    public float f81058e;

    public a() {
        NveBeautyWhiteningTypeEnum nveBeautyWhiteningTypeEnum = NveBeautyWhiteningTypeEnum.WhiteningA;
    }

    @Override // glide.s_.a.d.b
    public void d(boolean z) {
        super.d(z);
        glide.s_.a.c.c.b.c().a(this);
    }

    @Override // glide.s_.a.d.b
    public void e(String str, Object obj) {
        super.e(str, obj);
        if (b()) {
            glide.s_.a.c.a.a().c(glide.s_.a.c.b.a.e().d(), str, obj);
        }
    }

    public float f() {
        return glide.s_.a.c.c.a.d().c(this);
    }

    public NveBeautyBlurTypeEnum g() {
        return this.f81056c;
    }

    public float h() {
        return this.f81057d;
    }

    public float i() {
        return this.f81058e;
    }

    public void j(float f2) {
        glide.s_.a.c.c.a.d().e(this, f2);
    }

    public void k(NveBeautyBlurTypeEnum nveBeautyBlurTypeEnum) {
        this.f81056c = nveBeautyBlurTypeEnum;
        glide.s_.a.c.c.a.d().a(this);
    }

    public void l(float f2) {
        e.b().c(this, f2);
    }

    public void m(float f2) {
        glide.b().c(this, f2);
    }
}
