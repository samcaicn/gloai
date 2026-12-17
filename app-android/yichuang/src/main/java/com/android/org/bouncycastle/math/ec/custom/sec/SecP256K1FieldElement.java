package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.raw.Mod;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat256;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP256K1FieldElement extends ECFieldElement.AbstractFp {
    public static final BigInteger Q = new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));
    public final int[] x;

    public SecP256K1FieldElement(BigInteger bigInteger) {
        if (bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(Q) < 0) {
            int[] fromBigInteger = Nat256.fromBigInteger(bigInteger);
            if (fromBigInteger[7] == -1) {
                int[] iArr = SecP256K1Field.P;
                if (Nat256.gte(fromBigInteger, iArr)) {
                    Nat256.subFrom(iArr, fromBigInteger);
                }
            }
            this.x = fromBigInteger;
            return;
        }
        throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement add(ECFieldElement eCFieldElement) {
        int[] create = Nat256.create();
        if (Nat256.add(this.x, ((SecP256K1FieldElement) eCFieldElement).x, create) != 0 || (create[7] == -1 && Nat256.gte(create, SecP256K1Field.P))) {
            Nat.add33To(8, 977, create);
        }
        return new SecP256K1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement addOne() {
        int[] create = Nat256.create();
        if (Nat.inc(8, this.x, create) != 0 || (create[7] == -1 && Nat256.gte(create, SecP256K1Field.P))) {
            Nat.add33To(8, 977, create);
        }
        return new SecP256K1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement divide(ECFieldElement eCFieldElement) {
        int[] create = Nat256.create();
        Mod.checkedModOddInverse(SecP256K1Field.P, ((SecP256K1FieldElement) eCFieldElement).x, create);
        SecP256K1Field.multiply(create, this.x, create);
        return new SecP256K1FieldElement(create);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SecP256K1FieldElement)) {
            return false;
        }
        return Nat256.eq(this.x, ((SecP256K1FieldElement) obj).x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final int getFieldSize() {
        return Q.bitLength();
    }

    public final int hashCode() {
        return Arrays.hashCode(this.x, 0, 8) ^ Q.hashCode();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement invert() {
        int[] create = Nat256.create();
        Mod.checkedModOddInverse(SecP256K1Field.P, this.x, create);
        return new SecP256K1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isOne() {
        return Nat256.isOne(this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean isZero() {
        return Nat256.isZero(this.x);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement multiply(ECFieldElement eCFieldElement) {
        int[] create = Nat256.create();
        SecP256K1Field.multiply(this.x, ((SecP256K1FieldElement) eCFieldElement).x, create);
        return new SecP256K1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement negate() {
        int[] create = Nat256.create();
        int[] iArr = this.x;
        int isZero = SecP256K1Field.isZero(iArr);
        int[] iArr2 = SecP256K1Field.P;
        if (isZero != 0) {
            Nat256.sub(iArr2, iArr2, create);
        } else {
            Nat256.sub(iArr2, iArr, create);
        }
        return new SecP256K1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement sqrt() {
        int[] iArr = this.x;
        if (!Nat256.isZero(iArr) && !Nat256.isOne(iArr)) {
            int[] create = Nat256.create();
            SecP256K1Field.square(iArr, create);
            SecP256K1Field.multiply(create, iArr, create);
            int[] create2 = Nat256.create();
            SecP256K1Field.square(create, create2);
            SecP256K1Field.multiply(create2, iArr, create2);
            int[] create3 = Nat256.create();
            SecP256K1Field.squareN(3, create2, create3);
            SecP256K1Field.multiply(create3, create2, create3);
            SecP256K1Field.squareN(3, create3, create3);
            SecP256K1Field.multiply(create3, create2, create3);
            SecP256K1Field.squareN(2, create3, create3);
            SecP256K1Field.multiply(create3, create, create3);
            int[] create4 = Nat256.create();
            SecP256K1Field.squareN(11, create3, create4);
            SecP256K1Field.multiply(create4, create3, create4);
            SecP256K1Field.squareN(22, create4, create3);
            SecP256K1Field.multiply(create3, create4, create3);
            int[] create5 = Nat256.create();
            SecP256K1Field.squareN(44, create3, create5);
            SecP256K1Field.multiply(create5, create3, create5);
            int[] create6 = Nat256.create();
            SecP256K1Field.squareN(88, create5, create6);
            SecP256K1Field.multiply(create6, create5, create6);
            SecP256K1Field.squareN(44, create6, create5);
            SecP256K1Field.multiply(create5, create3, create5);
            SecP256K1Field.squareN(3, create5, create3);
            SecP256K1Field.multiply(create3, create2, create3);
            SecP256K1Field.squareN(23, create3, create3);
            SecP256K1Field.multiply(create3, create4, create3);
            SecP256K1Field.squareN(6, create3, create3);
            SecP256K1Field.multiply(create3, create, create3);
            SecP256K1Field.squareN(2, create3, create3);
            SecP256K1Field.square(create3, create);
            if (Nat256.eq(iArr, create)) {
                return new SecP256K1FieldElement(create3);
            }
            return null;
        }
        return this;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement square() {
        int[] create = Nat256.create();
        SecP256K1Field.square(this.x, create);
        return new SecP256K1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final ECFieldElement subtract(ECFieldElement eCFieldElement) {
        int[] create = Nat256.create();
        SecP256K1Field.subtract(this.x, ((SecP256K1FieldElement) eCFieldElement).x, create);
        return new SecP256K1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final boolean testBitZero() {
        if (Nat256.getBit(this.x, 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECFieldElement
    public final BigInteger toBigInteger() {
        return Nat256.toBigInteger(this.x);
    }

    public SecP256K1FieldElement(int[] iArr) {
        this.x = iArr;
    }
}
