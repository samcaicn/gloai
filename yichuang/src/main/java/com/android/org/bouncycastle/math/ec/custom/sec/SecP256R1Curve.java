package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.AbstractECLookupTable;
import com.android.org.bouncycastle.math.ec.ECConstants;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECLookupTable;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat256;
import com.android.org.bouncycastle.util.Pack;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;
import java.security.SecureRandom;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP256R1Curve extends ECCurve.AbstractFp {
    public final SecP256R1Point infinity;
    public static final BigInteger q = SecP256R1FieldElement.Q;
    public static final ECFieldElement[] SECP256R1_AFFINE_ZS = {new SecP256R1FieldElement(ECConstants.ONE)};

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.org.bouncycastle.math.ec.ECPoint, com.android.org.bouncycastle.math.ec.custom.sec.SecP256R1Point] */
    public SecP256R1Curve() {
        super(q);
        this.infinity = new ECPoint(this, null, null);
        this.a = new SecP256R1FieldElement(new BigInteger(1, Hex.decodeStrict("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFC")));
        this.b = new SecP256R1FieldElement(new BigInteger(1, Hex.decodeStrict("5AC635D8AA3A93E7B3EBBD55769886BC651D06B0CC53B0F63BCE3C3E27D2604B")));
        this.order = new BigInteger(1, Hex.decodeStrict("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC632551"));
        this.cofactor = BigInteger.valueOf(1L);
        this.coord = 2;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECCurve cloneCurve() {
        return new SecP256R1Curve();
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECLookupTable createCacheSafeLookupTable(ECPoint[] eCPointArr, int i, final int i2) {
        final int[] iArr = new int[i2 * 16];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            ECPoint eCPoint = eCPointArr[i + i4];
            Nat256.copy(((SecP256R1FieldElement) eCPoint.getRawXCoord()).x, 0, iArr, i3);
            Nat256.copy(((SecP256R1FieldElement) eCPoint.getRawYCoord()).x, 0, iArr, i3 + 8);
            i3 += 16;
        }
        return new AbstractECLookupTable() { // from class: com.android.org.bouncycastle.math.ec.custom.sec.SecP256R1Curve.1
            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final int getSize() {
                return i2;
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookup(int i5) {
                int[] create = Nat256.create();
                int[] create2 = Nat256.create();
                int i6 = 0;
                for (int i7 = 0; i7 < i2; i7++) {
                    int i8 = ((i7 ^ i5) - 1) >> 31;
                    for (int i9 = 0; i9 < 8; i9++) {
                        int i10 = create[i9];
                        int[] iArr2 = iArr;
                        create[i9] = i10 ^ (iArr2[i6 + i9] & i8);
                        create2[i9] = create2[i9] ^ (iArr2[(i6 + 8) + i9] & i8);
                    }
                    i6 += 16;
                }
                SecP256R1FieldElement secP256R1FieldElement = new SecP256R1FieldElement(create);
                SecP256R1FieldElement secP256R1FieldElement2 = new SecP256R1FieldElement(create2);
                ECFieldElement[] eCFieldElementArr = SecP256R1Curve.SECP256R1_AFFINE_ZS;
                SecP256R1Curve secP256R1Curve = SecP256R1Curve.this;
                secP256R1Curve.getClass();
                return new ECPoint(secP256R1Curve, secP256R1FieldElement, secP256R1FieldElement2, eCFieldElementArr);
            }

            @Override // com.android.org.bouncycastle.math.ec.ECLookupTable
            public final ECPoint lookupVar(int i5) {
                int[] create = Nat256.create();
                int[] create2 = Nat256.create();
                int i6 = i5 * 16;
                for (int i7 = 0; i7 < 8; i7++) {
                    int[] iArr2 = iArr;
                    create[i7] = iArr2[i6 + i7];
                    create2[i7] = iArr2[8 + i6 + i7];
                }
                SecP256R1FieldElement secP256R1FieldElement = new SecP256R1FieldElement(create);
                SecP256R1FieldElement secP256R1FieldElement2 = new SecP256R1FieldElement(create2);
                ECFieldElement[] eCFieldElementArr = SecP256R1Curve.SECP256R1_AFFINE_ZS;
                SecP256R1Curve secP256R1Curve = SecP256R1Curve.this;
                secP256R1Curve.getClass();
                return new ECPoint(secP256R1Curve, secP256R1FieldElement, secP256R1FieldElement2, eCFieldElementArr);
            }
        };
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return new ECPoint(this, eCFieldElement, eCFieldElement2);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecP256R1FieldElement(bigInteger);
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
        int[] create = Nat256.create();
        byte[] bArr = new byte[32];
        do {
            secureRandom.nextBytes(bArr);
            Pack.littleEndianToInt(bArr, create, 8);
        } while (Nat.lessThan(8, create, SecP256R1Field.P) == 0);
        return new SecP256R1FieldElement(create);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECCurve.AbstractFp, com.android.org.bouncycastle.math.ec.ECCurve
    public final ECFieldElement randomFieldElementMult(SecureRandom secureRandom) {
        int[] create = Nat256.create();
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                Pack.littleEndianToInt(bArr, create, 8);
            } while (Nat.lessThan(8, create, SecP256R1Field.P) == 0);
        } while (SecP256R1Field.isZero(create) != 0);
        return new SecP256R1FieldElement(create);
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
