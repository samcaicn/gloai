package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CronetUrlRequestContextJni implements CronetUrlRequestContext.Natives {
    public static final JniStaticTestMocker<CronetUrlRequestContext.Natives> TEST_HOOKS = new JniStaticTestMocker<CronetUrlRequestContext.Natives>() { // from class: android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContextJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(CronetUrlRequestContext.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CronetUrlRequestContextJni.testInstance = instance;
        }
    };
    private static CronetUrlRequestContext.Natives testInstance;

    CronetUrlRequestContextJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public void addPkp(long urlRequestContextConfig, String host, byte[][] hashes, boolean includeSubdomains, long expirationTime) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_addPkp(urlRequestContextConfig, host, hashes, includeSubdomains, expirationTime);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public void addQuicHint(long urlRequestContextConfig, String host, int port, int alternatePort) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_addQuicHint(urlRequestContextConfig, host, port, alternatePort);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public void configureNetworkQualityEstimatorForTesting(long nativePtr, CronetUrlRequestContext caller, boolean useLocalHostRequests, boolean useSmallerResponses, boolean disableOfflineCheck) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_configureNetworkQualityEstimatorForTesting(nativePtr, caller, useLocalHostRequests, useSmallerResponses, disableOfflineCheck);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public long createRequestContextAdapter(long urlRequestContextConfig) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_createRequestContextAdapter(urlRequestContextConfig);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public long createRequestContextConfig(byte[] serializedRequestContextConfigOptions) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_createRequestContextConfig(serializedRequestContextConfigOptions);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public void destroy(long nativePtr, CronetUrlRequestContext caller) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_destroy(nativePtr, caller);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public boolean getEnableTelemetry(long nativePtr, CronetUrlRequestContext caller) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_getEnableTelemetry(nativePtr, caller);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public byte[] getHistogramDeltas() {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_getHistogramDeltas();
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public void initRequestContextOnInitThread(long nativePtr, CronetUrlRequestContext caller) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_initRequestContextOnInitThread(nativePtr, caller);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public void provideRTTObservations(long nativePtr, CronetUrlRequestContext caller, boolean should) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_provideRTTObservations(nativePtr, caller, should);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public void provideThroughputObservations(long nativePtr, CronetUrlRequestContext caller, boolean should) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_provideThroughputObservations(nativePtr, caller, should);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public void startNetLogToDisk(long nativePtr, CronetUrlRequestContext caller, String dirPath, boolean logAll, int maxSize) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_startNetLogToDisk(nativePtr, caller, dirPath, logAll, maxSize);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public boolean startNetLogToFile(long nativePtr, CronetUrlRequestContext caller, String fileName, boolean logAll) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_startNetLogToFile(nativePtr, caller, fileName, logAll);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUrlRequestContext.Natives
    public void stopNetLog(long nativePtr, CronetUrlRequestContext caller) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUrlRequestContext_stopNetLog(nativePtr, caller);
    }

    public static CronetUrlRequestContext.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CronetUrlRequestContext.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new CronetUrlRequestContextJni();
    }
}
