package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NW {
    public static final NW f = new NW(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public NW(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static NW c() {
        return new NW(0, new int[8], new Object[8], true);
    }

    public final void a(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final int b() {
        int f2;
        int h;
        int f3;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 5) {
                                ((Integer) this.c[i3]).getClass();
                                f3 = AbstractC0575We.f(i5) + 4;
                            } else {
                                throw new IllegalStateException(InvalidProtocolBufferException.d());
                            }
                        } else {
                            f2 = AbstractC0575We.f(i5) * 2;
                            h = ((NW) this.c[i3]).b();
                        }
                    } else {
                        f3 = AbstractC0575We.b(i5, (C0716ac) this.c[i3]);
                    }
                } else {
                    ((Long) this.c[i3]).getClass();
                    f3 = AbstractC0575We.f(i5) + 8;
                }
                i2 = f3 + i2;
            } else {
                long longValue = ((Long) this.c[i3]).longValue();
                f2 = AbstractC0575We.f(i5);
                h = AbstractC0575We.h(longValue);
            }
            i2 = h + f2 + i2;
        }
        this.d = i2;
        return i2;
    }

    public final void d(int i, Object obj) {
        if (this.e) {
            a(this.a + 1);
            int[] iArr = this.b;
            int i2 = this.a;
            iArr[i2] = i;
            this.c[i2] = obj;
            this.a = i2 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void e(C0601Xe c0601Xe) {
        if (this.a != 0) {
            c0601Xe.getClass();
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                AbstractC0575We abstractC0575We = c0601Xe.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 5) {
                                    abstractC0575We.o(i3, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(InvalidProtocolBufferException.d());
                                }
                            } else {
                                abstractC0575We.A(i3, 3);
                                ((NW) obj).e(c0601Xe);
                                abstractC0575We.A(i3, 4);
                            }
                        } else {
                            abstractC0575We.m(i3, (C0716ac) obj);
                        }
                    } else {
                        abstractC0575We.q(i3, ((Long) obj).longValue());
                    }
                } else {
                    abstractC0575We.D(i3, ((Long) obj).longValue());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NW)) {
            return false;
        }
        NW nw = (NW) obj;
        int i = this.a;
        if (i == nw.a) {
            int[] iArr = this.b;
            int[] iArr2 = nw.b;
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    if (iArr[i2] != iArr2[i2]) {
                        break;
                    }
                    i2++;
                } else {
                    Object[] objArr = this.c;
                    Object[] objArr2 = nw.c;
                    int i3 = this.a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (527 + i) * 31;
        int[] iArr = this.b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
