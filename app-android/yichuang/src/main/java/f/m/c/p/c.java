package f.m.c.p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;

/* compiled from: Code39Reader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c extends k {
    public static final int[] e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f331f;
    public final boolean a;
    public final boolean b;
    public final StringBuilder c;
    public final int[] d;

    static {
        int[] iArr = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 148, 168, 162, 138, 42};
        e = iArr;
        f331f = iArr[39];
    }

    public c() {
        this(false);
    }

    public static String g(CharSequence charSequence) {
        int i;
        char c;
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        int i2 = 0;
        while (i2 < length) {
            char charAt = charSequence.charAt(i2);
            if (charAt != '+' && charAt != '$' && charAt != '%' && charAt != '/') {
                sb.append(charAt);
            } else {
                i2++;
                char charAt2 = charSequence.charAt(i2);
                if (charAt != '$') {
                    if (charAt != '%') {
                        if (charAt != '+') {
                            if (charAt != '/') {
                                c = 0;
                            } else if (charAt2 >= 'A' && charAt2 <= 'O') {
                                i = charAt2 - ' ';
                            } else {
                                if (charAt2 != 'Z') {
                                    throw FormatException.getFormatInstance();
                                }
                                c = ':';
                            }
                            sb.append(c);
                        } else {
                            if (charAt2 < 'A' || charAt2 > 'Z') {
                                throw FormatException.getFormatInstance();
                            }
                            i = charAt2 + ' ';
                        }
                    } else if (charAt2 >= 'A' && charAt2 <= 'E') {
                        i = charAt2 - '&';
                    } else {
                        if (charAt2 < 'F' || charAt2 > 'W') {
                            throw FormatException.getFormatInstance();
                        }
                        i = charAt2 - 11;
                    }
                } else {
                    if (charAt2 < 'A' || charAt2 > 'Z') {
                        throw FormatException.getFormatInstance();
                    }
                    i = charAt2 - '@';
                }
                c = (char) i;
                sb.append(c);
            }
            i2++;
        }
        return sb.toString();
    }

    public static int[] h(f.m.c.k.a aVar, int[] iArr) {
        int l = aVar.l();
        int j = aVar.j(0);
        int length = iArr.length;
        int i = j;
        boolean z = false;
        int i2 = 0;
        while (j < l) {
            if (aVar.h(j) ^ z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                int i3 = length - 1;
                if (i2 != i3) {
                    i2++;
                } else {
                    if (j(iArr) == f331f && aVar.n(Math.max(0, i - ((j - i) / 2)), i, false)) {
                        return new int[]{i, j};
                    }
                    i += iArr[0] + iArr[1];
                    int i4 = length - 2;
                    System.arraycopy(iArr, 2, iArr, 0, i4);
                    iArr[i4] = 0;
                    iArr[i3] = 0;
                    i2--;
                }
                iArr[i2] = 1;
                z = !z;
            }
            j++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static char i(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = e;
            if (i2 < iArr.length) {
                if (iArr[i2] == i) {
                    return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. *$/+%".charAt(i2);
                }
                i2++;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public static int j(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        while (true) {
            int i2 = Integer.MAX_VALUE;
            for (int i3 : iArr) {
                if (i3 < i2 && i3 > i) {
                    i2 = i3;
                }
            }
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                int i8 = iArr[i7];
                if (i8 > i2) {
                    i5 |= 1 << ((length - 1) - i7);
                    i4++;
                    i6 += i8;
                }
            }
            if (i4 == 3) {
                for (int i9 = 0; i9 < length && i4 > 0; i9++) {
                    int i10 = iArr[i9];
                    if (i10 > i2) {
                        i4--;
                        if ((i10 << 1) >= i6) {
                            return -1;
                        }
                    }
                }
                return i5;
            }
            if (i4 <= 3) {
                return -1;
            }
            i = i2;
        }
    }

    @Override // f.m.c.p.k
    public f.m.c.f b(int i, f.m.c.k.a aVar, Map<DecodeHintType, ?> map) {
        String sb;
        int[] iArr = this.d;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.c;
        sb2.setLength(0);
        int j = aVar.j(h(aVar, iArr)[1]);
        int l = aVar.l();
        while (true) {
            k.e(aVar, j, iArr);
            int j2 = j(iArr);
            if (j2 >= 0) {
                char i2 = i(j2);
                sb2.append(i2);
                int i3 = j;
                for (int i4 : iArr) {
                    i3 += i4;
                }
                int j3 = aVar.j(i3);
                if (i2 == '*') {
                    sb2.setLength(sb2.length() - 1);
                    int i5 = 0;
                    for (int i6 : iArr) {
                        i5 += i6;
                    }
                    int i7 = (j3 - j) - i5;
                    if (j3 != l && (i7 << 1) < i5) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    if (this.a) {
                        int length = sb2.length() - 1;
                        int i8 = 0;
                        for (int i9 = 0; i9 < length; i9++) {
                            i8 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.c.charAt(i9));
                        }
                        if (sb2.charAt(length) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i8 % 43)) {
                            sb2.setLength(length);
                        } else {
                            throw ChecksumException.getChecksumInstance();
                        }
                    }
                    if (sb2.length() != 0) {
                        if (this.b) {
                            sb = g(sb2);
                        } else {
                            sb = sb2.toString();
                        }
                        float f2 = i;
                        return new f.m.c.f(sb, null, new f.m.c.g[]{new f.m.c.g((r2[1] + r2[0]) / 2.0f, f2), new f.m.c.g(j + (i5 / 2.0f), f2)}, BarcodeFormat.CODE_39);
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                j = j3;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public c(boolean z) {
        this(z, false);
    }

    public c(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = new StringBuilder(20);
        this.d = new int[9];
    }
}
