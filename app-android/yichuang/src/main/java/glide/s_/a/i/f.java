package glide.s_.a.i;

import com.meishe.nveffectkit.render.enumeration.NveTextureLayout;
import com.meishe.nveffectkit.render.enumeration.NveTextureType;

/* compiled from: NveTexture.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public int f81142a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f81143b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f81144c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f81145d = false;

    /* renamed from: e, reason: collision with root package name */
    public e f81146e = new e(0, 0);

    /* renamed from: f, reason: collision with root package name */
    public NveTextureType f81147f = NveTextureType.NV_COMMON_TEXTURE;

    /* renamed from: g, reason: collision with root package name */
    public NveTextureLayout f81148g = NveTextureLayout.DOWN_SIDE_UP;

    public int a() {
        return this.f81143b;
    }

    public e b() {
        return this.f81146e;
    }

    public int c() {
        return this.f81142a;
    }

    public NveTextureLayout d() {
        return this.f81148g;
    }

    public NveTextureType e() {
        return this.f81147f;
    }

    public boolean f() {
        return this.f81144c;
    }

    public boolean g() {
        return this.f81145d;
    }

    public void h(boolean z) {
        this.f81144c = z;
    }

    public void i(e eVar) {
        this.f81146e = eVar;
    }

    public void j(int i2) {
        this.f81142a = i2;
    }

    public void k(NveTextureLayout nveTextureLayout) {
        this.f81148g = nveTextureLayout;
    }

    public void l(NveTextureType nveTextureType) {
        this.f81147f = nveTextureType;
    }
}
