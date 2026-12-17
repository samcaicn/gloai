package com.android.org.bouncycastle.math.ec.endo;

import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class GLVTypeBParameters {
    public final BigInteger beta;
    public final ScalarSplitParameters splitParams;

    public GLVTypeBParameters(BigInteger bigInteger, ScalarSplitParameters scalarSplitParameters) {
        this.beta = bigInteger;
        this.splitParams = scalarSplitParameters;
    }
}
