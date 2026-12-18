package glide.s_.a.i;

/* compiled from: NveImageBuffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f81124a = null;

    /* renamed from: b, reason: collision with root package name */
    public e f81125b = new e(0, 0);

    /* renamed from: c, reason: collision with root package name */
    public boolean f81126c;

    /* renamed from: d, reason: collision with root package name */
    public int f81127d;

    /* renamed from: e, reason: collision with root package name */
    public int f81128e;

    /* renamed from: f, reason: collision with root package name */
    public int f81129f;

    public byte[] a() {
        return this.f81124a;
    }

    public int b() {
        return this.f81127d;
    }

    public int c() {
        e eVar = this.f81125b;
        return (eVar == null || this.f81129f != 0) ? this.f81129f : ((eVar.b() + 1) / 2) * 2;
    }

    public int d() {
        e eVar = this.f81125b;
        return (eVar == null || this.f81128e != 0) ? this.f81128e : eVar.b();
    }

    public e e() {
        return this.f81125b;
    }

    public boolean f() {
        return this.f81126c;
    }

    public void g(byte[] bArr) {
        this.f81124a = bArr;
    }
}
