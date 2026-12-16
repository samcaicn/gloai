package java.security.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface RSAPrivateKey extends PrivateKey, RSAKey {

    @Deprecated
    public static final long serialVersionUID = 5187144804936595022L;

    BigInteger getPrivateExponent();
}
