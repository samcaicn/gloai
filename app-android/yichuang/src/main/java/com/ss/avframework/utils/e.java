package com.ss.avframework.utils;

import android.util.AndroidRuntimeException;
import com.ss.texturerender.TextureRenderKeys;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: MiscUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private static AtomicInteger a = new AtomicInteger(0);

    public static String a(String str) {
        String str2 = System.currentTimeMillis() + "-" + a.incrementAndGet();
        if (str == null) {
            return str2;
        }
        return str + "-" + str2;
    }

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public static boolean a(int i, int i2, int i3, int i4, int[] iArr) {
        ?? r5;
        char c;
        int i5;
        int i6;
        boolean z;
        char c2;
        int i7 = iArr[0];
        int i8 = iArr[1];
        if (iArr == null || iArr.length < 2) {
            return false;
        }
        if (i8 > 1 && i7 > 1) {
            AVLog.f("MiscUtils", "Using default adapted resolution(" + i7 + TextureRenderKeys.KEY_IS_X + i8 + ")");
            return true;
        }
        if ((i < 1 || i2 < 1) && (i3 < 1 || i4 < 1)) {
            return false;
        }
        if (i3 < 1) {
            r5 = 1;
            c = 0;
        } else {
            if (i4 >= 1) {
                if (i < 1 || i2 < 1) {
                    iArr[0] = i3;
                    iArr[1] = i4;
                    AVLog.f("MiscUtils", "Using reference resolution as adapted resolution(" + i3 + TextureRenderKeys.KEY_IS_X + i4 + ")");
                    return true;
                }
                if (i2 < 1 || i < 1 || i3 < 1 || i4 < 1) {
                    throw new AndroidRuntimeException("BUG");
                }
                int max = Math.max(i, i2);
                int min = Math.min(i, i2);
                while (true) {
                    int i9 = min;
                    i5 = max;
                    max = i9;
                    if (max == 0) {
                        break;
                    }
                    min = i5 % max;
                }
                int i10 = i / i5;
                int i11 = i2 / i5;
                int i12 = i4 * i3;
                float f2 = ((i3 * 1.0f) / i4) / ((i * 1.0f) / i2);
                if (f2 >= 1.0f) {
                    i6 = i3 / i10;
                } else {
                    i6 = i4 / i11;
                }
                while (i6 <= i5) {
                    int i13 = i10 * i6;
                    int i14 = i7;
                    int i15 = i11 * i6;
                    int i16 = i8;
                    if (i13 * i15 >= i12 && ((f2 >= 1.0f && i13 >= i3) || (f2 <= 1.0f && i15 >= i4))) {
                        i8 = i15;
                        i7 = i13;
                        z = true;
                        break;
                    }
                    i6++;
                    i7 = i14;
                    i8 = i16;
                }
                z = false;
                if (!z && i6 >= i5) {
                    i7 = i;
                    i8 = i2;
                    z = true;
                }
                if (z) {
                    c2 = 2;
                    i7 = ((i7 + 1) / 2) * 2;
                    i8 = ((i8 + 1) / 2) * 2;
                } else {
                    c2 = 2;
                }
                Object[] objArr = new Object[8];
                objArr[0] = Integer.valueOf(i7);
                objArr[1] = Integer.valueOf(i8);
                objArr[c2] = Integer.valueOf(i10);
                objArr[3] = Integer.valueOf(i11);
                objArr[4] = Integer.valueOf(i);
                objArr[5] = Integer.valueOf(i2);
                objArr[6] = Integer.valueOf(i3);
                objArr[7] = Integer.valueOf(i4);
                String format = String.format("adapted resolution(%dx%d) aspect(%dx%d) cap(%dx%d) ref(%dx%d)", objArr);
                if (!z) {
                    return z;
                }
                iArr[0] = i7;
                iArr[1] = i8;
                AVLog.f("MiscUtils", "Find best " + format);
                return true;
            }
            c = 0;
            r5 = 1;
        }
        iArr[c] = i;
        iArr[r5] = i2;
        AVLog.f("MiscUtils", "Using source resolution as adapted resolution(" + i + TextureRenderKeys.KEY_IS_X + i2 + ")");
        return r5;
    }
}
