package android.hardware.fingerprint;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusFingerprintManagerEx {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class OpticalFingerprintListener {
        public void onOpticalFingerprintUpdate(int status) {
        }
    }

    default int regsiterOpticalFingerprintListener(OpticalFingerprintListener listener) {
        return -1;
    }

    default void showFingerprintIcon() {
    }

    default long getLockoutAttemptDeadline() {
        return -1L;
    }

    default void hideFingerprintIcon() {
    }

    default int getFailedAttempts() {
        return -1;
    }
}
