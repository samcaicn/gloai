package java.security.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface DSAPrivateKey extends DSAKey, PrivateKey {

    @Deprecated
    public static final long serialVersionUID = 7776497482533790279L;

    BigInteger getX();
}
