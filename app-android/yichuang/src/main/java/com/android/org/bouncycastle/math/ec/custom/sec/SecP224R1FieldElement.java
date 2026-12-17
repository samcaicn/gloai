package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.raw.Mod;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat224;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;
import java.util.Random;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP224R1FieldElement extends ECFieldElement.AbstractFp {
    public static final BigInteger Q = new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));
    public final int[] x;

    public SecP224R1FieldElement(BigInteger bigInteger) {
        if (bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(Q) < 0) {
            int[] fromBigInteger = Nat224.fromBigInteger(bigInteger);
            if (fromBigInteger[6] == -1) {
                if (Nat224.gte(fromBigInteger, SecP224R1Field.P)) {
                    long j = (fromBigInteger[0] & 4294967295L) - (r1[0] & 4294967295L);
                    fromBigInteger[0] = (int) j;
                    long j2 = ((fromBigInteger[1] & 4294967295L) - (r1[1] & 4294967295L)) + (j >> 32);
                    fromBigInteger[1] = (int) j2;
                    long j3 = ((fromBigInteger[2] & 4294967295L) - (r1[2] & 4294967295L)) + (j2 >> 32);
                    fromBigInteger[2] = (int) j3;
                    long j4 = ((fromBigInteger[3] & 4294967295L) - (r1[3] & 4294967295L)) + (j3 >> 32);
                    fromBigInteger[3] = (int) j4;
                    long j5 = ((fromBigInteger[4] & 4294967295L) - (r1[4] & 4294967295L)) + (j4 >> 32);
                    fromBigInteger[4] = (int) j5;
                    long j6 = ((fromBigInteger[5] & 4294967295L) - (r1[5] & 4294967295L)) + (j5 >> 32);
                    fromBigInteger[5] = (int) j6;
                    fromBigInteger[6] = (int) (((fromBigInteger[6] & 4294967295L) - (r1[6] & 4294967295L)) + (j6 >> 32));
                }
            }
            this.x = fromBigInteger;
            return;
        }
        throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement add(ECFieldElement eCFieldElement) {
        int[] iArr = new int[7];
        SecP224R1Field.add(this.x, ((SecP224R1FieldElement) eCFieldElement).x, iArr);
        return new SecP224R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement addOne() {
        int[] iArr = new int[7];
        if (Nat.inc(7, this.x, iArr) != 0 || (iArr[6] == -1 && Nat224.gte(iArr, SecP224R1Field.P))) {
            SecP224R1Field.addPInvTo(iArr);
        }
        return new SecP224R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement divide(ECFieldElement eCFieldElement) {
        int[] iArr = new int[7];
        Mod.checkedModOddInverse(SecP224R1Field.P, ((SecP224R1FieldElement) eCFieldElement).x, iArr);
        SecP224R1Field.multiply(iArr, this.x, iArr);
        return new SecP224R1FieldElement(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SecP224R1FieldElement)) {
            return false;
        }
        return Nat224.eq(this.x, ((SecP224R1FieldElement) obj).x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final int getFieldSize() {
        return Q.bitLength();
    }

    public final int hashCode() {
        return Arrays.hashCode(this.x, 0, 7) ^ Q.hashCode();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement invert() {
        int[] iArr = new int[7];
        Mod.checkedModOddInverse(SecP224R1Field.P, this.x, iArr);
        return new SecP224R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isOne() {
        return Nat224.isOne(this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isZero() {
        return Nat224.isZero(this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement multiply(ECFieldElement eCFieldElement) {
        int[] iArr = new int[7];
        SecP224R1Field.multiply(this.x, ((SecP224R1FieldElement) eCFieldElement).x, iArr);
        return new SecP224R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement negate() {
        int[] iArr = new int[7];
        int[] iArr2 = this.x;
        int isZero = SecP224R1Field.isZero(iArr2);
        int[] iArr3 = SecP224R1Field.P;
        if (isZero != 0) {
            Nat224.sub(iArr3, iArr3, iArr);
        } else {
            Nat224.sub(iArr3, iArr2, iArr);
        }
        return new SecP224R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement sqrt() {
        int i;
        int[] iArr;
        int[] iArr2;
        int[] iArr3 = this.x;
        if (Nat224.isZero(iArr3) || Nat224.isOne(iArr3)) {
            return this;
        }
        int[] iArr4 = new int[7];
        int isZero = SecP224R1Field.isZero(iArr3);
        int[] iArr5 = SecP224R1Field.P;
        if (isZero != 0) {
            Nat224.sub(iArr5, iArr5, iArr4);
        } else {
            Nat224.sub(iArr5, iArr3, iArr4);
        }
        Random random = new Random();
        int[] create = Nat.create(7);
        int i2 = iArr5[6];
        int i3 = i2 | (i2 >>> 1);
        int i4 = i3 | (i3 >>> 2);
        int i5 = i4 | (i4 >>> 4);
        int i6 = i5 | (i5 >>> 8);
        int i7 = (i6 >>> 16) | i6;
        do {
            for (int i8 = 0; i8 != 7; i8++) {
                create[i8] = random.nextInt();
            }
            create[6] = create[6] & i7;
        } while (Nat.gte(7, create, iArr5));
        int[] iArr6 = new int[7];
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        Nat224.copy(iArr3, iArr7);
        int i9 = 0;
        while (true) {
            i = 1;
            if (i9 >= 7) {
                break;
            }
            Nat224.copy(iArr7, iArr8);
            int i10 = 1 << i9;
            int[] iArr9 = new int[14];
            Nat224.square(iArr7, iArr9);
            SecP224R1Field.reduce(iArr9, iArr7);
            while (true) {
                i10--;
                if (i10 > 0) {
                    Nat224.square(iArr7, iArr9);
                    SecP224R1Field.reduce(iArr9, iArr7);
                }
            }
            SecP224R1Field.multiply(iArr7, iArr8, iArr7);
            i9++;
        }
        int[] iArr10 = new int[14];
        Nat224.square(iArr7, iArr10);
        SecP224R1Field.reduce(iArr10, iArr7);
        int i11 = 95;
        while (true) {
            i11--;
            if (i11 <= 0) {
                break;
            }
            Nat224.square(iArr7, iArr10);
            SecP224R1Field.reduce(iArr10, iArr7);
        }
        if (!Nat224.isOne(iArr7)) {
            return null;
        }
        loop5: while (true) {
            int[] iArr11 = new int[7];
            Nat224.copy(create, iArr11);
            int[] iArr12 = new int[7];
            iArr12[0] = i;
            int[] iArr13 = new int[7];
            Nat224.copy(iArr4, iArr13);
            int[] iArr14 = new int[7];
            int[] iArr15 = new int[7];
            int i12 = 0;
            while (i12 < 7) {
                Nat224.copy(iArr11, iArr14);
                Nat224.copy(iArr12, iArr15);
                int i13 = i << i12;
                while (true) {
                    i13--;
                    if (i13 >= 0) {
                        SecP224R1Field.multiply(iArr12, iArr11, iArr12);
                        SecP224R1Field.twice(iArr12, iArr12);
                        SecP224R1Field.square(iArr11, iArr6);
                        SecP224R1Field.add(iArr13, iArr6, iArr11);
                        SecP224R1Field.multiply(iArr13, iArr6, iArr13);
                        SecP224R1Field.reduce32(Nat.shiftUpBits(7, iArr13, 2, 0), iArr13);
                    }
                }
                SecP224R1Field.multiply(iArr12, iArr15, iArr6);
                SecP224R1Field.multiply(iArr6, iArr4, iArr6);
                SecP224R1Field.multiply(iArr11, iArr14, iArr13);
                SecP224R1Field.add(iArr13, iArr6, iArr13);
                SecP224R1Field.multiply(iArr11, iArr15, iArr6);
                Nat224.copy(iArr13, iArr11);
                SecP224R1Field.multiply(iArr12, iArr14, iArr12);
                SecP224R1Field.add(iArr12, iArr6, iArr12);
                SecP224R1Field.square(iArr12, iArr13);
                SecP224R1Field.multiply(iArr13, iArr4, iArr13);
                i12++;
                i = 1;
            }
            iArr = new int[7];
            iArr2 = new int[7];
            for (int i14 = 1; i14 < 96; i14++) {
                Nat224.copy(iArr11, iArr);
                Nat224.copy(iArr12, iArr2);
                SecP224R1Field.multiply(iArr12, iArr11, iArr12);
                SecP224R1Field.twice(iArr12, iArr12);
                SecP224R1Field.square(iArr11, iArr6);
                SecP224R1Field.add(iArr13, iArr6, iArr11);
                SecP224R1Field.multiply(iArr13, iArr6, iArr13);
                SecP224R1Field.reduce32(Nat.shiftUpBits(7, iArr13, 2, 0), iArr13);
                if (Nat224.isZero(iArr11)) {
                    break loop5;
                }
            }
            if (Nat.inc(7, create, create) != 0 || (create[6] == -1 && Nat224.gte(create, iArr5))) {
                SecP224R1Field.addPInvTo(create);
            }
            i = 1;
        }
        Mod.checkedModOddInverse(iArr5, iArr2, iArr6);
        SecP224R1Field.multiply(iArr6, iArr, iArr6);
        SecP224R1Field.square(iArr6, create);
        if (Nat224.eq(iArr3, create)) {
            return new SecP224R1FieldElement(iArr6);
        }
        return null;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement square() {
        int[] iArr = new int[7];
        SecP224R1Field.square(this.x, iArr);
        return new SecP224R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement subtract(ECFieldElement eCFieldElement) {
        int[] iArr = new int[7];
        SecP224R1Field.subtract(this.x, ((SecP224R1FieldElement) eCFieldElement).x, iArr);
        return new SecP224R1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean testBitZero() {
        if (Nat224.getBit(this.x) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final BigInteger toBigInteger() {
        return Nat224.toBigInteger(this.x);
    }

    public SecP224R1FieldElement(int[] iArr) {
        this.x = iArr;
    }
}
