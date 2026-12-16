package java.security.interfaces;

import java.security.InvalidParameterException;
import java.security.SecureRandom;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface DSAKeyPairGenerator {
    void initialize(int i, boolean z, SecureRandom secureRandom) throws InvalidParameterException;

    void initialize(DSAParams dSAParams, SecureRandom secureRandom) throws InvalidParameterException;
}
