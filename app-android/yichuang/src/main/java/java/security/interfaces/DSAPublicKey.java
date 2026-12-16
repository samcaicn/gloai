package java.security.interfaces;

import java.math.BigInteger;
import java.security.PublicKey;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface DSAPublicKey extends DSAKey, PublicKey {

    @Deprecated
    public static final long serialVersionUID = 1234526332779022332L;

    BigInteger getY();
}
