package android.bluetooth.le;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.IBluetoothGatt;
import android.content.AttributionSource;
import android.os.Binder;
import android.os.ParcelUuid;
import android.os.RemoteException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import java.util.concurrent.Executor;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class DistanceMeasurementSession {
    private static final String TAG = "DistanceMeasurementSession";
    private final AttributionSource mAttributionSource;
    private final Callback mCallback;
    private final DistanceMeasurementParams mDistanceMeasurementParams;
    private final Executor mExecutor;
    private final IBluetoothGatt mGatt;
    private final ParcelUuid mUuid;

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface Callback {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface Reason {
        }

        @SystemApi
        void onResult(BluetoothDevice bluetoothDevice, DistanceMeasurementResult distanceMeasurementResult);

        @SystemApi
        void onStartFail(int i);

        @SystemApi
        void onStarted(DistanceMeasurementSession distanceMeasurementSession);

        @SystemApi
        void onStopped(DistanceMeasurementSession distanceMeasurementSession, int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface StopSessionReturnValues {
    }

    public DistanceMeasurementSession(IBluetoothGatt gatt, ParcelUuid uuid, DistanceMeasurementParams params, Executor executor, AttributionSource attributionSource, Callback callback) {
        Objects.requireNonNull(gatt, "gatt is null");
        Objects.requireNonNull(params, "params is null");
        Objects.requireNonNull(executor, "executor is null");
        Objects.requireNonNull(callback, "callback is null");
        this.mGatt = gatt;
        this.mUuid = uuid;
        this.mDistanceMeasurementParams = params;
        this.mExecutor = executor;
        this.mAttributionSource = attributionSource;
        this.mCallback = callback;
    }

    @SystemApi
    public int stopSession() {
        try {
            return this.mGatt.stopDistanceMeasurement(this.mUuid, this.mDistanceMeasurementParams.getDevice(), this.mDistanceMeasurementParams.getMethodId(), this.mAttributionSource);
        } catch (RemoteException e) {
            throw e.rethrowAsRuntimeException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStarted$0() {
        this.mCallback.onStarted(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onStarted() {
        executeCallback(new Runnable() { // from class: android.bluetooth.le.DistanceMeasurementSession$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                DistanceMeasurementSession.this.lambda$onStarted$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartFail$1(int reason) {
        this.mCallback.onStartFail(reason);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onStartFail(final int reason) {
        executeCallback(new Runnable() { // from class: android.bluetooth.le.DistanceMeasurementSession$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                DistanceMeasurementSession.this.lambda$onStartFail$1(reason);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStopped$2(int reason) {
        this.mCallback.onStopped(this, reason);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onStopped(final int reason) {
        executeCallback(new Runnable() { // from class: android.bluetooth.le.DistanceMeasurementSession$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DistanceMeasurementSession.this.lambda$onStopped$2(reason);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResult$3(BluetoothDevice device, DistanceMeasurementResult result) {
        this.mCallback.onResult(device, result);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onResult(final BluetoothDevice device, final DistanceMeasurementResult result) {
        executeCallback(new Runnable() { // from class: android.bluetooth.le.DistanceMeasurementSession$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DistanceMeasurementSession.this.lambda$onResult$3(device, result);
            }
        });
    }

    private void executeCallback(Runnable runnable) {
        long identity = Binder.clearCallingIdentity();
        try {
            this.mExecutor.execute(runnable);
        } finally {
            Binder.restoreCallingIdentity(identity);
        }
    }
}
