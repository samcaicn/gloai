package android.hardware.fingerprint;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface IFingerprintManagerExt {
    default String getAcquiredString(int acquireInfo, int vendorCode) {
        return "";
    }

    default boolean isKeyguard(Context context, String clientPackage) {
        return false;
    }
}
