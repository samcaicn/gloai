package glide.q_.b.j;

/* compiled from: Pools.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f79835a;

    /* renamed from: b, reason: collision with root package name */
    public int f79836b;

    public a(int i2) {
        if (!(i2 > 0)) {
            throw new IllegalArgumentException("The max pool size must be > 0".toString());
        }
        this.f79835a = new Object[i2];
    }

    public T a() {
        int i2 = this.f79836b;
        if (i2 <= 0) {
            return null;
        }
        int i3 = i2 - 1;
        Object[] objArr = this.f79835a;
        T t2 = (T) objArr[i3];
        objArr[i3] = null;
        this.f79836b = i2 - 1;
        return t2;
    }

    public final boolean b(T t2) {
        int i2 = this.f79836b;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.f79835a[i3] == t2) {
                return true;
            }
        }
        return false;
    }

    public boolean c(T t2) {
        if (!(!b(t2))) {
            throw new IllegalStateException("Already in the pool!".toString());
        }
        int i2 = this.f79836b;
        Object[] objArr = this.f79835a;
        if (i2 >= objArr.length) {
            return false;
        }
        objArr[i2] = t2;
        this.f79836b = i2 + 1;
        return true;
    }
}
