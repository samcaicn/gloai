package javax.crypto;

import java.security.Permission;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class CryptoPermission extends Permission {
    static final String ALG_NAME_WILDCARD = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CryptoPermission(String alg) {
        super(String.EMPTY);
    }

    CryptoPermission(String alg, int maxKeySize) {
        super(String.EMPTY);
    }

    CryptoPermission(String alg, int maxKeySize, AlgorithmParameterSpec algParamSpec) {
        super(String.EMPTY);
    }

    CryptoPermission(String alg, String exemptionMechanism) {
        super(String.EMPTY);
    }

    CryptoPermission(String alg, int maxKeySize, String exemptionMechanism) {
        super(String.EMPTY);
    }

    CryptoPermission(String alg, int maxKeySize, AlgorithmParameterSpec algParamSpec, String exemptionMechanism) {
        super(String.EMPTY);
    }

    @Override // java.security.Permission
    public boolean implies(Permission p) {
        return true;
    }

    @Override // java.security.Permission
    public String getActions() {
        return null;
    }

    final String getAlgorithm() {
        return null;
    }

    final String getExemptionMechanism() {
        return null;
    }

    final int getMaxKeySize() {
        return Integer.MAX_VALUE;
    }

    final boolean getCheckParam() {
        return false;
    }

    final AlgorithmParameterSpec getAlgorithmParameterSpec() {
        return null;
    }
}
