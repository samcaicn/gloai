package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.JavaHandlerThread;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class JavaHandlerThreadJni implements JavaHandlerThread.Natives {
    public static final JniStaticTestMocker<JavaHandlerThread.Natives> TEST_HOOKS = new JniStaticTestMocker<JavaHandlerThread.Natives>() { // from class: android.net.connectivity.org.chromium.base.JavaHandlerThreadJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(JavaHandlerThread.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            JavaHandlerThreadJni.testInstance = instance;
        }
    };
    private static JavaHandlerThread.Natives testInstance;

    JavaHandlerThreadJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.JavaHandlerThread.Natives
    public void initializeThread(long nativeJavaHandlerThread, long nativeEvent) {
        GEN_JNI.android_net_connectivity_org_chromium_base_JavaHandlerThread_initializeThread(nativeJavaHandlerThread, nativeEvent);
    }

    @Override // android.net.connectivity.org.chromium.base.JavaHandlerThread.Natives
    public void onLooperStopped(long nativeJavaHandlerThread) {
        GEN_JNI.android_net_connectivity_org_chromium_base_JavaHandlerThread_onLooperStopped(nativeJavaHandlerThread);
    }

    public static JavaHandlerThread.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of JavaHandlerThread.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new JavaHandlerThreadJni();
    }
}
