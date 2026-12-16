package android.bluetooth.le;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.IBluetoothGatt;
import android.bluetooth.le.DistanceMeasurementSession;
import android.bluetooth.le.IDistanceMeasurementCallback;
import android.content.AttributionSource;
import android.os.CancellationSignal;
import android.os.ParcelUuid;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class DistanceMeasurementManager {
    private static final String TAG = "DistanceMeasurementManager";
    private final AttributionSource mAttributionSource;
    private final BluetoothAdapter mBluetoothAdapter;
    private final ConcurrentHashMap<BluetoothDevice, DistanceMeasurementSession> mSessionMap = new ConcurrentHashMap<>();
    private final IDistanceMeasurementCallback mCallbackWrapper = new IDistanceMeasurementCallback.Stub() { // from class: android.bluetooth.le.DistanceMeasurementManager.1
        @Override // android.bluetooth.le.IDistanceMeasurementCallback
        public void onStarted(BluetoothDevice device) {
            DistanceMeasurementSession session = (DistanceMeasurementSession) DistanceMeasurementManager.this.mSessionMap.get(device);
            session.onStarted();
        }

        @Override // android.bluetooth.le.IDistanceMeasurementCallback
        public void onStartFail(BluetoothDevice device, int reason) {
            DistanceMeasurementSession session = (DistanceMeasurementSession) DistanceMeasurementManager.this.mSessionMap.get(device);
            session.onStartFail(reason);
            DistanceMeasurementManager.this.mSessionMap.remove(device);
        }

        @Override // android.bluetooth.le.IDistanceMeasurementCallback
        public void onStopped(BluetoothDevice device, int reason) {
            DistanceMeasurementSession session = (DistanceMeasurementSession) DistanceMeasurementManager.this.mSessionMap.get(device);
            session.onStopped(reason);
            DistanceMeasurementManager.this.mSessionMap.remove(device);
        }

        @Override // android.bluetooth.le.IDistanceMeasurementCallback
        public void onResult(BluetoothDevice device, DistanceMeasurementResult result) {
            DistanceMeasurementSession session = (DistanceMeasurementSession) DistanceMeasurementManager.this.mSessionMap.get(device);
            session.onResult(device, result);
        }
    };
    private final ParcelUuid mUuid = new ParcelUuid(UUID.randomUUID());

    public DistanceMeasurementManager(BluetoothAdapter bluetoothAdapter) {
        this.mBluetoothAdapter = (BluetoothAdapter) Objects.requireNonNull(bluetoothAdapter);
        this.mAttributionSource = this.mBluetoothAdapter.getAttributionSource();
    }

    @SystemApi
    public List<DistanceMeasurementMethod> getSupportedMethods() {
        List<DistanceMeasurementMethod> supportedMethods = new ArrayList<>();
        try {
            IBluetoothGatt gatt = this.mBluetoothAdapter.getBluetoothGatt();
            if (gatt == null) {
                Log.e(TAG, "Bluetooth GATT is null");
                return supportedMethods;
            }
            return gatt.getSupportedDistanceMeasurementMethods(this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to get supported methods - ", e);
            return supportedMethods;
        }
    }

    @SystemApi
    public CancellationSignal startMeasurementSession(DistanceMeasurementParams params, Executor executor, DistanceMeasurementSession.Callback callback) {
        Objects.requireNonNull(params, "params is null");
        Objects.requireNonNull(executor, "executor is null");
        Objects.requireNonNull(callback, "callback is null");
        try {
            IBluetoothGatt gatt = this.mBluetoothAdapter.getBluetoothGatt();
            if (gatt == null) {
                Log.e(TAG, "Bluetooth GATT is null");
                return null;
            }
            final DistanceMeasurementSession session = new DistanceMeasurementSession(gatt, this.mUuid, params, executor, this.mAttributionSource, callback);
            CancellationSignal cancellationSignal = new CancellationSignal();
            cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: android.bluetooth.le.DistanceMeasurementManager$$ExternalSyntheticLambda0
                @Override // android.os.CancellationSignal.OnCancelListener
                public final void onCancel() {
                    DistanceMeasurementSession.this.stopSession();
                }
            });
            if (this.mSessionMap.containsKey(params.getDevice())) {
                throw new IllegalStateException(params.getDevice().getAnonymizedAddress() + " already registered");
            }
            this.mSessionMap.put(params.getDevice(), session);
            gatt.startDistanceMeasurement(this.mUuid, params, this.mCallbackWrapper, this.mAttributionSource);
            return cancellationSignal;
        } catch (RemoteException e) {
            throw e.rethrowAsRuntimeException();
        }
    }

    @SystemApi
    public int getChannelSoundingMaxSupportedSecurityLevel(BluetoothDevice remoteDevice) {
        Objects.requireNonNull(remoteDevice, "remote device is null");
        try {
            IBluetoothGatt gatt = this.mBluetoothAdapter.getBluetoothGatt();
            if (gatt == null) {
                Log.e(TAG, "Bluetooth GATT is null");
                return 0;
            }
            return gatt.getChannelSoundingMaxSupportedSecurityLevel(remoteDevice, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to get supported security Level - ", e);
            return 0;
        }
    }

    @SystemApi
    public int getLocalChannelSoundingMaxSupportedSecurityLevel() {
        try {
            IBluetoothGatt gatt = this.mBluetoothAdapter.getBluetoothGatt();
            if (gatt == null) {
                Log.e(TAG, "Bluetooth GATT is null");
                return 0;
            }
            return gatt.getLocalChannelSoundingMaxSupportedSecurityLevel(this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to get supported security Level - ", e);
            return 0;
        }
    }
}
