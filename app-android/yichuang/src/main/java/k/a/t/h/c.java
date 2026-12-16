package k.a.t.h;

/* compiled from: OpenHashSet.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c<T> {
    public final float a;
    public int b;
    public int c;
    public int d;
    public T[] e;

    public c() {
        this(16, 0.75f);
    }

    public static int c(int i2) {
        int i3 = i2 * (-1640531527);
        return i3 ^ (i3 >>> 16);
    }

    public boolean a(T t2) {
        T t3;
        T[] tArr = this.e;
        int i2 = this.b;
        int c = c(t2.hashCode()) & i2;
        T t4 = tArr[c];
        if (t4 != null) {
            if (t4.equals(t2)) {
                return false;
            }
            do {
                c = (c + 1) & i2;
                t3 = tArr[c];
                if (t3 == null) {
                }
            } while (!t3.equals(t2));
            return false;
        }
        tArr[c] = t2;
        int i3 = this.c + 1;
        this.c = i3;
        if (i3 >= this.d) {
            d();
        }
        return true;
    }

    public Object[] b() {
        return this.e;
    }

    public void d() {
        T[] tArr = this.e;
        int length = tArr.length;
        int i2 = length << 1;
        int i3 = i2 - 1;
        T[] tArr2 = (T[]) new Object[i2];
        int i4 = this.c;
        while (true) {
            int i5 = i4 - 1;
            if (i4 == 0) {
                this.b = i3;
                this.d = (int) (i2 * this.a);
                this.e = tArr2;
                return;
            }
            do {
                length--;
            } while (tArr[length] == null);
            int c = c(tArr[length].hashCode()) & i3;
            if (tArr2[c] == null) {
                tArr2[c] = tArr[length];
                i4 = i5;
            }
            do {
                c = (c + 1) & i3;
            } while (tArr2[c] != null);
            tArr2[c] = tArr[length];
            i4 = i5;
        }
    }

    public boolean e(T t2) {
        T t3;
        T[] tArr = this.e;
        int i2 = this.b;
        int c = c(t2.hashCode()) & i2;
        T t4 = tArr[c];
        if (t4 == null) {
            return false;
        }
        if (t4.equals(t2)) {
            return f(c, tArr, i2);
        }
        do {
            c = (c + 1) & i2;
            t3 = tArr[c];
            if (t3 == null) {
                return false;
            }
        } while (!t3.equals(t2));
        return f(c, tArr, i2);
    }

    public boolean f(int i2, T[] tArr, int i3) {
        int i4;
        T t2;
        this.c--;
        while (true) {
            int i5 = i2 + 1;
            while (true) {
                i4 = i5 & i3;
                t2 = tArr[i4];
                if (t2 == null) {
                    tArr[i2] = null;
                    return true;
                }
                int c = c(t2.hashCode()) & i3;
                if (i2 > i4) {
                    if (i2 >= c && c > i4) {
                        break;
                    }
                    i5 = i4 + 1;
                } else if (i2 < c && c <= i4) {
                    i5 = i4 + 1;
                }
            }
            tArr[i2] = t2;
            i2 = i4;
        }
    }

    public c(int i2, float f2) {
        this.a = f2;
        int a = d.a(i2);
        this.b = a - 1;
        this.d = (int) (f2 * a);
        this.e = (T[]) new Object[a];
    }
}
