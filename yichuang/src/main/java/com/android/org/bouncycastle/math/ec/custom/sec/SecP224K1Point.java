package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat224;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP224K1Point extends ECPoint.AbstractFp {
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f5, code lost:
    
        if (com.android.org.bouncycastle.math.raw.Nat.gte(14, r10, com.android.org.bouncycastle.math.ec.custom.sec.SecP224K1Field.PExt) != false) goto L39;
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.custom.sec.SecP224K1Point.add(com.android.org.bouncycastle.math.ec.ECPoint):com.android.org.bouncycastle.math.ec.ECPoint");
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
        if (isInfinity()) {
            return this;
        }
        ECCurve curve = getCurve();
        SecP224K1FieldElement secP224K1FieldElement = (SecP224K1FieldElement) this.y;
        if (Nat224.isZero(secP224K1FieldElement.x)) {
            return curve.getInfinity();
        }
        SecP224K1FieldElement secP224K1FieldElement2 = (SecP224K1FieldElement) this.x;
        SecP224K1FieldElement secP224K1FieldElement3 = (SecP224K1FieldElement) this.zs[0];
        int[] iArr = new int[7];
        int[] iArr2 = secP224K1FieldElement.x;
        SecP224K1Field.square(iArr2, iArr);
        int[] iArr3 = new int[7];
        SecP224K1Field.square(iArr, iArr3);
        int[] iArr4 = new int[7];
        SecP224K1Field.square(secP224K1FieldElement2.x, iArr4);
        SecP224K1Field.reduce32(Nat224.addBothTo(iArr4, iArr4, iArr4), iArr4);
        SecP224K1Field.multiply(iArr, secP224K1FieldElement2.x, iArr);
        SecP224K1Field.reduce32(Nat.shiftUpBits(7, iArr, 2, 0), iArr);
        int[] iArr5 = new int[7];
        SecP224K1Field.reduce32(Nat.shiftUpBits(7, iArr3, 3, 0, iArr5), iArr5);
        SecP224K1FieldElement secP224K1FieldElement4 = new SecP224K1FieldElement(iArr3);
        SecP224K1Field.square(iArr4, iArr3);
        SecP224K1Field.subtract(iArr3, iArr, iArr3);
        SecP224K1Field.subtract(iArr3, iArr, iArr3);
        SecP224K1FieldElement secP224K1FieldElement5 = new SecP224K1FieldElement(iArr);
        SecP224K1Field.subtract(iArr, iArr3, iArr);
        SecP224K1Field.multiply(iArr, iArr4, iArr);
        SecP224K1Field.subtract(iArr, iArr5, iArr);
        SecP224K1FieldElement secP224K1FieldElement6 = new SecP224K1FieldElement(iArr4);
        if (Nat.shiftUpBit(7, iArr2, 0, iArr4) != 0 || (iArr4[6] == -1 && Nat224.gte(iArr4, SecP224K1Field.P))) {
            Nat.add33To(7, 6803, iArr4);
        }
        if (!Nat224.isOne(secP224K1FieldElement3.x)) {
            SecP224K1Field.multiply(iArr4, secP224K1FieldElement3.x, iArr4);
        }
        return new ECPoint(curve, secP224K1FieldElement4, secP224K1FieldElement5, new ECFieldElement[]{secP224K1FieldElement6});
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
