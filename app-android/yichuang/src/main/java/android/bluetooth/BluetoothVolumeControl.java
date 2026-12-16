package android.bluetooth;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothVolumeControl;
import android.bluetooth.IBluetoothVolumeControl;
import android.bluetooth.IBluetoothVolumeControlCallback;
import android.content.AttributionSource;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.CloseGuard;
import android.util.Log;
import com.android.bluetooth.flags.Flags;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothVolumeControl implements BluetoothProfile, AutoCloseable {

    @SystemApi
    public static final String ACTION_CONNECTION_STATE_CHANGED = "android.bluetooth.volume-control.profile.action.CONNECTION_STATE_CHANGED";
    private static final boolean DBG = true;
    private static final String TAG = "BluetoothVolumeControl";
    private static final boolean VDBG = false;
    private BluetoothAdapter mAdapter;
    private final AttributionSource mAttributionSource;
    private final Map<Callback, Executor> mCallbackExecutorMap = new HashMap();
    private final IBluetoothVolumeControlCallback mCallback = new VolumeControlNotifyCallback(this.mCallbackExecutorMap);
    private IBluetoothVolumeControl mService = null;
    private CloseGuard mCloseGuard = new CloseGuard();

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface Callback {
        @SystemApi
        @Deprecated
        default void onVolumeOffsetChanged(BluetoothDevice device, int volumeOffset) {
        }

        @SystemApi
        default void onVolumeOffsetChanged(BluetoothDevice device, int instanceId, int volumeOffset) {
            if (instanceId == 1) {
                onVolumeOffsetChanged(device, volumeOffset);
            }
        }

        @SystemApi
        default void onVolumeOffsetAudioLocationChanged(BluetoothDevice device, int instanceId, int audioLocation) {
        }

        @SystemApi
        default void onVolumeOffsetAudioDescriptionChanged(BluetoothDevice device, int instanceId, String audioDescription) {
        }

        @SystemApi
        default void onDeviceVolumeChanged(BluetoothDevice device, int volume) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private class VolumeControlNotifyCallback extends IBluetoothVolumeControlCallback.Stub {
        private final Map<Callback, Executor> mCallbackMap;

        VolumeControlNotifyCallback(Map<Callback, Executor> callbackMap) {
            this.mCallbackMap = callbackMap;
        }

        private void forEach(final Consumer<Callback> consumer) {
            synchronized (this.mCallbackMap) {
                this.mCallbackMap.forEach(new BiConsumer() { // from class: android.bluetooth.BluetoothVolumeControl$VolumeControlNotifyCallback$$ExternalSyntheticLambda5
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        ((Executor) obj2).execute(new Runnable() { // from class: android.bluetooth.BluetoothVolumeControl$VolumeControlNotifyCallback$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                r1.accept(r2);
                            }
                        });
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothVolumeControlCallback
        public void onVolumeOffsetChanged(final BluetoothDevice device, final int instanceId, final int volumeOffset) {
            Attributable.setAttributionSource(device, BluetoothVolumeControl.this.mAttributionSource);
            if (Flags.leaudioMultipleVocsInstancesApi()) {
                forEach(new Consumer() { // from class: android.bluetooth.BluetoothVolumeControl$VolumeControlNotifyCallback$$ExternalSyntheticLambda4
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((BluetoothVolumeControl.Callback) obj).onVolumeOffsetChanged(BluetoothDevice.this, instanceId, volumeOffset);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothVolumeControlCallback
        public void onVolumeOffsetAudioLocationChanged(final BluetoothDevice device, final int instanceId, final int audioLocation) {
            Attributable.setAttributionSource(device, BluetoothVolumeControl.this.mAttributionSource);
            forEach(new Consumer() { // from class: android.bluetooth.BluetoothVolumeControl$VolumeControlNotifyCallback$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((BluetoothVolumeControl.Callback) obj).onVolumeOffsetAudioLocationChanged(BluetoothDevice.this, instanceId, audioLocation);
                }
            });
        }

        @Override // android.bluetooth.IBluetoothVolumeControlCallback
        public void onVolumeOffsetAudioDescriptionChanged(final BluetoothDevice device, final int instanceId, final String audioDescription) {
            Attributable.setAttributionSource(device, BluetoothVolumeControl.this.mAttributionSource);
            forEach(new Consumer() { // from class: android.bluetooth.BluetoothVolumeControl$VolumeControlNotifyCallback$$ExternalSyntheticLambda2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((BluetoothVolumeControl.Callback) obj).onVolumeOffsetAudioDescriptionChanged(BluetoothDevice.this, instanceId, audioDescription);
                }
            });
        }

        @Override // android.bluetooth.IBluetoothVolumeControlCallback
        public void onDeviceVolumeChanged(final BluetoothDevice device, final int volume) {
            Attributable.setAttributionSource(device, BluetoothVolumeControl.this.mAttributionSource);
            forEach(new Consumer() { // from class: android.bluetooth.BluetoothVolumeControl$VolumeControlNotifyCallback$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((BluetoothVolumeControl.Callback) obj).onDeviceVolumeChanged(BluetoothDevice.this, volume);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothVolumeControl(Context context, BluetoothAdapter adapter) {
        this.mAdapter = adapter;
        this.mAttributionSource = adapter.getAttributionSource();
        this.mCloseGuard.open("close");
    }

    protected void finalize() {
        if (this.mCloseGuard != null) {
            this.mCloseGuard.warnIfOpen();
        }
        close();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mAdapter.closeProfileProxy(this);
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceConnected(IBinder service) {
        this.mService = IBluetoothVolumeControl.Stub.asInterface(service);
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                return;
            }
            try {
                this.mService.registerCallback(this.mCallback, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, "onBluetoothServiceUp: Failed to register VolumeControl callback", e);
            }
        }
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceDisconnected() {
        this.mService = null;
    }

    private IBluetoothVolumeControl getService() {
        return this.mService;
    }

    @Override // android.bluetooth.BluetoothProfile
    public BluetoothAdapter getAdapter() {
        return this.mAdapter;
    }

    @Override // android.bluetooth.BluetoothProfile
    @SystemApi
    public List<BluetoothDevice> getConnectedDevices() {
        log("getConnectedDevices()");
        IBluetoothVolumeControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                return Attributable.setAttributionSource(service.getConnectedDevices(this.mAttributionSource), this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return Collections.emptyList();
    }

    @Override // android.bluetooth.BluetoothProfile
    public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states) {
        log("getDevicesMatchingStates()");
        IBluetoothVolumeControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                return Attributable.setAttributionSource(service.getDevicesMatchingConnectionStates(states, this.mAttributionSource), this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return Collections.emptyList();
    }

    @Override // android.bluetooth.BluetoothProfile
    public int getConnectionState(BluetoothDevice device) {
        log("getConnectionState(" + device + ")");
        IBluetoothVolumeControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 0;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getConnectionState(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        return 0;
    }

    @SystemApi
    public void registerCallback(Executor executor, Callback callback) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        log("registerCallback");
        synchronized (this.mCallbackExecutorMap) {
            if (!this.mAdapter.isEnabled()) {
                this.mCallbackExecutorMap.put(callback, executor);
                return;
            }
            if (this.mCallbackExecutorMap.containsKey(callback)) {
                throw new IllegalArgumentException("This callback has already been registered");
            }
            IBluetoothVolumeControl service = getService();
            if (service == null) {
                return;
            }
            try {
                boolean isRegisterCallbackRequired = this.mCallbackExecutorMap.isEmpty();
                this.mCallbackExecutorMap.put(callback, executor);
                if (isRegisterCallbackRequired) {
                    service.registerCallback(this.mCallback, this.mAttributionSource);
                } else {
                    service.notifyNewRegisteredCallback(new VolumeControlNotifyCallback(Map.of(callback, executor)), this.mAttributionSource);
                }
            } catch (RemoteException e) {
                this.mCallbackExecutorMap.remove(callback);
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void unregisterCallback(Callback callback) {
        Objects.requireNonNull(callback, "callback cannot be null");
        log("unregisterCallback");
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.remove(callback) == null) {
                throw new IllegalArgumentException("This callback has not been registered");
            }
            if (this.mCallbackExecutorMap.isEmpty()) {
                try {
                    IBluetoothVolumeControl service = getService();
                    if (service != null) {
                        service.unregisterCallback(this.mCallback, this.mAttributionSource);
                    }
                } catch (RemoteException e) {
                    Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                    throw e.rethrowAsRuntimeException();
                } catch (IllegalStateException e2) {
                    Log.e(TAG, e2.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                }
            }
        }
    }

    @SystemApi
    @Deprecated
    public void setVolumeOffset(BluetoothDevice device, int volumeOffset) {
        setVolumeOffsetInternal(device, 1, volumeOffset);
    }

    @SystemApi
    public void setVolumeOffset(BluetoothDevice device, int instanceId, int volumeOffset) {
        setVolumeOffsetInternal(device, instanceId, volumeOffset);
    }

    private void setVolumeOffsetInternal(BluetoothDevice device, int instanceId, int volumeOffset) {
        log("setVolumeOffset(" + device + "/" + instanceId + " volumeOffset: " + volumeOffset + ")");
        IBluetoothVolumeControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                service.setVolumeOffset(device, instanceId, volumeOffset, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    @SystemApi
    public boolean isVolumeOffsetAvailable(BluetoothDevice device) {
        log("isVolumeOffsetAvailable(" + device + ")");
        IBluetoothVolumeControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (!isEnabled()) {
            return false;
        }
        try {
            return service.isVolumeOffsetAvailable(device, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    @SystemApi
    public int getNumberOfVolumeOffsetInstances(BluetoothDevice device) {
        log("getNumberOfVolumeOffsetInstances(" + device + ")");
        IBluetoothVolumeControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 0;
        }
        if (!isEnabled()) {
            return 0;
        }
        try {
            return service.getNumberOfVolumeOffsetInstances(device, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return 0;
        }
    }

    @SystemApi
    public boolean setConnectionPolicy(BluetoothDevice device, int connectionPolicy) {
        log("setConnectionPolicy(" + device + ", " + connectionPolicy + ")");
        IBluetoothVolumeControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (!isEnabled() || !isValidDevice(device)) {
            return false;
        }
        if (connectionPolicy == 0 || connectionPolicy == 100) {
            try {
                return service.setConnectionPolicy(device, connectionPolicy, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    @SystemApi
    public int getConnectionPolicy(BluetoothDevice device) {
        IBluetoothVolumeControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 0;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getConnectionPolicy(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        return 0;
    }

    @SystemApi
    public void setDeviceVolume(BluetoothDevice device, int volume, boolean isGroupOperation) {
        if (volume < 0 || volume > 255) {
            throw new IllegalArgumentException("illegal volume " + volume);
        }
        IBluetoothVolumeControl service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                service.setDeviceVolume(device, volume, isGroupOperation, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    private boolean isEnabled() {
        return this.mAdapter.getState() == 12;
    }

    private static boolean isValidDevice(BluetoothDevice device) {
        return device != null && BluetoothAdapter.checkBluetoothAddress(device.getAddress());
    }

    private static void log(String msg) {
        Log.d(TAG, msg);
    }
}
