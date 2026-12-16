package android.app;

import android.content.integrity.InstallerAllowedByManifestFormula;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IActivityThreadWrapper {
    default void scheduleTrimMemory(int level) {
    }

    default void setInstrumentation(Instrumentation instrumentation) {
    }

    default String getProcessNameSafely() {
        return InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
    }
}
