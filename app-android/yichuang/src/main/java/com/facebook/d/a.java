package com.facebook.d;

import com.facebook.common.internal.f;
import com.facebook.common.internal.h;
import com.facebook.d.c;
import javax.annotation.Nullable;

/* compiled from: DefaultImageFormatChecker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements c.a {
    private static final byte[] b;
    private static final int c;
    private static final byte[] d;
    private static final int e;
    private static final byte[] f = e.a("GIF87a");
    private static final byte[] g = e.a("GIF89a");
    private static final byte[] h;
    private static final int i;
    private static final byte[] j;
    private static final int k;
    private static final String[] l;
    private static final int m;
    final int a = f.a(21, 20, c, e, 6, i, k, m);

    @Override // com.facebook.d.c.a
    public int a() {
        return this.a;
    }

    @Override // com.facebook.d.c.a
    @Nullable
    public final c a(byte[] bArr, int i2) {
        h.a(bArr);
        if (com.facebook.common.k.c.b(bArr, 0, i2)) {
            return b(bArr, i2);
        }
        if (c(bArr, i2)) {
            return b.a;
        }
        if (d(bArr, i2)) {
            return b.b;
        }
        if (e(bArr, i2)) {
            return b.c;
        }
        if (f(bArr, i2)) {
            return b.d;
        }
        if (g(bArr, i2)) {
            return b.e;
        }
        if (h(bArr, i2)) {
            return b.k;
        }
        return c.a;
    }

    private static c b(byte[] bArr, int i2) {
        h.a(com.facebook.common.k.c.b(bArr, 0, i2));
        if (com.facebook.common.k.c.b(bArr, 0)) {
            return b.f;
        }
        if (com.facebook.common.k.c.c(bArr, 0)) {
            return b.g;
        }
        if (com.facebook.common.k.c.a(bArr, 0, i2)) {
            if (com.facebook.common.k.c.a(bArr, 0)) {
                return b.j;
            }
            if (com.facebook.common.k.c.d(bArr, 0)) {
                return b.i;
            }
            return b.h;
        }
        return c.a;
    }

    static {
        byte[] bArr = {-1, -40, -1};
        b = bArr;
        c = bArr.length;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        d = bArr2;
        e = bArr2.length;
        byte[] a = e.a("BM");
        h = a;
        i = a.length;
        byte[] bArr3 = {0, 0, 1, 0};
        j = bArr3;
        k = bArr3.length;
        String[] strArr = {"heic", "heix", "hevc", "hevx", "mif1", "msf1"};
        l = strArr;
        m = e.a("ftyp" + strArr[0]).length;
    }

    private static boolean c(byte[] bArr, int i2) {
        byte[] bArr2 = b;
        return i2 >= bArr2.length && e.a(bArr, bArr2);
    }

    private static boolean d(byte[] bArr, int i2) {
        byte[] bArr2 = d;
        return i2 >= bArr2.length && e.a(bArr, bArr2);
    }

    private static boolean e(byte[] bArr, int i2) {
        if (i2 < 6) {
            return false;
        }
        return e.a(bArr, f) || e.a(bArr, g);
    }

    private static boolean f(byte[] bArr, int i2) {
        byte[] bArr2 = h;
        if (i2 < bArr2.length) {
            return false;
        }
        return e.a(bArr, bArr2);
    }

    private static boolean g(byte[] bArr, int i2) {
        byte[] bArr2 = j;
        if (i2 < bArr2.length) {
            return false;
        }
        return e.a(bArr, bArr2);
    }

    private static boolean h(byte[] bArr, int i2) {
        if (i2 < m || bArr[3] < 8) {
            return false;
        }
        for (String str : l) {
            if (e.a(bArr, bArr.length, e.a("ftyp" + str), m) > -1) {
                return true;
            }
        }
        return false;
    }
}
