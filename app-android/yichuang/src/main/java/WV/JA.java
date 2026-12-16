package WV;

import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JA implements Cloneable {
    public /* synthetic */ boolean a;
    public /* synthetic */ long[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public final void a(long j, Object obj) {
        int b = AbstractC0240Jg.b(this.b, this.d, j);
        if (b >= 0) {
            this.c[b] = obj;
            return;
        }
        int i = ~b;
        int i2 = this.d;
        Object obj2 = KA.a;
        if (i < i2) {
            Object[] objArr = this.c;
            if (objArr[i] == obj2) {
                this.b[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.a) {
            long[] jArr = this.b;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.c;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.a = false;
                this.d = i3;
                i = ~AbstractC0240Jg.b(this.b, i3, j);
            }
        }
        int i5 = this.d;
        if (i5 >= this.b.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            this.b = Arrays.copyOf(this.b, i9);
            this.c = Arrays.copyOf(this.c, i9);
        }
        int i10 = this.d - i;
        if (i10 != 0) {
            long[] jArr2 = this.b;
            int i11 = i + 1;
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.c;
            AbstractC0811c4.b(i11, i, this.d, objArr3, objArr3);
        }
        this.b[i] = j;
        this.c[i] = obj;
        this.d++;
    }

    public final Object clone() {
        JA ja = (JA) super.clone();
        ja.b = (long[]) this.b.clone();
        ja.c = (Object[]) this.c.clone();
        return ja;
    }

    public final String toString() {
        boolean z;
        int i;
        boolean z2 = this.a;
        Object obj = KA.a;
        if (z2) {
            int i2 = this.d;
            long[] jArr = this.b;
            Object[] objArr = this.c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj2 = objArr[i4];
                if (obj2 != obj) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj2;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.a = false;
            this.d = i3;
        }
        int i5 = this.d;
        if (i5 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i5 * 28);
        sb.append('{');
        int i6 = this.d;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            if (i7 >= 0 && i7 < this.d) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (this.a) {
                    int i8 = this.d;
                    long[] jArr2 = this.b;
                    Object[] objArr2 = this.c;
                    int i9 = 0;
                    for (int i10 = 0; i10 < i8; i10++) {
                        Object obj3 = objArr2[i10];
                        if (obj3 != obj) {
                            if (i10 != i9) {
                                jArr2[i9] = jArr2[i10];
                                objArr2[i9] = obj3;
                                objArr2[i10] = null;
                            }
                            i9++;
                        }
                    }
                    this.a = false;
                    this.d = i9;
                }
                sb.append(this.b[i7]);
                sb.append('=');
                if (i7 >= 0 && i7 < (i = this.d)) {
                    if (this.a) {
                        long[] jArr3 = this.b;
                        Object[] objArr3 = this.c;
                        int i11 = 0;
                        for (int i12 = 0; i12 < i; i12++) {
                            Object obj4 = objArr3[i12];
                            if (obj4 != obj) {
                                if (i12 != i11) {
                                    jArr3[i11] = jArr3[i12];
                                    objArr3[i11] = obj4;
                                    objArr3[i12] = null;
                                }
                                i11++;
                            }
                        }
                        this.a = false;
                        this.d = i11;
                    }
                    Object obj5 = this.c[i7];
                    if (obj5 != sb) {
                        sb.append(obj5);
                    } else {
                        sb.append("(this Map)");
                    }
                } else {
                    SL.a("Expected index to be within 0..size()-1, but was " + i7);
                    throw null;
                }
            } else {
                SL.a("Expected index to be within 0..size()-1, but was " + i7);
                throw null;
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
