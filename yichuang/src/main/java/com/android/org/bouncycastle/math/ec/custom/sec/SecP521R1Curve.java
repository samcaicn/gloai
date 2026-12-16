package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.AbstractECLookupTable;
import com.android.org.bouncycastle.math.ec.ECConstants;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECLookupTable;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;
import java.security.SecureRandom;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP521R1Curve extends ECCurve.AbstractFp {
    public final SecP521R1Point infinity;
    public static final BigInteger q = SecP521R1FieldElement.Q;
    public static final ECFieldElement[] SECP521R1_AFFINE_ZS = {new SecP521R1FieldElement(ECConstants.ONE)};

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.custom.sec.SecP521R1Point] */
    public SecP521R1Curve() {
        super(q);
        this.infinity = new ECPoint(this, null, null);
        this.a = new SecP521R1FieldElement(new BigInteger(1, Hex.decodeStrict("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC")));
        this.b = new SecP521R1FieldElement(new BigInteger(1, Hex.decodeStrict("0051953EB9618E1C9A1F929A21A0B68540EEA2DA725B99B315F3B8B489918EF109E156193951EC7E937B1652C0BD3BB1BF073573DF883D2C34F1EF451FD46B503F00")));
        this.order = new BigInteger(1, Hex.decodeStrict("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFA51868783BF2F966B7FCC0148F709A5D03BB5C9B8899C47AEBB6FB71E91386409"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECCurve cloneCurve() {
        return new SecP521R1Curve();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECLookupTable createCacheSafeLookupTable(ECPoint[] eCPointArr, int i, final int i2) {
        final int[] iArr = new int[i2 * 34];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            ECPoint eCPoint = eCPointArr[i + i4];
            Nat.copy(17, ((SecP521R1FieldElement) eCPoint.getRawXCoord()).x, 0, iArr, i3);
            Nat.copy(17, ((SecP521R1FieldElement) eCPoint.getRawYCoord()).x, 0, iArr, i3 + 17);
            i3 += 34;
        }
        return new AbstractECLookupTable() { // from class: com.android.org.bouncycastle.math.ec.custom.sec.SecP521R1Curve.1
            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final int getSize() {
                return i2;
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookup(int i5) {
                int[] create = Nat.create(17);
                int[] create2 = Nat.create(17);
                int i6 = 0;
                for (int i7 = 0; i7 < i2; i7++) {
                    int i8 = ((i7 ^ i5) - 1) >> 31;
                    for (int i9 = 0; i9 < 17; i9++) {
                        int i10 = create[i9];
                        int[] iArr2 = iArr;
                        create[i9] = i10 ^ (iArr2[i6 + i9] & i8);
                        create2[i9] = create2[i9] ^ (iArr2[(i6 + 17) + i9] & i8);
                    }
                    i6 += 34;
                }
                SecP521R1FieldElement secP521R1FieldElement = new SecP521R1FieldElement(create);
                SecP521R1FieldElement secP521R1FieldElement2 = new SecP521R1FieldElement(create2);
                ECFieldElement[] eCFieldElementArr = SecP521R1Curve.SECP521R1_AFFINE_ZS;
                SecP521R1Curve secP521R1Curve = SecP521R1Curve.this;
                secP521R1Curve.getClass();
                return new ECPoint(secP521R1Curve, secP521R1FieldElement, secP521R1FieldElement2, eCFieldElementArr);
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookupVar(int i5) {
                int[] create = Nat.create(17);
                int[] create2 = Nat.create(17);
                int i6 = i5 * 34;
                for (int i7 = 0; i7 < 17; i7++) {
                    int i8 = create[i7];
                    int[] iArr2 = iArr;
                    create[i7] = i8 ^ iArr2[i6 + i7];
                    create2[i7] = create2[i7] ^ iArr2[(i6 + 17) + i7];
                }
                SecP521R1FieldElement secP521R1FieldElement = new SecP521R1FieldElement(create);
                SecP521R1FieldElement secP521R1FieldElement2 = new SecP521R1FieldElement(create2);
                ECFieldElement[] eCFieldElementArr = SecP521R1Curve.SECP521R1_AFFINE_ZS;
                SecP521R1Curve secP521R1Curve = SecP521R1Curve.this;
                secP521R1Curve.getClass();
                return new ECPoint(secP521R1Curve, secP521R1FieldElement, secP521R1FieldElement2, eCFieldElementArr);
            }
        };
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return new ECPoint(this, eCFieldElement, eCFieldElement2);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecP521R1FieldElement(bigInteger);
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
        int[] create = Nat.create(17);
        SecP521R1Field.random(secureRandom, create);
        return new SecP521R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve.AbstractFp, com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement randomFieldElementMult(SecureRandom secureRandom) {
        int[] create = Nat.create(17);
        do {
            SecP521R1Field.random(secureRandom, create);
        } while (SecP521R1Field.isZero(create) != 0);
        return new SecP521R1FieldElement(create);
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
