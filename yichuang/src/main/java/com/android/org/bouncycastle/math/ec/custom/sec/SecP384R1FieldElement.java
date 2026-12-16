package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.raw.Mod;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP384R1FieldElement extends ECFieldElement.AbstractFp {
    public static final BigInteger Q = new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));
    public final int[] x;

    public SecP384R1FieldElement(BigInteger bigInteger) {
        if (bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(Q) < 0) {
            int[] fromBigInteger = Nat.fromBigInteger(384, bigInteger);
            if (fromBigInteger[11] == -1) {
                int[] iArr = SecP384R1Field.P;
                if (Nat.gte(12, fromBigInteger, iArr)) {
                    Nat.subFrom(12, iArr, fromBigInteger);
                }
            }
            this.x = fromBigInteger;
            return;
        }
        throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement add(ECFieldElement eCFieldElement) {
        int[] create = Nat.create(12);
        if (Nat.add(12, this.x, ((SecP384R1FieldElement) eCFieldElement).x, create) != 0 || (create[11] == -1 && Nat.gte(12, create, SecP384R1Field.P))) {
            SecP384R1Field.addPInvTo(create);
        }
        return new SecP384R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement addOne() {
        int[] create = Nat.create(12);
        if (Nat.inc(12, this.x, create) != 0 || (create[11] == -1 && Nat.gte(12, create, SecP384R1Field.P))) {
            SecP384R1Field.addPInvTo(create);
        }
        return new SecP384R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement divide(ECFieldElement eCFieldElement) {
        int[] create = Nat.create(12);
        Mod.checkedModOddInverse(SecP384R1Field.P, ((SecP384R1FieldElement) eCFieldElement).x, create);
        SecP384R1Field.multiply(create, this.x, create);
        return new SecP384R1FieldElement(create);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SecP384R1FieldElement)) {
            return false;
        }
        return Nat.eq(12, this.x, ((SecP384R1FieldElement) obj).x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final int getFieldSize() {
        return Q.bitLength();
    }

    public final int hashCode() {
        return Arrays.hashCode(this.x, 0, 12) ^ Q.hashCode();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement invert() {
        int[] create = Nat.create(12);
        Mod.checkedModOddInverse(SecP384R1Field.P, this.x, create);
        return new SecP384R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isOne() {
        return Nat.isOne(12, this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isZero() {
        return Nat.isZero(12, this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement multiply(ECFieldElement eCFieldElement) {
        int[] create = Nat.create(12);
        SecP384R1Field.multiply(this.x, ((SecP384R1FieldElement) eCFieldElement).x, create);
        return new SecP384R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement negate() {
        int[] create = Nat.create(12);
        int[] iArr = this.x;
        int isZero = SecP384R1Field.isZero(iArr);
        int[] iArr2 = SecP384R1Field.P;
        if (isZero != 0) {
            Nat.sub(12, iArr2, iArr2, create);
        } else {
            Nat.sub(12, iArr2, iArr, create);
        }
        return new SecP384R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement sqrt() {
        int[] iArr = this.x;
        if (!Nat.isZero(12, iArr) && !Nat.isOne(12, iArr)) {
            int[] create = Nat.create(12);
            int[] create2 = Nat.create(12);
            int[] create3 = Nat.create(12);
            int[] create4 = Nat.create(12);
            SecP384R1Field.square(iArr, create);
            SecP384R1Field.multiply(create, iArr, create);
            SecP384R1Field.squareN(2, create, create2);
            SecP384R1Field.multiply(create2, create, create2);
            SecP384R1Field.square(create2, create2);
            SecP384R1Field.multiply(create2, iArr, create2);
            SecP384R1Field.squareN(5, create2, create3);
            SecP384R1Field.multiply(create3, create2, create3);
            SecP384R1Field.squareN(5, create3, create4);
            SecP384R1Field.multiply(create4, create2, create4);
            SecP384R1Field.squareN(15, create4, create2);
            SecP384R1Field.multiply(create2, create4, create2);
            SecP384R1Field.squareN(2, create2, create3);
            SecP384R1Field.multiply(create, create3, create);
            SecP384R1Field.squareN(28, create3, create3);
            SecP384R1Field.multiply(create2, create3, create2);
            SecP384R1Field.squareN(60, create2, create3);
            SecP384R1Field.multiply(create3, create2, create3);
            SecP384R1Field.squareN(120, create3, create2);
            SecP384R1Field.multiply(create2, create3, create2);
            SecP384R1Field.squareN(15, create2, create2);
            SecP384R1Field.multiply(create2, create4, create2);
            SecP384R1Field.squareN(33, create2, create2);
            SecP384R1Field.multiply(create2, create, create2);
            SecP384R1Field.squareN(64, create2, create2);
            SecP384R1Field.multiply(create2, iArr, create2);
            SecP384R1Field.squareN(30, create2, create);
            SecP384R1Field.square(create, create2);
            if (Nat.eq(12, iArr, create2)) {
                return new SecP384R1FieldElement(create);
            }
            return null;
        }
        return this;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement square() {
        int[] create = Nat.create(12);
        SecP384R1Field.square(this.x, create);
        return new SecP384R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement subtract(ECFieldElement eCFieldElement) {
        int[] create = Nat.create(12);
        SecP384R1Field.subtract(this.x, ((SecP384R1FieldElement) eCFieldElement).x, create);
        return new SecP384R1FieldElement(create);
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
        return Nat.toBigInteger(12, this.x);
    }

    public SecP384R1FieldElement(int[] iArr) {
        this.x = iArr;
    }
}
