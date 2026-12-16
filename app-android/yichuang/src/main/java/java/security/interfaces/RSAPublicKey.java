package java.security.interfaces;

import java.math.BigInteger;
import java.security.PublicKey;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface RSAPublicKey extends PublicKey, RSAKey {

    @Deprecated
    public static final long serialVersionUID = -8727434096241101194L;

    BigInteger getPublicExponent();
}
