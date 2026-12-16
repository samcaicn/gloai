package java.security.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface ECPrivateKey extends PrivateKey, ECKey {

    @Deprecated
    public static final long serialVersionUID = -7896394956925609184L;

    BigInteger getS();
}
