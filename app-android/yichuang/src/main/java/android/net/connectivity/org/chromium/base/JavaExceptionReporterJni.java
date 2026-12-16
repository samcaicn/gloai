package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.JavaExceptionReporter;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class JavaExceptionReporterJni implements JavaExceptionReporter.Natives {
    public static final JniStaticTestMocker<JavaExceptionReporter.Natives> TEST_HOOKS = new JniStaticTestMocker<JavaExceptionReporter.Natives>() { // from class: android.net.connectivity.org.chromium.base.JavaExceptionReporterJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(JavaExceptionReporter.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            JavaExceptionReporterJni.testInstance = instance;
        }
    };
    private static JavaExceptionReporter.Natives testInstance;

    JavaExceptionReporterJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.JavaExceptionReporter.Natives
    public void reportJavaException(boolean crashAfterReport, Throwable e) {
        GEN_JNI.android_net_connectivity_org_chromium_base_JavaExceptionReporter_reportJavaException(crashAfterReport, e);
    }

    @Override // android.net.connectivity.org.chromium.base.JavaExceptionReporter.Natives
    public void reportJavaStackTrace(String stackTrace) {
        GEN_JNI.android_net_connectivity_org_chromium_base_JavaExceptionReporter_reportJavaStackTrace(stackTrace);
    }

    public static JavaExceptionReporter.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of JavaExceptionReporter.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new JavaExceptionReporterJni();
    }
}
