package java.security.interfaces;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface RSAKey {
    BigInteger getModulus();

    default AlgorithmParameterSpec getParams() {
        return null;
    }
}
