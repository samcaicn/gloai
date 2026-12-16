package com.android.org.bouncycastle.math.ec.endo;

import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ScaleXPointMap;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class GLVTypeBEndomorphism implements ECEndomorphism {
    public final GLVTypeBParameters parameters;
    public final ScaleXPointMap pointMap;

    public GLVTypeBEndomorphism(ECCurve.AbstractFp abstractFp, GLVTypeBParameters gLVTypeBParameters) {
        this.parameters = gLVTypeBParameters;
        this.pointMap = new ScaleXPointMap(abstractFp.fromBigInteger(gLVTypeBParameters.beta));
    }

    public final BigInteger[] decomposeScalar(BigInteger bigInteger) {
        ScalarSplitParameters scalarSplitParameters = this.parameters.splitParams;
        int i = scalarSplitParameters.bits;
        BigInteger calculateB = EndoUtil.calculateB(i, bigInteger, scalarSplitParameters.g1);
        BigInteger calculateB2 = EndoUtil.calculateB(i, bigInteger, scalarSplitParameters.g2);
        return new BigInteger[]{bigInteger.subtract(calculateB.multiply(scalarSplitParameters.v1A).add(calculateB2.multiply(scalarSplitParameters.v2A))), calculateB.multiply(scalarSplitParameters.v1B).add(calculateB2.multiply(scalarSplitParameters.v2B)).negate()};
    }
}
