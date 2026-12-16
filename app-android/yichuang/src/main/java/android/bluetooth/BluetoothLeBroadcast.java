package android.bluetooth;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothLeBroadcast;
import android.bluetooth.BluetoothLeBroadcastSettings;
import android.bluetooth.BluetoothLeBroadcastSubgroupSettings;
import android.bluetooth.IBluetoothLeAudio;
import android.bluetooth.IBluetoothLeBroadcastCallback;
import android.content.AttributionSource;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.CloseGuard;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothLeBroadcast implements AutoCloseable, BluetoothProfile {
    private static final boolean DBG = true;
    private static final String TAG = "BluetoothLeBroadcast";
    private static final boolean VDBG = false;
    private final BluetoothAdapter mAdapter;
    private final AttributionSource mAttributionSource;
    private final Map<Callback, Executor> mCallbackExecutorMap = new HashMap();
    private final IBluetoothLeBroadcastCallback mCallback = new AnonymousClass1();
    private IBluetoothLeAudio mService = null;
    private CloseGuard mCloseGuard = new CloseGuard();

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface Callback {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface Reason {
        }

        @SystemApi
        void onBroadcastMetadataChanged(int i, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata);

        @SystemApi
        void onBroadcastStartFailed(int i);

        @SystemApi
        void onBroadcastStarted(int i, int i2);

        @SystemApi
        void onBroadcastStopFailed(int i);

        @SystemApi
        void onBroadcastStopped(int i, int i2);

        @SystemApi
        void onBroadcastUpdateFailed(int i, int i2);

        @SystemApi
        void onBroadcastUpdated(int i, int i2);

        @SystemApi
        void onPlaybackStarted(int i, int i2);

        @SystemApi
        void onPlaybackStopped(int i, int i2);
    }

    /* renamed from: android.bluetooth.BluetoothLeBroadcast$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    class AnonymousClass1 extends IBluetoothLeBroadcastCallback.Stub {
        AnonymousClass1() {
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastCallback
        public void onBroadcastStarted(final int reason, final int broadcastId) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcast.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcast$1$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcast.Callback.this.onBroadcastStarted(reason, broadcastId);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastCallback
        public void onBroadcastStartFailed(final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcast.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcast$1$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcast.Callback.this.onBroadcastStartFailed(reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastCallback
        public void onBroadcastStopped(final int reason, final int broadcastId) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcast.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcast$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcast.Callback.this.onBroadcastStopped(reason, broadcastId);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastCallback
        public void onBroadcastStopFailed(final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcast.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcast$1$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcast.Callback.this.onBroadcastStopFailed(reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastCallback
        public void onPlaybackStarted(final int reason, final int broadcastId) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcast.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcast$1$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcast.Callback.this.onPlaybackStarted(reason, broadcastId);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastCallback
        public void onPlaybackStopped(final int reason, final int broadcastId) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcast.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcast$1$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcast.Callback.this.onPlaybackStopped(reason, broadcastId);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastCallback
        public void onBroadcastUpdated(final int reason, final int broadcastId) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcast.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcast$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcast.Callback.this.onBroadcastUpdated(reason, broadcastId);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastCallback
        public void onBroadcastUpdateFailed(final int reason, final int broadcastId) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcast.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcast$1$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcast.Callback.this.onBroadcastUpdateFailed(reason, broadcastId);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastCallback
        public void onBroadcastMetadataChanged(final int broadcastId, final BluetoothLeBroadcastMetadata metadata) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcast.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcast$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcast.Callback.this.onBroadcastMetadataChanged(broadcastId, metadata);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothLeBroadcast(Context context, BluetoothAdapter adapter) {
        this.mAdapter = adapter;
        this.mAttributionSource = this.mAdapter.getAttributionSource();
        this.mCloseGuard.open("close");
    }

    protected void finalize() {
        if (this.mCloseGuard != null) {
            this.mCloseGuard.warnIfOpen();
        }
        close();
    }

    @Override // android.bluetooth.BluetoothProfile
    public int getConnectionState(BluetoothDevice device) {
        throw new UnsupportedOperationException("LE Audio Broadcasts are not connection-oriented.");
    }

    @Override // android.bluetooth.BluetoothProfile
    public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states) {
        throw new UnsupportedOperationException("LE Audio Broadcasts are not connection-oriented.");
    }

    @Override // android.bluetooth.BluetoothProfile
    public List<BluetoothDevice> getConnectedDevices() {
        throw new UnsupportedOperationException("LE Audio Broadcasts are not connection-oriented.");
    }

    @SystemApi
    public void registerCallback(Executor executor, Callback callback) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        log("registerCallback");
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                if (!this.mAdapter.isEnabled()) {
                    this.mCallbackExecutorMap.put(callback, executor);
                    return;
                }
                try {
                    IBluetoothLeAudio service = getService();
                    if (service != null) {
                        service.registerLeBroadcastCallback(this.mCallback, this.mAttributionSource);
                    }
                } catch (RemoteException e) {
                    throw e.rethrowAsRuntimeException();
                }
            }
            if (this.mCallbackExecutorMap.containsKey(callback) && this.mCallbackExecutorMap.containsValue(executor)) {
                Log.e(TAG, "This callback and executor has already been registered,return");
            } else {
                this.mCallbackExecutorMap.put(callback, executor);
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
        }
        if (this.mCallbackExecutorMap.isEmpty()) {
            try {
                IBluetoothLeAudio service = getService();
                if (service != null) {
                    service.unregisterLeBroadcastCallback(this.mCallback, this.mAttributionSource);
                }
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            } catch (IllegalStateException e2) {
                Log.e(TAG, e2.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    @SystemApi
    public void startBroadcast(BluetoothLeAudioContentMetadata contentMetadata, byte[] broadcastCode) {
        Objects.requireNonNull(contentMetadata, "contentMetadata cannot be null");
        if (this.mCallbackExecutorMap.isEmpty()) {
            throw new IllegalStateException("No callback was ever registered");
        }
        log("startBroadcasting");
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                service.startBroadcast(buildBroadcastSettingsFromMetadata(contentMetadata, broadcastCode), this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void startBroadcast(BluetoothLeBroadcastSettings broadcastSettings) {
        Objects.requireNonNull(broadcastSettings, "broadcastSettings cannot be null");
        if (this.mCallbackExecutorMap.isEmpty()) {
            throw new IllegalStateException("No callback was ever registered");
        }
        log("startBroadcasting");
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                service.startBroadcast(broadcastSettings, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void updateBroadcast(int broadcastId, BluetoothLeAudioContentMetadata contentMetadata) {
        Objects.requireNonNull(contentMetadata, "contentMetadata cannot be null");
        if (this.mCallbackExecutorMap.isEmpty()) {
            throw new IllegalStateException("No callback was ever registered");
        }
        log("updateBroadcast");
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                service.updateBroadcast(broadcastId, buildBroadcastSettingsFromMetadata(contentMetadata, null), this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void updateBroadcast(int broadcastId, BluetoothLeBroadcastSettings broadcastSettings) {
        Objects.requireNonNull(broadcastSettings, "broadcastSettings cannot be null");
        if (this.mCallbackExecutorMap.isEmpty()) {
            throw new IllegalStateException("No callback was ever registered");
        }
        log("updateBroadcast");
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                service.updateBroadcast(broadcastId, broadcastSettings, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void stopBroadcast(int broadcastId) {
        if (this.mCallbackExecutorMap.isEmpty()) {
            throw new IllegalStateException("No callback was ever registered");
        }
        log("disableBroadcastMode");
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                service.stopBroadcast(broadcastId, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public boolean isPlaying(int broadcastId) {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled()) {
            try {
                return service.isPlaying(broadcastId, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return false;
    }

    @SystemApi
    public List<BluetoothLeBroadcastMetadata> getAllBroadcastMetadata() {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                return service.getAllBroadcastMetadata(this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return Collections.emptyList();
    }

    @SystemApi
    public int getMaximumNumberOfBroadcasts() {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 1;
        }
        if (isEnabled()) {
            try {
                return service.getMaximumNumberOfBroadcasts(this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return 1;
    }

    @SystemApi
    public int getMaximumStreamsPerBroadcast() {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 1;
        }
        if (isEnabled()) {
            try {
                return service.getMaximumStreamsPerBroadcast(this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return 1;
    }

    @SystemApi
    public int getMaximumSubgroupsPerBroadcast() {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 1;
        }
        if (isEnabled()) {
            try {
                return service.getMaximumSubgroupsPerBroadcast(this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return 1;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mAdapter.closeProfileProxy(this);
    }

    private BluetoothLeBroadcastSettings buildBroadcastSettingsFromMetadata(BluetoothLeAudioContentMetadata contentMetadata, byte[] broadcastCode) {
        BluetoothLeBroadcastSubgroupSettings.Builder subgroupBuilder = new BluetoothLeBroadcastSubgroupSettings.Builder().setContentMetadata(contentMetadata);
        BluetoothLeBroadcastSettings.Builder builder = new BluetoothLeBroadcastSettings.Builder().setPublicBroadcast(true).setPublicBroadcastMetadata(contentMetadata).setBroadcastName(contentMetadata.getProgramInfo()).setBroadcastCode(broadcastCode);
        subgroupBuilder.setPreferredQuality(1);
        builder.addSubgroupSettings(subgroupBuilder.build());
        return builder.build();
    }

    private boolean isEnabled() {
        return this.mAdapter.getState() == 12;
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceConnected(IBinder service) {
        this.mService = IBluetoothLeAudio.Stub.asInterface(service);
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                return;
            }
            if (service != null) {
                try {
                    this.mService.registerLeBroadcastCallback(this.mCallback, this.mAttributionSource);
                } catch (RemoteException e) {
                    Log.e(TAG, "onServiceConnected: Failed to register Le Broadcaster callback", e);
                }
            }
        }
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceDisconnected() {
        this.mService = null;
    }

    private IBluetoothLeAudio getService() {
        return this.mService;
    }

    @Override // android.bluetooth.BluetoothProfile
    public BluetoothAdapter getAdapter() {
        return this.mAdapter;
    }

    private static void log(String msg) {
        Log.d(TAG, msg);
    }
}
