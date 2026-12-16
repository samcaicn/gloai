package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.FieldTrialList;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class FieldTrialListJni implements FieldTrialList.Natives {
    public static final JniStaticTestMocker<FieldTrialList.Natives> TEST_HOOKS = new JniStaticTestMocker<FieldTrialList.Natives>() { // from class: android.net.connectivity.org.chromium.base.FieldTrialListJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(FieldTrialList.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            FieldTrialListJni.testInstance = instance;
        }
    };
    private static FieldTrialList.Natives testInstance;

    FieldTrialListJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public boolean createFieldTrial(String trialName, String groupName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_createFieldTrial(trialName, groupName);
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public String findFullName(String trialName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_findFullName(trialName);
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public String getVariationParameter(String trialName, String parameterKey) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_getVariationParameter(trialName, parameterKey);
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public void logActiveTrials() {
        GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_logActiveTrials();
    }

    @Override // android.net.connectivity.org.chromium.base.FieldTrialList.Natives
    public boolean trialExists(String trialName) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_FieldTrialList_trialExists(trialName);
    }

    public static FieldTrialList.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of FieldTrialList.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new FieldTrialListJni();
    }
}
