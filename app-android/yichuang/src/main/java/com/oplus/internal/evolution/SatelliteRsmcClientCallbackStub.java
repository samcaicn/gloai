package com.oplus.internal.evolution;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import com.android.internal.util.FunctionalUtils;
import com.oplus.evolution.SatelliteRsmcClientCallback;
import com.oplus.internal.evolution.ISatelliteRsmcClientCallback;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SatelliteRsmcClientCallbackStub extends ISatelliteRsmcClientCallback.Stub {
    private WeakReference<SatelliteRsmcClientCallback> mCallbackRef;
    private final Context mContext;

    public SatelliteRsmcClientCallbackStub(Context context, SatelliteRsmcClientCallback callback) {
        this.mContext = context;
        this.mCallbackRef = new WeakReference<>(callback);
    }

    @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
    public void onServiceConnect(final boolean state) throws RemoteException {
        final SatelliteRsmcClientCallback callback = this.mCallbackRef.get();
        if (callback == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda2
            public final void runOrThrow() {
                SatelliteRsmcClientCallbackStub.this.lambda$onServiceConnect$1(callback, state);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onServiceConnect$1(final SatelliteRsmcClientCallback callback, final boolean state) throws Exception {
        this.mContext.getMainExecutor().execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteRsmcClientCallback.this.onServiceConnect(state);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
    public void onStateChanged(final int state) throws RemoteException {
        final SatelliteRsmcClientCallback callback = this.mCallbackRef.get();
        if (callback == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda10
            public final void runOrThrow() {
                SatelliteRsmcClientCallbackStub.this.lambda$onStateChanged$3(callback, state);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStateChanged$3(final SatelliteRsmcClientCallback callback, final int state) throws Exception {
        this.mContext.getMainExecutor().execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteRsmcClientCallback.this.onStateChanged(state);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
    public void queryStateResponse(final boolean on) throws RemoteException {
        final SatelliteRsmcClientCallback callback = this.mCallbackRef.get();
        if (callback == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda1
            public final void runOrThrow() {
                SatelliteRsmcClientCallbackStub.this.lambda$queryStateResponse$5(callback, on);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$queryStateResponse$5(final SatelliteRsmcClientCallback callback, final boolean on) throws Exception {
        this.mContext.getMainExecutor().execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteRsmcClientCallback.this.queryStateResponse(on);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
    public void sendData(final int type, final int len, final byte[] data) throws RemoteException {
        final SatelliteRsmcClientCallback callback = this.mCallbackRef.get();
        if (callback == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda3
            public final void runOrThrow() {
                SatelliteRsmcClientCallbackStub.this.lambda$sendData$7(callback, type, len, data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendData$7(final SatelliteRsmcClientCallback callback, final int type, final int len, final byte[] data) throws Exception {
        this.mContext.getMainExecutor().execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteRsmcClientCallback.this.sendData(type, len, data);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
    public void writeRsmcFileResponse(final int result) throws RemoteException {
        final SatelliteRsmcClientCallback callback = this.mCallbackRef.get();
        if (callback == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda8
            public final void runOrThrow() {
                SatelliteRsmcClientCallbackStub.this.lambda$writeRsmcFileResponse$9(callback, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$writeRsmcFileResponse$9(final SatelliteRsmcClientCallback callback, final int result) throws Exception {
        this.mContext.getMainExecutor().execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteRsmcClientCallback.this.writeRsmcFileResponse(result);
            }
        });
    }

    @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
    public void readRsmcFileResponse(final int len, final byte[] data) throws RemoteException {
        final SatelliteRsmcClientCallback callback = this.mCallbackRef.get();
        if (callback == null) {
            return;
        }
        Binder.withCleanCallingIdentity(new FunctionalUtils.ThrowingRunnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda11
            public final void runOrThrow() {
                SatelliteRsmcClientCallbackStub.this.lambda$readRsmcFileResponse$11(callback, len, data);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readRsmcFileResponse$11(final SatelliteRsmcClientCallback callback, final int len, final byte[] data) throws Exception {
        this.mContext.getMainExecutor().execute(new Runnable() { // from class: com.oplus.internal.evolution.SatelliteRsmcClientCallbackStub$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SatelliteRsmcClientCallback.this.readRsmcFileResponse(len, data);
            }
        });
    }

    public void setCallback(SatelliteRsmcClientCallback callback) {
        if (callback == null) {
            this.mCallbackRef = null;
        }
        this.mCallbackRef = new WeakReference<>(callback);
    }
}
