package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat256;
import com.android.org.bouncycastle.util.Pack;
import java.security.SecureRandom;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class SecP521R1Field {
    public static final int[] P = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 511};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        int add = Nat.add(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (add > 511 || (add == 511 && Nat.eq(16, iArr3, P))) {
            add = (Nat.inc(16, iArr3) + add) & 511;
        }
        iArr3[16] = add;
    }

    public static void implSquare(int[] iArr, int[] iArr2) {
        Nat256.square(iArr, iArr2);
        Nat256.square(iArr, 8, iArr2, 16);
        int addToEachOther = Nat256.addToEachOther(iArr2, 8, iArr2, 16);
        int addTo = Nat256.addTo(iArr2, 24, iArr2, 16, Nat256.addTo(iArr2, 0, iArr2, 8, 0) + addToEachOther) + addToEachOther;
        int[] create = Nat256.create();
        Nat256.diff(iArr, 8, iArr, 0, create, 0);
        int[] createExt = Nat256.createExt();
        Nat256.square(create, createExt);
        Nat.addWordAt(32, Nat.subFrom(16, createExt, 0, iArr2, 8) + addTo, iArr2, 24);
        int i = iArr[16];
        iArr2[32] = (i * i) + Nat.mulWordAddTo(16, i << 1, iArr, 0, iArr2, 16);
    }

    public static int isZero(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 17; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z;
        int subFrom;
        int[] create = Nat.create(33);
        Nat256.mul(iArr, iArr2, create);
        Nat256.mul(iArr, 8, iArr2, 8, create, 16);
        int addToEachOther = Nat256.addToEachOther(create, 8, create, 16);
        int addTo = Nat256.addTo(create, 24, create, 16, Nat256.addTo(create, 0, create, 8, 0) + addToEachOther) + addToEachOther;
        int[] create2 = Nat256.create();
        int[] create3 = Nat256.create();
        if (Nat256.diff(iArr, 8, iArr, 0, create2, 0) != Nat256.diff(iArr2, 8, iArr2, 0, create3, 0)) {
            z = true;
        } else {
            z = false;
        }
        int[] createExt = Nat256.createExt();
        Nat256.mul(create2, create3, createExt);
        if (z) {
            subFrom = Nat.addTo(16, createExt, 0, create, 8);
        } else {
            subFrom = Nat.subFrom(16, createExt, 0, create, 8);
        }
        Nat.addWordAt(32, addTo + subFrom, create, 24);
        int i = iArr[16];
        int i2 = iArr2[16];
        create[32] = (i * i2) + Nat.mul31BothAdd(16, i, iArr2, i2, iArr, create, 16);
        reduce(create, iArr3);
    }

    public static void random(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[68];
        do {
            secureRandom.nextBytes(bArr);
            Pack.littleEndianToInt(bArr, iArr, 17);
            iArr[16] = iArr[16] & 511;
        } while (Nat.lessThan(17, iArr, P) == 0);
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        int i = iArr[32];
        int addTo = Nat.addTo(16, iArr, iArr2) + (Nat.shiftDownBits(16, iArr, 16, 9, i, iArr2, 0) >>> 23) + (i >>> 9);
        if (addTo > 511 || (addTo == 511 && Nat.eq(16, iArr2, P))) {
            addTo = (Nat.inc(16, iArr2) + addTo) & 511;
        }
        iArr2[16] = addTo;
    }

    public static void reduce23(int[] iArr) {
        int i = iArr[16];
        int addWordTo = Nat.addWordTo(16, i >>> 9, iArr) + (i & 511);
        if (addWordTo > 511 || (addWordTo == 511 && Nat.eq(16, iArr, P))) {
            addWordTo = (Nat.inc(16, iArr) + addWordTo) & 511;
        }
        iArr[16] = addWordTo;
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] create = Nat.create(33);
        implSquare(iArr, create);
        reduce(create, iArr2);
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        int sub = (Nat.sub(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (sub < 0) {
            sub = (Nat.dec(16, iArr3) + sub) & 511;
        }
        iArr3[16] = sub;
    }
}
