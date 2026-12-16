package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.BaseFeatureMap;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class BaseFeatureMapJni implements BaseFeatureMap.Natives {
    public static final JniStaticTestMocker<BaseFeatureMap.Natives> TEST_HOOKS = new JniStaticTestMocker<BaseFeatureMap.Natives>() { // from class: android.net.connectivity.org.chromium.base.BaseFeatureMapJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(BaseFeatureMap.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            BaseFeatureMapJni.testInstance = instance;
        }
    };
    private static BaseFeatureMap.Natives testInstance;

    @Override // android.net.connectivity.org.chromium.base.BaseFeatureMap.Natives
    public long getNativeMap() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_BaseFeatureMap_getNativeMap();
    }

    public static BaseFeatureMap.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of BaseFeatureMap.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new BaseFeatureMapJni();
    }
}
