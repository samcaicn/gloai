package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat224;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP224R1Point extends ECPoint.AbstractFp {
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f5, code lost:
    
        if (com.android.org.bouncycastle.math.raw.Nat.gte(14, r10, com.android.org.bouncycastle.math.ec.custom.sec.SecP224R1Field.PExt) != false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0116  */
    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.org.bouncycastle.math.ec.ECPoint add(com.android.org.bouncycastle.math.ec.ECPoint r17) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.custom.sec.SecP224R1Point.add(com.android.org.bouncycastle.math.ec.ECPoint):com.android.org.bouncycastle.math.ec.ECPoint");
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint detach() {
        return new ECPoint(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint negate() {
        if (isInfinity()) {
            return this;
        }
        return new ECPoint(this.curve, this.x, this.y.negate(), this.zs);
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint threeTimes() {
        if (!isInfinity() && !this.y.isZero()) {
            return twice().add(this);
        }
        return this;
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint twice() {
        int[] iArr;
        if (isInfinity()) {
            return this;
        }
        ECCurve curve = getCurve();
        SecP224R1FieldElement secP224R1FieldElement = (SecP224R1FieldElement) this.y;
        if (Nat224.isZero(secP224R1FieldElement.x)) {
            return curve.getInfinity();
        }
        SecP224R1FieldElement secP224R1FieldElement2 = (SecP224R1FieldElement) this.x;
        SecP224R1FieldElement secP224R1FieldElement3 = (SecP224R1FieldElement) this.zs[0];
        int[] iArr2 = new int[7];
        int[] iArr3 = new int[7];
        int[] iArr4 = new int[7];
        int[] iArr5 = secP224R1FieldElement.x;
        SecP224R1Field.square(iArr5, iArr4);
        int[] iArr6 = new int[7];
        SecP224R1Field.square(iArr4, iArr6);
        boolean isOne = Nat224.isOne(secP224R1FieldElement3.x);
        int[] iArr7 = secP224R1FieldElement3.x;
        if (!isOne) {
            SecP224R1Field.square(iArr7, iArr3);
            iArr = iArr3;
        } else {
            iArr = iArr7;
        }
        SecP224R1Field.subtract(secP224R1FieldElement2.x, iArr, iArr2);
        int[] iArr8 = secP224R1FieldElement2.x;
        SecP224R1Field.add(iArr8, iArr, iArr3);
        SecP224R1Field.multiply(iArr3, iArr2, iArr3);
        SecP224R1Field.reduce32(Nat224.addBothTo(iArr3, iArr3, iArr3), iArr3);
        SecP224R1Field.multiply(iArr4, iArr8, iArr4);
        SecP224R1Field.reduce32(Nat.shiftUpBits(7, iArr4, 2, 0), iArr4);
        SecP224R1Field.reduce32(Nat.shiftUpBits(7, iArr6, 3, 0, iArr2), iArr2);
        SecP224R1FieldElement secP224R1FieldElement4 = new SecP224R1FieldElement(iArr6);
        SecP224R1Field.square(iArr3, iArr6);
        SecP224R1Field.subtract(iArr6, iArr4, iArr6);
        SecP224R1Field.subtract(iArr6, iArr4, iArr6);
        SecP224R1FieldElement secP224R1FieldElement5 = new SecP224R1FieldElement(iArr4);
        SecP224R1Field.subtract(iArr4, iArr6, iArr4);
        SecP224R1Field.multiply(iArr4, iArr3, iArr4);
        SecP224R1Field.subtract(iArr4, iArr2, iArr4);
        SecP224R1FieldElement secP224R1FieldElement6 = new SecP224R1FieldElement(iArr3);
        SecP224R1Field.twice(iArr5, iArr3);
        if (!isOne) {
            SecP224R1Field.multiply(iArr3, iArr7, iArr3);
        }
        return new ECPoint(curve, secP224R1FieldElement4, secP224R1FieldElement5, new ECFieldElement[]{secP224R1FieldElement6});
    }

    @Override // com.android.org.bouncycastle.math.ec.ECPoint
    public final ECPoint twicePlus(ECPoint eCPoint) {
        if (this == eCPoint) {
            return threeTimes();
        }
        if (isInfinity()) {
            return eCPoint;
        }
        if (eCPoint.isInfinity()) {
            return twice();
        }
        if (this.y.isZero()) {
            return eCPoint;
        }
        return twice().add(eCPoint);
    }
}
