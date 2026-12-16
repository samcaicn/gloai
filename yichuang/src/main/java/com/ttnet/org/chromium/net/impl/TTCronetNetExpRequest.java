package com.ttnet.org.chromium.net.impl;

import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.annotations.JNINamespace;
import com.ttnet.org.chromium.base.annotations.NativeClassQualifiedName;
import com.ttnet.org.chromium.net.TTNetDiagnosisRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

@JNINamespace("cronet")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class TTCronetNetExpRequest extends TTNetDiagnosisRequest {
    private static final String TAG = "TTCronetNetExpRequest";
    private final TTNetDiagnosisRequest.Callback mCallback;
    private Executor mExecutor;
    private int mNetDetectActions;
    private long mNetDiagnosisRequestAdapter;
    private final Object mNetDiagnosisRequestAdapterLock;
    private CronetUrlRequestContext mRequestContext;
    private int mRequestType;
    private boolean mStarted;
    private List<String> mTargets;
    private int mTimeoutMs;

    public TTCronetNetExpRequest(CronetUrlRequestContext cronetUrlRequestContext, TTNetDiagnosisRequest.Callback callback, Executor executor, int i, List<String> list, int i2, int i3) {
        TTNetDiagnosisRequest.Callback callback2 = (TTNetDiagnosisRequest.Callback) ZeusTransformUtils.wrapperContextForParams(callback, TTNetDiagnosisRequest.Callback.class, "com.byted.broadcast.lite");
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, "com.byted.broadcast.lite");
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.mNetDiagnosisRequestAdapterLock = new Object();
        this.mRequestContext = cronetUrlRequestContext;
        this.mCallback = callback2;
        this.mExecutor = executor2;
        this.mRequestType = i;
        this.mTargets = list2;
        this.mNetDetectActions = i2;
        this.mTimeoutMs = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroyRequestAdapterLocked() {
        long j = this.mNetDiagnosisRequestAdapter;
        if (j == 0) {
            return;
        }
        nativeDestroy(j);
        this.mNetDiagnosisRequestAdapter = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDoneLocked() {
        return this.mStarted && this.mNetDiagnosisRequestAdapter == 0;
    }

    private native long nativeCreateRequestAdapter(long j, int i, String[] strArr, int i2, int i3);

    @NativeClassQualifiedName("TTCronetNetExpRequestAdapter")
    private native void nativeDestroy(long j);

    @NativeClassQualifiedName("TTCronetNetExpRequestAdapter")
    private native void nativeDoExtraCommand(long j, String str, String str2);

    @NativeClassQualifiedName("TTCronetNetExpRequestAdapter")
    private native void nativeStart(long j);

    private void onNetExpRequestComplete(final String str, final boolean z) {
        postTaskToExecutor(new Runnable() { // from class: com.ttnet.org.chromium.net.impl.TTCronetNetExpRequest.1
            @Override // java.lang.Runnable
            public void run() {
                if (!z) {
                    synchronized (TTCronetNetExpRequest.this.mNetDiagnosisRequestAdapterLock) {
                        if (!TTCronetNetExpRequest.this.isDoneLocked()) {
                            TTCronetNetExpRequest.this.destroyRequestAdapterLocked();
                        }
                    }
                }
                try {
                    TTCronetNetExpRequest.this.mCallback.onNetDiagnosisRequestComplete(TTCronetNetExpRequest.this, str);
                } catch (Exception e2) {
                    Log.e(TTCronetNetExpRequest.TAG, "Exception in callback: ", e2);
                }
            }
        });
    }

    private void postTaskToExecutor(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        try {
            Executor executor = this.mExecutor;
            if (executor != null) {
                executor.execute(runnable2);
            } else {
                new Thread(runnable2, "NetExpCallback").start();
            }
        } catch (RejectedExecutionException e2) {
            Log.e(TAG, "Exception posting task to executor", e2);
        }
    }

    @Override // com.ttnet.org.chromium.net.TTNetDiagnosisRequest
    public void cancel() {
        synchronized (this.mNetDiagnosisRequestAdapterLock) {
            if (!isDoneLocked() && this.mStarted) {
                destroyRequestAdapterLocked();
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTNetDiagnosisRequest
    public void doExtraCommand(String str, String str2) {
        synchronized (this.mNetDiagnosisRequestAdapterLock) {
            if (!isDoneLocked() && this.mStarted) {
                nativeDoExtraCommand(this.mNetDiagnosisRequestAdapter, str, str2);
            }
        }
    }

    @Override // com.ttnet.org.chromium.net.TTNetDiagnosisRequest
    public void start() {
        synchronized (this.mNetDiagnosisRequestAdapterLock) {
            if (this.mStarted) {
                return;
            }
            long urlRequestContextAdapter = this.mRequestContext.getUrlRequestContextAdapter();
            int i = this.mRequestType;
            List<String> list = this.mTargets;
            long nativeCreateRequestAdapter = nativeCreateRequestAdapter(urlRequestContextAdapter, i, (String[]) list.toArray(new String[list.size()]), this.mNetDetectActions, this.mTimeoutMs);
            this.mNetDiagnosisRequestAdapter = nativeCreateRequestAdapter;
            if (nativeCreateRequestAdapter == 0) {
                throw new NullPointerException("Create native net exp request adapter failed.");
            }
            this.mStarted = true;
            nativeStart(nativeCreateRequestAdapter);
        }
    }
}
