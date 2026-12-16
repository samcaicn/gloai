package com.android.internal.org.bouncycastle.jce.interfaces;

import com.android.internal.org.bouncycastle.math.ec.ECPoint;
import java.security.PublicKey;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface ECPublicKey extends ECKey, PublicKey {
    ECPoint getQ();
}
