package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.impl.CronetLibraryLoader;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CronetLibraryLoaderJni implements CronetLibraryLoader.Natives {
    public static final JniStaticTestMocker<CronetLibraryLoader.Natives> TEST_HOOKS = new JniStaticTestMocker<CronetLibraryLoader.Natives>() { // from class: android.net.connectivity.org.chromium.net.impl.CronetLibraryLoaderJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(CronetLibraryLoader.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CronetLibraryLoaderJni.testInstance = instance;
        }
    };
    private static CronetLibraryLoader.Natives testInstance;

    CronetLibraryLoaderJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetLibraryLoader.Natives
    public void cronetInitOnInitThread() {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetLibraryLoader_cronetInitOnInitThread();
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetLibraryLoader.Natives
    public String getCronetVersion() {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetLibraryLoader_getCronetVersion();
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetLibraryLoader.Natives
    public void setMinLogLevel(int loggingLevel) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetLibraryLoader_setMinLogLevel(loggingLevel);
    }

    public static CronetLibraryLoader.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CronetLibraryLoader.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new CronetLibraryLoaderJni();
    }
}
