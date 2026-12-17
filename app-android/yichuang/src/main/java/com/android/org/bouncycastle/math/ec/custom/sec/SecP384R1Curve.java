package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.AbstractECLookupTable;
import com.android.org.bouncycastle.math.ec.ECConstants;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECLookupTable;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.util.Pack;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;
import java.security.SecureRandom;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP384R1Curve extends ECCurve.AbstractFp {
    public final SecP384R1Point infinity;
    public static final BigInteger q = SecP384R1FieldElement.Q;
    public static final ECFieldElement[] SECP384R1_AFFINE_ZS = {new SecP384R1FieldElement(ECConstants.ONE)};

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.custom.sec.SecP384R1Point] */
    public SecP384R1Curve() {
        super(q);
        this.infinity = new ECPoint(this, null, null);
        this.a = new SecP384R1FieldElement(new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFC")));
        this.b = new SecP384R1FieldElement(new BigInteger(1, Hex.decodeStrict("B3312FA7E23EE7E4988E056BE3F82D19181D9C6EFE8141120314088F5013875AC656398D8A2ED19D2A85C8EDD3EC2AEF")));
        this.order = new BigInteger(1, Hex.decodeStrict("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC7634D81F4372DDF581A0DB248B0A77AECEC196ACCC52973"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECCurve cloneCurve() {
        return new SecP384R1Curve();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECLookupTable createCacheSafeLookupTable(ECPoint[] eCPointArr, int i, final int i2) {
        final int[] iArr = new int[i2 * 24];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            ECPoint eCPoint = eCPointArr[i + i4];
            Nat.copy(12, ((SecP384R1FieldElement) eCPoint.getRawXCoord()).x, 0, iArr, i3);
            Nat.copy(12, ((SecP384R1FieldElement) eCPoint.getRawYCoord()).x, 0, iArr, i3 + 12);
            i3 += 24;
        }
        return new AbstractECLookupTable() { // from class: com.android.org.bouncycastle.math.ec.custom.sec.SecP384R1Curve.1
            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final int getSize() {
                return i2;
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookup(int i5) {
                int[] create = Nat.create(12);
                int[] create2 = Nat.create(12);
                int i6 = 0;
                for (int i7 = 0; i7 < i2; i7++) {
                    int i8 = ((i7 ^ i5) - 1) >> 31;
                    for (int i9 = 0; i9 < 12; i9++) {
                        int i10 = create[i9];
                        int[] iArr2 = iArr;
                        create[i9] = i10 ^ (iArr2[i6 + i9] & i8);
                        create2[i9] = create2[i9] ^ (iArr2[(i6 + 12) + i9] & i8);
                    }
                    i6 += 24;
                }
                SecP384R1FieldElement secP384R1FieldElement = new SecP384R1FieldElement(create);
                SecP384R1FieldElement secP384R1FieldElement2 = new SecP384R1FieldElement(create2);
                ECFieldElement[] eCFieldElementArr = SecP384R1Curve.SECP384R1_AFFINE_ZS;
                SecP384R1Curve secP384R1Curve = SecP384R1Curve.this;
                secP384R1Curve.getClass();
                return new ECPoint(secP384R1Curve, secP384R1FieldElement, secP384R1FieldElement2, eCFieldElementArr);
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookupVar(int i5) {
                int[] create = Nat.create(12);
                int[] create2 = Nat.create(12);
                int i6 = i5 * 24;
                for (int i7 = 0; i7 < 12; i7++) {
                    int[] iArr2 = iArr;
                    create[i7] = iArr2[i6 + i7];
                    create2[i7] = iArr2[i6 + 12 + i7];
                }
                SecP384R1FieldElement secP384R1FieldElement = new SecP384R1FieldElement(create);
                SecP384R1FieldElement secP384R1FieldElement2 = new SecP384R1FieldElement(create2);
                ECFieldElement[] eCFieldElementArr = SecP384R1Curve.SECP384R1_AFFINE_ZS;
                SecP384R1Curve secP384R1Curve = SecP384R1Curve.this;
                secP384R1Curve.getClass();
                return new ECPoint(secP384R1Curve, secP384R1FieldElement, secP384R1FieldElement2, eCFieldElementArr);
            }
        };
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return new ECPoint(this, eCFieldElement, eCFieldElement2);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecP384R1FieldElement(bigInteger);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final int getFieldSize() {
        return q.bitLength();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECPoint getInfinity() {
        return this.infinity;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve.AbstractFp, com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement randomFieldElement(SecureRandom secureRandom) {
        int[] create = Nat.create(12);
        byte[] bArr = new byte[48];
        do {
            secureRandom.nextBytes(bArr);
            Pack.littleEndianToInt(bArr, create, 12);
        } while (Nat.lessThan(12, create, SecP384R1Field.P) == 0);
        return new SecP384R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve.AbstractFp, com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement randomFieldElementMult(SecureRandom secureRandom) {
        int[] create = Nat.create(12);
        do {
            byte[] bArr = new byte[48];
            do {
                secureRandom.nextBytes(bArr);
                Pack.littleEndianToInt(bArr, create, 12);
            } while (Nat.lessThan(12, create, SecP384R1Field.P) == 0);
        } while (SecP384R1Field.isZero(create) != 0);
        return new SecP384R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final boolean supportsCoordinateSystem(int i) {
        if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr) {
        return new ECPoint(this, eCFieldElement, eCFieldElement2, eCFieldElementArr);
    }
}
