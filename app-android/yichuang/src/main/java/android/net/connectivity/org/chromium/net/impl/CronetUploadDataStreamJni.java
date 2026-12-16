package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CronetUploadDataStreamJni implements CronetUploadDataStream.Natives {
    public static final JniStaticTestMocker<CronetUploadDataStream.Natives> TEST_HOOKS = new JniStaticTestMocker<CronetUploadDataStream.Natives>() { // from class: android.net.connectivity.org.chromium.net.impl.CronetUploadDataStreamJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(CronetUploadDataStream.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CronetUploadDataStreamJni.testInstance = instance;
        }
    };
    private static CronetUploadDataStream.Natives testInstance;

    CronetUploadDataStreamJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public long attachUploadDataToRequest(CronetUploadDataStream caller, long urlRequestAdapter, long length) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_attachUploadDataToRequest(caller, urlRequestAdapter, length);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public long createAdapterForTesting(CronetUploadDataStream caller) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_createAdapterForTesting(caller);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public long createUploadDataStreamForTesting(CronetUploadDataStream caller, long length, long adapter) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_createUploadDataStreamForTesting(caller, length, adapter);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public void destroy(long nativePtr) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_destroy(nativePtr);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public void onReadSucceeded(long nativePtr, CronetUploadDataStream caller, int bytesRead, boolean finalChunk) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_onReadSucceeded(nativePtr, caller, bytesRead, finalChunk);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetUploadDataStream.Natives
    public void onRewindSucceeded(long nativePtr, CronetUploadDataStream caller) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetUploadDataStream_onRewindSucceeded(nativePtr, caller);
    }

    public static CronetUploadDataStream.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CronetUploadDataStream.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new CronetUploadDataStreamJni();
    }
}
