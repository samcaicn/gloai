package com.oplus.internal.evolution;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import com.android.internal.util.FunctionalUtils;
import com.oplus.evolution.SatelliteReadyCallback;
import com.oplus.evolution.SatelliteReadyInfo;
import com.oplus.internal.evolution.ISatelliteReadyCallback;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SatelliteReadyCallBackStub extends ISatelliteReadyCallback.Stub {
    private WeakReference<SatelliteReadyCallback> mCallbackRef;
    private final Context mContext;

    public SatelliteReadyCallBackStub(Context context, SatelliteReadyCallback callback) {
        this.mContext = context;
        this.mCallbackRef = new WeakReference<>(callback);
    }

    @Override // com.oplus.internal.evolution.ISatelliteReadyCallback
    public void onSatelliteReady(final int code, final SatelliteReadyInfo info) throws RemoteException {
        final SatelliteReadyCallback callback = this.mCallbackRef.get();
        if (callback == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteReadyCallBackStub$$ExternalSyntheticLambda0
            public final void runOrThrow() {
                SatelliteReadyCallBackStub.this.lambda$onSatelliteReady$1(callback, code, info);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSatelliteReady$1(final SatelliteReadyCallback callback, final int code, final SatelliteReadyInfo info) throws Exception {
        this.mContext.getMainExecutor().execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteReadyCallBackStub$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteReadyCallback.this.onSatelliteReady(code, info);
            }
        });
    }

    public void setCallback(SatelliteReadyCallback callback) {
        this.mCallbackRef = new WeakReference<>(callback);
    }
}
