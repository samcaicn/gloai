package com.android.org.bouncycastle.jce.spec;

import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.ECPoint;
import java.security.spec.AlgorithmParameterSpec;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class ECParameterSpec implements AlgorithmParameterSpec {
    public final ECPoint G;
    public final ECCurve curve;

    public ECParameterSpec(ECCurve eCCurve, ECPoint eCPoint) {
        this.curve = eCCurve;
        this.G = eCPoint.normalize();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ECParameterSpec)) {
            return false;
        }
        ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
        if (!this.curve.equals(eCParameterSpec.curve) || !this.G.equals(eCParameterSpec.G)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.G.hashCode() ^ this.curve.hashCode();
    }
}
