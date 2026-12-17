package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.raw.Mod;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat192;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP192K1FieldElement extends ECFieldElement.AbstractFp {
    public static final BigInteger Q = new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));
    public final int[] x;

    public SecP192K1FieldElement(BigInteger bigInteger) {
        if (bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(Q) < 0) {
            int[] fromBigInteger = Nat192.fromBigInteger(bigInteger);
            if (fromBigInteger[5] == -1) {
                int[] iArr = SecP192K1Field.P;
                if (Nat192.gte(fromBigInteger, iArr)) {
                    Nat192.subFrom(iArr, fromBigInteger);
                }
            }
            this.x = fromBigInteger;
            return;
        }
        throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement add(ECFieldElement eCFieldElement) {
        int[] iArr = new int[6];
        if (Nat192.add(this.x, ((SecP192K1FieldElement) eCFieldElement).x, iArr) != 0 || (iArr[5] == -1 && Nat192.gte(iArr, SecP192K1Field.P))) {
            Nat.add33To(6, 4553, iArr);
        }
        return new SecP192K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement addOne() {
        int[] iArr = new int[6];
        if (Nat.inc(6, this.x, iArr) != 0 || (iArr[5] == -1 && Nat192.gte(iArr, SecP192K1Field.P))) {
            Nat.add33To(6, 4553, iArr);
        }
        return new SecP192K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement divide(ECFieldElement eCFieldElement) {
        int[] iArr = new int[6];
        Mod.checkedModOddInverse(SecP192K1Field.P, ((SecP192K1FieldElement) eCFieldElement).x, iArr);
        SecP192K1Field.multiply(iArr, this.x, iArr);
        return new SecP192K1FieldElement(iArr);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SecP192K1FieldElement)) {
            return false;
        }
        return Nat192.eq(this.x, ((SecP192K1FieldElement) obj).x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final int getFieldSize() {
        return Q.bitLength();
    }

    public final int hashCode() {
        return Arrays.hashCode(this.x, 0, 6) ^ Q.hashCode();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement invert() {
        int[] iArr = new int[6];
        Mod.checkedModOddInverse(SecP192K1Field.P, this.x, iArr);
        return new SecP192K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isOne() {
        return Nat192.isOne(this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isZero() {
        return Nat192.isZero(this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement multiply(ECFieldElement eCFieldElement) {
        int[] iArr = new int[6];
        SecP192K1Field.multiply(this.x, ((SecP192K1FieldElement) eCFieldElement).x, iArr);
        return new SecP192K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement negate() {
        int[] iArr = new int[6];
        int[] iArr2 = this.x;
        int isZero = SecP192K1Field.isZero(iArr2);
        int[] iArr3 = SecP192K1Field.P;
        if (isZero != 0) {
            Nat192.sub(iArr3, iArr3, iArr);
        } else {
            Nat192.sub(iArr3, iArr2, iArr);
        }
        return new SecP192K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement sqrt() {
        int[] iArr = this.x;
        if (!Nat192.isZero(iArr) && !Nat192.isOne(iArr)) {
            int[] iArr2 = new int[6];
            SecP192K1Field.square(iArr, iArr2);
            SecP192K1Field.multiply(iArr2, iArr, iArr2);
            int[] iArr3 = new int[6];
            SecP192K1Field.square(iArr2, iArr3);
            SecP192K1Field.multiply(iArr3, iArr, iArr3);
            int[] iArr4 = new int[6];
            SecP192K1Field.squareN(3, iArr3, iArr4);
            SecP192K1Field.multiply(iArr4, iArr3, iArr4);
            SecP192K1Field.squareN(2, iArr4, iArr4);
            SecP192K1Field.multiply(iArr4, iArr2, iArr4);
            SecP192K1Field.squareN(8, iArr4, iArr2);
            SecP192K1Field.multiply(iArr2, iArr4, iArr2);
            SecP192K1Field.squareN(3, iArr2, iArr4);
            SecP192K1Field.multiply(iArr4, iArr3, iArr4);
            int[] iArr5 = new int[6];
            SecP192K1Field.squareN(16, iArr4, iArr5);
            SecP192K1Field.multiply(iArr5, iArr2, iArr5);
            SecP192K1Field.squareN(35, iArr5, iArr2);
            SecP192K1Field.multiply(iArr2, iArr5, iArr2);
            SecP192K1Field.squareN(70, iArr2, iArr5);
            SecP192K1Field.multiply(iArr5, iArr2, iArr5);
            SecP192K1Field.squareN(19, iArr5, iArr2);
            SecP192K1Field.multiply(iArr2, iArr4, iArr2);
            SecP192K1Field.squareN(20, iArr2, iArr2);
            SecP192K1Field.multiply(iArr2, iArr4, iArr2);
            SecP192K1Field.squareN(4, iArr2, iArr2);
            SecP192K1Field.multiply(iArr2, iArr3, iArr2);
            SecP192K1Field.squareN(6, iArr2, iArr2);
            SecP192K1Field.multiply(iArr2, iArr3, iArr2);
            SecP192K1Field.square(iArr2, iArr2);
            SecP192K1Field.square(iArr2, iArr3);
            if (Nat192.eq(iArr, iArr3)) {
                return new SecP192K1FieldElement(iArr2);
            }
            return null;
        }
        return this;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement square() {
        int[] iArr = new int[6];
        SecP192K1Field.square(this.x, iArr);
        return new SecP192K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement subtract(ECFieldElement eCFieldElement) {
        int[] iArr = new int[6];
        SecP192K1Field.subtract(this.x, ((SecP192K1FieldElement) eCFieldElement).x, iArr);
        return new SecP192K1FieldElement(iArr);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean testBitZero() {
        if (Nat192.getBit(this.x) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final BigInteger toBigInteger() {
        return Nat192.toBigInteger(this.x);
    }

    public SecP192K1FieldElement(int[] iArr) {
        this.x = iArr;
    }
}
