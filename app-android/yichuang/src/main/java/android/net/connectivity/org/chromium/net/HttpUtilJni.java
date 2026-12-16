package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.chromium.net.HttpUtil;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class HttpUtilJni implements HttpUtil.Natives {
    public static final JniStaticTestMocker<HttpUtil.Natives> TEST_HOOKS = new JniStaticTestMocker<HttpUtil.Natives>() { // from class: android.net.connectivity.org.chromium.net.HttpUtilJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(HttpUtil.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            HttpUtilJni.testInstance = instance;
        }
    };
    private static HttpUtil.Natives testInstance;

    HttpUtilJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.HttpUtil.Natives
    public boolean isAllowedHeader(String headerName, String headerValue) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_HttpUtil_isAllowedHeader(headerName, headerValue);
    }

    public static HttpUtil.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of HttpUtil.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new HttpUtilJni();
    }
}
