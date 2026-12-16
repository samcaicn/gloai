package java.security.cert;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface CertPathChecker {
    void check(Certificate certificate) throws CertPathValidatorException;

    void init(boolean z) throws CertPathValidatorException;

    boolean isForwardCheckingSupported();
}
