package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.raw.Mod;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat224;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP224K1FieldElement extends ECFieldElement.AbstractFp {
    public final int[] x;
    public static final BigInteger Q = new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));
    public static final int[] PRECOMP_POW2 = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};

    public SecP224K1FieldElement(BigInteger bigInteger) {
        if (bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(Q) < 0) {
            int[] fromBigInteger = Nat224.fromBigInteger(bigInteger);
            if (fromBigInteger[6] == -1 && Nat224.gte(fromBigInteger, SecP224K1Field.P)) {
                Nat.add33To(7, 6803, fromBigInteger);
            }
            this.x = fromBigInteger;
            return;
        }
        throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement add(ECFieldElement eCFieldElement) {
        int[] iArr = new int[7];
        if (Nat224.add(this.x, ((SecP224K1FieldElement) eCFieldElement).x, iArr) != 0 || (iArr[6] == -1 && Nat224.gte(iArr, SecP224K1Field.P))) {
            Nat.add33To(7, 6803, iArr);
        }
        return new SecP224K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement addOne() {
        int[] iArr = new int[7];
        if (Nat.inc(7, this.x, iArr) != 0 || (iArr[6] == -1 && Nat224.gte(iArr, SecP224K1Field.P))) {
            Nat.add33To(7, 6803, iArr);
        }
        return new SecP224K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement divide(ECFieldElement eCFieldElement) {
        int[] iArr = new int[7];
        Mod.checkedModOddInverse(SecP224K1Field.P, ((SecP224K1FieldElement) eCFieldElement).x, iArr);
        SecP224K1Field.multiply(iArr, this.x, iArr);
        return new SecP224K1FieldElement(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SecP224K1FieldElement)) {
            return false;
        }
        return Nat224.eq(this.x, ((SecP224K1FieldElement) obj).x);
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
        Mod.checkedModOddInverse(SecP224K1Field.P, this.x, iArr);
        return new SecP224K1FieldElement(iArr);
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
        SecP224K1Field.multiply(this.x, ((SecP224K1FieldElement) eCFieldElement).x, iArr);
        return new SecP224K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement negate() {
        int[] iArr = new int[7];
        int[] iArr2 = this.x;
        int isZero = SecP224K1Field.isZero(iArr2);
        int[] iArr3 = SecP224K1Field.P;
        if (isZero != 0) {
            Nat224.sub(iArr3, iArr3, iArr);
        } else {
            Nat224.sub(iArr3, iArr2, iArr);
        }
        return new SecP224K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement sqrt() {
        int[] iArr = this.x;
        if (!Nat224.isZero(iArr) && !Nat224.isOne(iArr)) {
            int[] iArr2 = new int[7];
            SecP224K1Field.square(iArr, iArr2);
            SecP224K1Field.multiply(iArr2, iArr, iArr2);
            SecP224K1Field.square(iArr2, iArr2);
            SecP224K1Field.multiply(iArr2, iArr, iArr2);
            int[] iArr3 = new int[7];
            SecP224K1Field.square(iArr2, iArr3);
            SecP224K1Field.multiply(iArr3, iArr, iArr3);
            int[] iArr4 = new int[7];
            SecP224K1Field.squareN(4, iArr3, iArr4);
            SecP224K1Field.multiply(iArr4, iArr3, iArr4);
            int[] iArr5 = new int[7];
            SecP224K1Field.squareN(3, iArr4, iArr5);
            SecP224K1Field.multiply(iArr5, iArr2, iArr5);
            SecP224K1Field.squareN(8, iArr5, iArr5);
            SecP224K1Field.multiply(iArr5, iArr4, iArr5);
            SecP224K1Field.squareN(4, iArr5, iArr4);
            SecP224K1Field.multiply(iArr4, iArr3, iArr4);
            SecP224K1Field.squareN(19, iArr4, iArr3);
            SecP224K1Field.multiply(iArr3, iArr5, iArr3);
            int[] iArr6 = new int[7];
            SecP224K1Field.squareN(42, iArr3, iArr6);
            SecP224K1Field.multiply(iArr6, iArr3, iArr6);
            SecP224K1Field.squareN(23, iArr6, iArr3);
            SecP224K1Field.multiply(iArr3, iArr4, iArr3);
            SecP224K1Field.squareN(84, iArr3, iArr4);
            SecP224K1Field.multiply(iArr4, iArr6, iArr4);
            SecP224K1Field.squareN(20, iArr4, iArr4);
            SecP224K1Field.multiply(iArr4, iArr5, iArr4);
            SecP224K1Field.squareN(3, iArr4, iArr4);
            SecP224K1Field.multiply(iArr4, iArr, iArr4);
            SecP224K1Field.squareN(2, iArr4, iArr4);
            SecP224K1Field.multiply(iArr4, iArr, iArr4);
            SecP224K1Field.squareN(4, iArr4, iArr4);
            SecP224K1Field.multiply(iArr4, iArr2, iArr4);
            SecP224K1Field.square(iArr4, iArr4);
            SecP224K1Field.square(iArr4, iArr6);
            if (Nat224.eq(iArr, iArr6)) {
                return new SecP224K1FieldElement(iArr4);
            }
            SecP224K1Field.multiply(iArr4, PRECOMP_POW2, iArr4);
            SecP224K1Field.square(iArr4, iArr6);
            if (Nat224.eq(iArr, iArr6)) {
                return new SecP224K1FieldElement(iArr4);
            }
            return null;
        }
        return this;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement square() {
        int[] iArr = new int[7];
        SecP224K1Field.square(this.x, iArr);
        return new SecP224K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement subtract(ECFieldElement eCFieldElement) {
        int[] iArr = new int[7];
        SecP224K1Field.subtract(this.x, ((SecP224K1FieldElement) eCFieldElement).x, iArr);
        return new SecP224K1FieldElement(iArr);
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

    public SecP224K1FieldElement(int[] iArr) {
        this.x = iArr;
    }
}
