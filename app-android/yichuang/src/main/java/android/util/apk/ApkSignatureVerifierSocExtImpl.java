package android.util.apk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ApkSignatureVerifierSocExtImpl implements IApkSignatureVerifierSocExt {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    private static class LazyHolder {
        private static final ApkSignatureVerifierSocExtImpl INSTANCE = new ApkSignatureVerifierSocExtImpl();

        private LazyHolder() {
        }
    }

    private ApkSignatureVerifierSocExtImpl() {
    }

    public static ApkSignatureVerifierSocExtImpl getInstance(Object obj) {
        return LazyHolder.INSTANCE;
    }

    @Override // android.util.apk.IApkSignatureVerifierSocExt
    public void hintPackageInstallBoost(boolean verifyFull) {
    }

    @Override // android.util.apk.IApkSignatureVerifierSocExt
    public void releasePackageInstallBoost() {
    }
}
