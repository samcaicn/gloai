package WV;

import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sQ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1860sQ implements Cloneable {
    public /* synthetic */ int[] a;
    public /* synthetic */ Object[] b;
    public /* synthetic */ int c;

    public C1860sQ() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.a = new int[i4];
        this.b = new Object[i4];
    }

    public final void a(int i, Object obj) {
        int i2 = this.c;
        if (i2 != 0 && i <= this.a[i2 - 1]) {
            int a = AbstractC0240Jg.a(this.c, i, this.a);
            if (a >= 0) {
                this.b[a] = obj;
                return;
            }
            int i3 = ~a;
            int i4 = this.c;
            if (i3 < i4) {
                Object[] objArr = this.b;
                if (objArr[i3] == AbstractC1924tQ.a) {
                    this.a[i3] = i;
                    objArr[i3] = obj;
                    return;
                }
            }
            if (i4 >= this.a.length) {
                int i5 = (i4 + 1) * 4;
                int i6 = 4;
                while (true) {
                    if (i6 >= 32) {
                        break;
                    }
                    int i7 = (1 << i6) - 12;
                    if (i5 <= i7) {
                        i5 = i7;
                        break;
                    }
                    i6++;
                }
                int i8 = i5 / 4;
                this.a = Arrays.copyOf(this.a, i8);
                this.b = Arrays.copyOf(this.b, i8);
            }
            int i9 = this.c;
            if (i9 - i3 != 0) {
                int[] iArr = this.a;
                int i10 = i3 + 1;
                AbstractC0811c4.a(i10, i3, i9, iArr, iArr);
                Object[] objArr2 = this.b;
                AbstractC0811c4.b(i10, i3, this.c, objArr2, objArr2);
            }
            this.a[i3] = i;
            this.b[i3] = obj;
            this.c++;
            return;
        }
        if (i2 >= this.a.length) {
            int i11 = (i2 + 1) * 4;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 4;
            this.a = Arrays.copyOf(this.a, i14);
            this.b = Arrays.copyOf(this.b, i14);
        }
        this.a[i2] = i;
        this.b[i2] = obj;
        this.c = i2 + 1;
    }

    public final Object b(int i) {
        Object[] objArr = this.b;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final Object clone() {
        C1860sQ c1860sQ = (C1860sQ) super.clone();
        c1860sQ.a = (int[]) this.a.clone();
        c1860sQ.b = (Object[]) this.b.clone();
        return c1860sQ;
    }

    public final String toString() {
        int i = this.c;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.a[i3]);
            sb.append('=');
            Object b = b(i3);
            if (b != this) {
                sb.append(b);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
