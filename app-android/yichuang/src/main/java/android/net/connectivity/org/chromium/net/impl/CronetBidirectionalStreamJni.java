package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream;
import android.net.connectivity.org.jni_zero.GEN_JNI;
import android.net.connectivity.org.jni_zero.JniStaticTestMocker;
import android.net.connectivity.org.jni_zero.NativeLibraryLoadedStatus;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class CronetBidirectionalStreamJni implements CronetBidirectionalStream.Natives {
    public static final JniStaticTestMocker<CronetBidirectionalStream.Natives> TEST_HOOKS = new JniStaticTestMocker<CronetBidirectionalStream.Natives>() { // from class: android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStreamJni.1
        @Override // android.net.connectivity.org.jni_zero.JniStaticTestMocker
        public void setInstanceForTesting(CronetBidirectionalStream.Natives instance) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CronetBidirectionalStreamJni.testInstance = instance;
        }
    };
    private static CronetBidirectionalStream.Natives testInstance;

    CronetBidirectionalStreamJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.Natives
    public long createBidirectionalStream(CronetBidirectionalStream caller, long urlRequestContextAdapter, boolean sendRequestHeadersAutomatically, boolean trafficStatsTagSet, int trafficStatsTag, boolean trafficStatsUidSet, int trafficStatsUid, long networkHandle) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_createBidirectionalStream(caller, urlRequestContextAdapter, sendRequestHeadersAutomatically, trafficStatsTagSet, trafficStatsTag, trafficStatsUidSet, trafficStatsUid, networkHandle);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.Natives
    public void destroy(long nativePtr, CronetBidirectionalStream caller, boolean sendOnCanceled) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_destroy(nativePtr, caller, sendOnCanceled);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.Natives
    public boolean readData(long nativePtr, CronetBidirectionalStream caller, ByteBuffer byteBuffer, int position, int limit) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_readData(nativePtr, caller, byteBuffer, position, limit);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.Natives
    public void sendRequestHeaders(long nativePtr, CronetBidirectionalStream caller) {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_sendRequestHeaders(nativePtr, caller);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.Natives
    public int start(long nativePtr, CronetBidirectionalStream caller, String url, int priority, String method, String[] headers, boolean endOfStream) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_start(nativePtr, caller, url, priority, method, headers, endOfStream);
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetBidirectionalStream.Natives
    public boolean writevData(long nativePtr, CronetBidirectionalStream caller, ByteBuffer[] buffers, int[] positions, int[] limits, boolean endOfStream) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetBidirectionalStream_writevData(nativePtr, caller, buffers, positions, limits, endOfStream);
    }

    public static CronetBidirectionalStream.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            if (testInstance != null) {
                return testInstance;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CronetBidirectionalStream.Natives. The current configuration requires implementations be mocked.");
            }
        }
        NativeLibraryLoadedStatus.checkLoaded();
        return new CronetBidirectionalStreamJni();
    }
}
