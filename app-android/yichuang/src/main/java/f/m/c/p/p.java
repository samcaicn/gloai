package f.m.c.p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;

/* compiled from: UPCEANReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class p extends k {
    public static final int[] d = {1, 1, 1};
    public static final int[] e = {1, 1, 1, 1, 1};

    /* renamed from: f, reason: collision with root package name */
    public static final int[][] f332f;
    public static final int[][] g;
    public final StringBuilder a = new StringBuilder(20);
    public final o b = new o();
    public final g c = new g();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f332f = iArr;
        int[][] iArr2 = new int[20];
        g = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = f332f[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            g[i] = iArr4;
        }
    }

    public static boolean h(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = 0;
        for (int i2 = length - 2; i2 >= 0; i2 -= 2) {
            int charAt = charSequence.charAt(i2) - '0';
            if (charAt < 0 || charAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i += charAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 1; i4 >= 0; i4 -= 2) {
            int charAt2 = charSequence.charAt(i4) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i3 += charAt2;
        }
        return i3 % 10 == 0;
    }

    public static int i(f.m.c.k.a aVar, int[] iArr, int i, int[][] iArr2) {
        k.e(aVar, i, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float d2 = k.d(iArr, iArr2[i3], 0.7f);
            if (d2 < f2) {
                i2 = i3;
                f2 = d2;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] m(f.m.c.k.a aVar, int i, boolean z, int[] iArr) {
        return n(aVar, i, z, iArr, new int[iArr.length]);
    }

    public static int[] n(f.m.c.k.a aVar, int i, boolean z, int[] iArr, int[] iArr2) {
        int l = aVar.l();
        int k = z ? aVar.k(i) : aVar.j(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = k;
        while (k < l) {
            if (aVar.h(k) ^ z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                int i4 = length - 1;
                if (i2 != i4) {
                    i2++;
                } else {
                    if (k.d(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i3, k};
                    }
                    i3 += iArr2[0] + iArr2[1];
                    int i5 = length - 2;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i4] = 0;
                    i2--;
                }
                iArr2[i2] = 1;
                z2 = !z2;
            }
            k++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] o(f.m.c.k.a aVar) {
        int[] iArr = new int[d.length];
        int[] iArr2 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            int[] iArr3 = d;
            Arrays.fill(iArr, 0, iArr3.length, 0);
            iArr2 = n(aVar, i, false, iArr3, iArr);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = aVar.n(i4, i2, false);
            }
            i = i3;
        }
        return iArr2;
    }

    @Override // f.m.c.p.k
    public f.m.c.f b(int i, f.m.c.k.a aVar, Map<DecodeHintType, ?> map) {
        return l(i, aVar, o(aVar), map);
    }

    public boolean g(String str) {
        return h(str);
    }

    public int[] j(f.m.c.k.a aVar, int i) {
        return m(aVar, i, false, d);
    }

    public abstract int k(f.m.c.k.a aVar, int[] iArr, StringBuilder sb);

    public f.m.c.f l(int i, f.m.c.k.a aVar, int[] iArr, Map<DecodeHintType, ?> map) {
        int i2;
        String c;
        f.m.c.h hVar = map == null ? null : (f.m.c.h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        boolean z = true;
        if (hVar != null) {
            hVar.a(new f.m.c.g((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.a;
        sb.setLength(0);
        int k = k(aVar, iArr, sb);
        if (hVar != null) {
            hVar.a(new f.m.c.g(k, i));
        }
        int[] j = j(aVar, k);
        if (hVar != null) {
            hVar.a(new f.m.c.g((j[0] + j[1]) / 2.0f, i));
        }
        int i3 = j[1];
        int i4 = (i3 - j[0]) + i3;
        if (i4 < aVar.l() && aVar.n(i3, i4, false)) {
            String sb2 = sb.toString();
            if (sb2.length() >= 8) {
                if (g(sb2)) {
                    BarcodeFormat p = p();
                    float f2 = i;
                    f.m.c.f fVar = new f.m.c.f(sb2, null, new f.m.c.g[]{new f.m.c.g((iArr[1] + iArr[0]) / 2.0f, f2), new f.m.c.g((j[1] + j[0]) / 2.0f, f2)}, p);
                    try {
                        f.m.c.f a = this.b.a(i, aVar, j[1]);
                        fVar.h(ResultMetadataType.UPC_EAN_EXTENSION, a.f());
                        fVar.g(a.d());
                        fVar.a(a.e());
                        i2 = a.f().length();
                    } catch (ReaderException unused) {
                        i2 = 0;
                    }
                    int[] iArr2 = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS) : null;
                    if (iArr2 != null) {
                        int length = iArr2.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                z = false;
                                break;
                            }
                            if (i2 == iArr2[i5]) {
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    }
                    if ((p == BarcodeFormat.EAN_13 || p == BarcodeFormat.UPC_A) && (c = this.c.c(sb2)) != null) {
                        fVar.h(ResultMetadataType.POSSIBLE_COUNTRY, c);
                    }
                    return fVar;
                }
                throw ChecksumException.getChecksumInstance();
            }
            throw FormatException.getFormatInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public abstract BarcodeFormat p();
}
