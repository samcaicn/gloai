package com.android.org.bouncycastle.math.ec;

import com.android.org.bouncycastle.math.ec.WNafUtil;
import com.android.org.bouncycastle.math.ec.endo.EndoPreCompInfo;
import com.android.org.bouncycastle.math.ec.endo.EndoUtil;
import com.android.org.bouncycastle.math.ec.endo.GLVTypeBEndomorphism;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class GLVMultiplier extends AbstractECMultiplier {
    public final ECCurve curve;
    public final GLVTypeBEndomorphism glvEndomorphism;

    public GLVMultiplier(ECCurve eCCurve, GLVTypeBEndomorphism gLVTypeBEndomorphism) {
        if (eCCurve != null && eCCurve.getOrder() != null) {
            this.curve = eCCurve;
            this.glvEndomorphism = gLVTypeBEndomorphism;
            return;
        }
        throw new IllegalArgumentException("Need curve with known group order");
    }

    @Override // com.android.org.bouncycastle.math.ec.AbstractECMultiplier
    public final ECPoint multiplyPositive(ECPoint eCPoint, BigInteger bigInteger) {
        boolean z;
        ECPoint[] eCPointArr;
        ECPoint[] eCPointArr2;
        ECPoint[] eCPointArr3;
        ECPoint[] eCPointArr4;
        if (this.curve.equals(eCPoint.getCurve())) {
            BigInteger mod = bigInteger.mod(eCPoint.getCurve().getOrder());
            GLVTypeBEndomorphism gLVTypeBEndomorphism = this.glvEndomorphism;
            BigInteger[] decomposeScalar = gLVTypeBEndomorphism.decomposeScalar(mod);
            boolean z2 = false;
            BigInteger bigInteger2 = decomposeScalar[0];
            BigInteger bigInteger3 = decomposeScalar[1];
            if (bigInteger2.signum() < 0) {
                z = true;
            } else {
                z = false;
            }
            if (bigInteger3.signum() < 0) {
                z2 = true;
            }
            BigInteger abs = bigInteger2.abs();
            BigInteger abs2 = bigInteger3.abs();
            WNafPreCompInfo precompute = WNafUtil.precompute(eCPoint, WNafUtil.getWindowSize(Math.max(abs.bitLength(), abs2.bitLength()), 8, WNafUtil.DEFAULT_WINDOW_SIZE_CUTOFFS));
            ECPoint eCPoint2 = ((EndoPreCompInfo) eCPoint.getCurve().precompute(eCPoint, "bc_endo", new EndoUtil.AnonymousClass1(gLVTypeBEndomorphism, eCPoint))).mappedPoint;
            WNafPreCompInfo wNafPreCompInfo = (WNafPreCompInfo) eCPoint2.getCurve().precompute(eCPoint2, "bc_wnaf", new WNafUtil.AnonymousClass3(precompute, gLVTypeBEndomorphism.pointMap));
            int min = Math.min(8, precompute.width);
            int min2 = Math.min(8, wNafPreCompInfo.width);
            if (z) {
                eCPointArr = precompute.preCompNeg;
            } else {
                eCPointArr = precompute.preComp;
            }
            ECPoint[] eCPointArr5 = eCPointArr;
            if (z2) {
                eCPointArr2 = wNafPreCompInfo.preCompNeg;
            } else {
                eCPointArr2 = wNafPreCompInfo.preComp;
            }
            ECPoint[] eCPointArr6 = eCPointArr2;
            if (z) {
                eCPointArr3 = precompute.preComp;
            } else {
                eCPointArr3 = precompute.preCompNeg;
            }
            ECPoint[] eCPointArr7 = eCPointArr3;
            if (z2) {
                eCPointArr4 = wNafPreCompInfo.preComp;
            } else {
                eCPointArr4 = wNafPreCompInfo.preCompNeg;
            }
            return ECAlgorithms.implShamirsTrickWNaf(eCPointArr5, eCPointArr7, WNafUtil.generateWindowNaf(min, abs), eCPointArr6, eCPointArr4, WNafUtil.generateWindowNaf(min2, abs2));
        }
        throw new IllegalStateException();
    }
}
