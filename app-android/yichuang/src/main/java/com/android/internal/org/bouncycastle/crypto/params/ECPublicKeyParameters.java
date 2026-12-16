package com.android.internal.org.bouncycastle.crypto.params;

import com.android.internal.org.bouncycastle.math.ec.ECPoint;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ECPublicKeyParameters extends ECKeyParameters {
    private final ECPoint q;

    public ECPublicKeyParameters(ECPoint q, ECDomainParameters parameters) {
        super(false, parameters);
        this.q = parameters.validatePublicPoint(q);
    }

    public ECPoint getQ() {
        return this.q;
    }
}
