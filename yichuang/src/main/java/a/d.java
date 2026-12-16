package k.a;

/* compiled from: Flowable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class d<T> {

    /* renamed from: a, reason: collision with root package name */
    public static final int f82096a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public static int a() {
        return f82096a;
    }

    public final d<T> b() {
        return c(a(), false, true);
    }

    public final d<T> c(int i2, boolean z, boolean z2) {
        k.a.t.b.b.e(i2, "bufferSize");
        return k.a.v.a.k(new k.a.t.e.a.c(this, i2, z2, z, k.a.t.b.a.f82118b));
    }

    public final d<T> d() {
        return k.a.v.a.k(new k.a.t.e.a.d(this));
    }

    public final d<T> e() {
        return k.a.v.a.k(new k.a.t.e.a.f(this));
    }
}
