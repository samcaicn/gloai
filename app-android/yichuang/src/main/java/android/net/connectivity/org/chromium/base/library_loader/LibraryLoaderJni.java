package android.net.connectivity.org.chromium.base.library_loader;

import android.net.connectivity.org.chromium.base.library_loader.LibraryLoader;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class LibraryLoaderJni implements LibraryLoader.Natives {
    public static final JniStaticTestMocker<LibraryLoader.Natives> TEST_HOOKS = new JniStaticTestMocker<LibraryLoader.Natives>() { // from class: android.net.connectivity.org.chromium.base.library_loader.LibraryLoaderJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(LibraryLoader.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            LibraryLoaderJni.testInstance = instance;
        }
    };
    private static LibraryLoader.Natives testInstance;

    LibraryLoaderJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.library_loader.LibraryLoader.Natives
    public boolean libraryLoaded(int processType) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_library_1loader_LibraryLoader_libraryLoaded(processType);
    }

    public static LibraryLoader.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of LibraryLoader.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new LibraryLoaderJni();
    }
}
