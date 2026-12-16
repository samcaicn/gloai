package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECFieldElement;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat192;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class SecP192K1Point extends ECPoint.AbstractFp {
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f5, code lost:
    
        if (com.android.org.bouncycastle.math.raw.Nat.gte(12, r10, com.android.org.bouncycastle.math.ec.custom.sec.SecP192K1Field.PExt) != false) goto L39;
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.custom.sec.SecP192K1Point.add(com.android.org.bouncycastle.math.ec.ECPoint):com.android.org.bouncycastle.math.ec.ECPoint");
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
        SecP192K1FieldElement secP192K1FieldElement = (SecP192K1FieldElement) this.y;
        if (Nat192.isZero(secP192K1FieldElement.x)) {
            return curve.getInfinity();
        }
        SecP192K1FieldElement secP192K1FieldElement2 = (SecP192K1FieldElement) this.x;
        SecP192K1FieldElement secP192K1FieldElement3 = (SecP192K1FieldElement) this.zs[0];
        int[] iArr = new int[6];
        int[] iArr2 = secP192K1FieldElement.x;
        SecP192K1Field.square(iArr2, iArr);
        int[] iArr3 = new int[6];
        SecP192K1Field.square(iArr, iArr3);
        int[] iArr4 = new int[6];
        SecP192K1Field.square(secP192K1FieldElement2.x, iArr4);
        SecP192K1Field.reduce32(Nat192.addBothTo(iArr4, iArr4, iArr4), iArr4);
        SecP192K1Field.multiply(iArr, secP192K1FieldElement2.x, iArr);
        SecP192K1Field.reduce32(Nat.shiftUpBits(6, iArr, 2, 0), iArr);
        int[] iArr5 = new int[6];
        SecP192K1Field.reduce32(Nat.shiftUpBits(6, iArr3, 3, 0, iArr5), iArr5);
        SecP192K1FieldElement secP192K1FieldElement4 = new SecP192K1FieldElement(iArr3);
        SecP192K1Field.square(iArr4, iArr3);
        SecP192K1Field.subtract(iArr3, iArr, iArr3);
        SecP192K1Field.subtract(iArr3, iArr, iArr3);
        SecP192K1FieldElement secP192K1FieldElement5 = new SecP192K1FieldElement(iArr);
        SecP192K1Field.subtract(iArr, iArr3, iArr);
        SecP192K1Field.multiply(iArr, iArr4, iArr);
        SecP192K1Field.subtract(iArr, iArr5, iArr);
        SecP192K1FieldElement secP192K1FieldElement6 = new SecP192K1FieldElement(iArr4);
        if (Nat.shiftUpBit(6, iArr2, 0, iArr4) != 0 || (iArr4[5] == -1 && Nat192.gte(iArr4, SecP192K1Field.P))) {
            Nat.add33To(6, 4553, iArr4);
        }
        if (!Nat192.isOne(secP192K1FieldElement3.x)) {
            SecP192K1Field.multiply(iArr4, secP192K1FieldElement3.x, iArr4);
        }
        return new ECPoint(curve, secP192K1FieldElement4, secP192K1FieldElement5, new ECFieldElement[]{secP192K1FieldElement6});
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
