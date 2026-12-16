package com.android.org.bouncycastle.math.ec;

import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class AbstractECMultiplier implements ECMultiplier {
    @Override // com.android.org.bouncycastle.math.ec.ECMultiplier
    public ECPoint multiply(ECPoint eCPoint, BigInteger bigInteger) {
        int signum = bigInteger.signum();
        if (signum != 0 && !eCPoint.isInfinity()) {
            ECPoint multiplyPositive = multiplyPositive(eCPoint, bigInteger.abs());
            if (signum <= 0) {
                multiplyPositive = multiplyPositive.negate();
            }
            ECAlgorithms.implCheckResult(multiplyPositive);
            return multiplyPositive;
        }
        return eCPoint.getCurve().getInfinity();
    }

    public abstract ECPoint multiplyPositive(ECPoint eCPoint, BigInteger bigInteger);
}
