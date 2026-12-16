package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.raw.Mod;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP521R1FieldElement extends ECFieldElement.AbstractFp {
    public static final BigInteger Q = new BigInteger(1, Hex.decodeStrict("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));
    public final int[] x;

    public SecP521R1FieldElement(BigInteger bigInteger) {
        if (bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(Q) < 0) {
            int[] fromBigInteger = Nat.fromBigInteger(521, bigInteger);
            if (Nat.eq(17, fromBigInteger, SecP521R1Field.P)) {
                Nat.zero(17, fromBigInteger);
            }
            this.x = fromBigInteger;
            return;
        }
        throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement add(ECFieldElement eCFieldElement) {
        int[] create = Nat.create(17);
        SecP521R1Field.add(this.x, ((SecP521R1FieldElement) eCFieldElement).x, create);
        return new SecP521R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement addOne() {
        int[] create = Nat.create(17);
        int[] iArr = this.x;
        int inc = Nat.inc(16, iArr, create) + iArr[16];
        if (inc > 511 || (inc == 511 && Nat.eq(16, create, SecP521R1Field.P))) {
            inc = (Nat.inc(16, create) + inc) & 511;
        }
        create[16] = inc;
        return new SecP521R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement divide(ECFieldElement eCFieldElement) {
        int[] create = Nat.create(17);
        Mod.checkedModOddInverse(SecP521R1Field.P, ((SecP521R1FieldElement) eCFieldElement).x, create);
        SecP521R1Field.multiply(create, this.x, create);
        return new SecP521R1FieldElement(create);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SecP521R1FieldElement)) {
            return false;
        }
        return Nat.eq(17, this.x, ((SecP521R1FieldElement) obj).x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final int getFieldSize() {
        return Q.bitLength();
    }

    public final int hashCode() {
        return Arrays.hashCode(this.x, 0, 17) ^ Q.hashCode();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement invert() {
        int[] create = Nat.create(17);
        Mod.checkedModOddInverse(SecP521R1Field.P, this.x, create);
        return new SecP521R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isOne() {
        return Nat.isOne(17, this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isZero() {
        return Nat.isZero(17, this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement multiply(ECFieldElement eCFieldElement) {
        int[] create = Nat.create(17);
        SecP521R1Field.multiply(this.x, ((SecP521R1FieldElement) eCFieldElement).x, create);
        return new SecP521R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement negate() {
        int[] create = Nat.create(17);
        int[] iArr = this.x;
        int isZero = SecP521R1Field.isZero(iArr);
        int[] iArr2 = SecP521R1Field.P;
        if (isZero != 0) {
            Nat.sub(17, iArr2, iArr2, create);
        } else {
            Nat.sub(17, iArr2, iArr, create);
        }
        return new SecP521R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement sqrt() {
        int[] iArr = this.x;
        if (!Nat.isZero(17, iArr) && !Nat.isOne(17, iArr)) {
            int[] create = Nat.create(17);
            int[] create2 = Nat.create(17);
            int[] create3 = Nat.create(33);
            SecP521R1Field.implSquare(iArr, create3);
            SecP521R1Field.reduce(create3, create);
            int i = 519;
            while (true) {
                i--;
                if (i <= 0) {
                    break;
                }
                SecP521R1Field.implSquare(create, create3);
                SecP521R1Field.reduce(create3, create);
            }
            SecP521R1Field.square(create, create2);
            if (Nat.eq(17, iArr, create2)) {
                return new SecP521R1FieldElement(create);
            }
            return null;
        }
        return this;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement square() {
        int[] create = Nat.create(17);
        SecP521R1Field.square(this.x, create);
        return new SecP521R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement subtract(ECFieldElement eCFieldElement) {
        int[] create = Nat.create(17);
        SecP521R1Field.subtract(this.x, ((SecP521R1FieldElement) eCFieldElement).x, create);
        return new SecP521R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean testBitZero() {
        if (Nat.getBit(this.x, 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final BigInteger toBigInteger() {
        return Nat.toBigInteger(17, this.x);
    }

    public SecP521R1FieldElement(int[] iArr) {
        this.x = iArr;
    }
}
