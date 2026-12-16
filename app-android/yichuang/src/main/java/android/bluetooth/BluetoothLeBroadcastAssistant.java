package android.bluetooth;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothLeBroadcastAssistant;
import android.bluetooth.IBluetoothLeBroadcastAssistant;
import android.bluetooth.IBluetoothLeBroadcastAssistantCallback;
import android.bluetooth.le.ScanFilter;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.CloseGuard;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothLeBroadcastAssistant implements BluetoothProfile, AutoCloseable {

    @SystemApi
    public static final String ACTION_CONNECTION_STATE_CHANGED = "android.bluetooth.action.CONNECTION_STATE_CHANGED";
    private static final boolean DBG = true;
    private static final String TAG = "BluetoothLeBroadcastAssistant";
    private BluetoothAdapter mBluetoothAdapter;
    private final Map<Callback, Executor> mCallbackExecutorMap = new HashMap();
    private final IBluetoothLeBroadcastAssistantCallback mCallback = new AnonymousClass1();
    private IBluetoothLeBroadcastAssistant mService = null;
    private CloseGuard mCloseGuard = new CloseGuard();

    /* renamed from: android.bluetooth.BluetoothLeBroadcastAssistant$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    class AnonymousClass1 extends IBluetoothLeBroadcastAssistantCallback.Stub {
        AnonymousClass1() {
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSearchStarted(final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSearchStarted(reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSearchStartFailed(final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSearchStartFailed(reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSearchStopped(final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSearchStopped(reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSearchStopFailed(final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSearchStopFailed(reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSourceFound(final BluetoothLeBroadcastMetadata source) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSourceFound(source);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSourceAdded(final BluetoothDevice sink, final int sourceId, final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSourceAdded(sink, sourceId, reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSourceAddFailed(final BluetoothDevice sink, final BluetoothLeBroadcastMetadata source, final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSourceAddFailed(sink, source, reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSourceModified(final BluetoothDevice sink, final int sourceId, final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSourceModified(sink, sourceId, reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSourceModifyFailed(final BluetoothDevice sink, final int sourceId, final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSourceModifyFailed(sink, sourceId, reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSourceRemoved(final BluetoothDevice sink, final int sourceId, final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSourceRemoved(sink, sourceId, reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSourceRemoveFailed(final BluetoothDevice sink, final int sourceId, final int reason) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSourceRemoveFailed(sink, sourceId, reason);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onReceiveStateChanged(final BluetoothDevice sink, final int sourceId, final BluetoothLeBroadcastReceiveState state) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onReceiveStateChanged(sink, sourceId, state);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeBroadcastAssistantCallback
        public void onSourceLost(final int broadcastId) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeBroadcastAssistant.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeBroadcastAssistant.Callback.this.onSourceLost(broadcastId);
                    }
                });
            }
        }
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface Callback {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface Reason {
        }

        @SystemApi
        void onReceiveStateChanged(BluetoothDevice bluetoothDevice, int i, BluetoothLeBroadcastReceiveState bluetoothLeBroadcastReceiveState);

        @SystemApi
        void onSearchStartFailed(int i);

        @SystemApi
        void onSearchStarted(int i);

        @SystemApi
        void onSearchStopFailed(int i);

        @SystemApi
        void onSearchStopped(int i);

        @SystemApi
        void onSourceAddFailed(BluetoothDevice bluetoothDevice, BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata, int i);

        @SystemApi
        void onSourceAdded(BluetoothDevice bluetoothDevice, int i, int i2);

        @SystemApi
        void onSourceFound(BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata);

        @SystemApi
        void onSourceModified(BluetoothDevice bluetoothDevice, int i, int i2);

        @SystemApi
        void onSourceModifyFailed(BluetoothDevice bluetoothDevice, int i, int i2);

        @SystemApi
        void onSourceRemoveFailed(BluetoothDevice bluetoothDevice, int i, int i2);

        @SystemApi
        void onSourceRemoved(BluetoothDevice bluetoothDevice, int i, int i2);

        @SystemApi
        default void onSourceLost(int broadcastId) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothLeBroadcastAssistant(Context context, BluetoothAdapter bluetoothAdapter) {
        this.mBluetoothAdapter = bluetoothAdapter;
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
        this.mBluetoothAdapter.closeProfileProxy(this);
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceConnected(IBinder service) {
        this.mService = IBluetoothLeBroadcastAssistant.Stub.asInterface(service);
        log("onServiceConnected");
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                return;
            }
            try {
                this.mService.registerCallback(this.mCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "onServiceConnected: Failed to register Le Broadcaster Assistant callback", e);
            }
        }
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceDisconnected() {
        this.mService = null;
    }

    private IBluetoothLeBroadcastAssistant getService() {
        return this.mService;
    }

    @Override // android.bluetooth.BluetoothProfile
    public BluetoothAdapter getAdapter() {
        return this.mBluetoothAdapter;
    }

    @Override // android.bluetooth.BluetoothProfile
    @SystemApi
    public int getConnectionState(BluetoothDevice sink) {
        log("getConnectionState(" + sink + ")");
        Objects.requireNonNull(sink, "sink cannot be null");
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 0;
        }
        if (this.mBluetoothAdapter.isEnabled() && isValidDevice(sink)) {
            try {
                return service.getConnectionState(sink);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        return 0;
    }

    @Override // android.bluetooth.BluetoothProfile
    @SystemApi
    public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states) {
        log("getDevicesMatchingConnectionStates()");
        Objects.requireNonNull(states, "states cannot be null");
        IBluetoothLeBroadcastAssistant service = getService();
        List<BluetoothDevice> defaultValue = new ArrayList<>();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (this.mBluetoothAdapter.isEnabled()) {
            try {
                return service.getDevicesMatchingConnectionStates(states);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return defaultValue;
    }

    @Override // android.bluetooth.BluetoothProfile
    @SystemApi
    public List<BluetoothDevice> getConnectedDevices() {
        log("getConnectedDevices()");
        IBluetoothLeBroadcastAssistant service = getService();
        List<BluetoothDevice> defaultValue = new ArrayList<>();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (this.mBluetoothAdapter.isEnabled()) {
            try {
                return service.getConnectedDevices();
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return defaultValue;
    }

    @SystemApi
    public boolean setConnectionPolicy(BluetoothDevice device, int connectionPolicy) {
        log("setConnectionPolicy()");
        Objects.requireNonNull(device, "device cannot be null");
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (!this.mBluetoothAdapter.isEnabled() || !isValidDevice(device)) {
            return false;
        }
        if (connectionPolicy == 0 || connectionPolicy == 100) {
            try {
                return service.setConnectionPolicy(device, connectionPolicy);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    @SystemApi
    public int getConnectionPolicy(BluetoothDevice device) {
        log("getConnectionPolicy()");
        Objects.requireNonNull(device, "device cannot be null");
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 0;
        }
        if (this.mBluetoothAdapter.isEnabled() && isValidDevice(device)) {
            try {
                return service.getConnectionPolicy(device);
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
            if (this.mCallbackExecutorMap.isEmpty()) {
                if (!this.mBluetoothAdapter.isEnabled()) {
                    this.mCallbackExecutorMap.put(callback, executor);
                    return;
                }
                try {
                    IBluetoothLeBroadcastAssistant service = getService();
                    if (service != null) {
                        service.registerCallback(this.mCallback);
                    }
                } catch (RemoteException e) {
                    throw e.rethrowAsRuntimeException();
                }
            }
            if (this.mCallbackExecutorMap.containsKey(callback)) {
                throw new IllegalArgumentException("This callback has already been registered");
            }
            this.mCallbackExecutorMap.put(callback, executor);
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
                    IBluetoothLeBroadcastAssistant service = getService();
                    if (service != null) {
                        service.unregisterCallback(this.mCallback);
                    }
                } catch (RemoteException e) {
                    throw e.rethrowAsRuntimeException();
                }
            }
        }
    }

    @SystemApi
    public void startSearchingForSources(List<ScanFilter> filters) {
        log("searchForBroadcastSources");
        Objects.requireNonNull(filters, "filters can be empty, but not null");
        if (this.mCallback == null) {
            throw new IllegalStateException("No callback was ever registered");
        }
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                throw new IllegalStateException("All callbacks are unregistered");
            }
        }
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (this.mBluetoothAdapter.isEnabled()) {
            try {
                service.startSearchingForSources(filters);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    @SystemApi
    public void stopSearchingForSources() {
        log("stopSearchingForSources:");
        if (this.mCallback == null) {
            throw new IllegalStateException("No callback was ever registered");
        }
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                throw new IllegalStateException("All callbacks are unregistered");
            }
        }
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (this.mBluetoothAdapter.isEnabled()) {
            try {
                service.stopSearchingForSources();
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    @SystemApi
    public boolean isSearchInProgress() {
        log("stopSearchingForSources:");
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (this.mBluetoothAdapter.isEnabled()) {
            try {
                return service.isSearchInProgress();
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    @SystemApi
    public void addSource(BluetoothDevice sink, BluetoothLeBroadcastMetadata sourceMetadata, boolean isGroupOp) {
        log("addBroadcastSource: " + sourceMetadata + " on " + sink);
        Objects.requireNonNull(sink, "sink cannot be null");
        Objects.requireNonNull(sourceMetadata, "sourceMetadata cannot be null");
        if (this.mCallback == null) {
            throw new IllegalStateException("No callback was ever registered");
        }
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                throw new IllegalStateException("All callbacks are unregistered");
            }
        }
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (this.mBluetoothAdapter.isEnabled() && isValidDevice(sink)) {
            try {
                service.addSource(sink, sourceMetadata, isGroupOp);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    @SystemApi
    public void modifySource(BluetoothDevice sink, int sourceId, BluetoothLeBroadcastMetadata updatedMetadata) {
        log("updateBroadcastSource: " + updatedMetadata + " on " + sink);
        Objects.requireNonNull(sink, "sink cannot be null");
        Objects.requireNonNull(updatedMetadata, "updatedMetadata cannot be null");
        if (this.mCallback == null) {
            throw new IllegalStateException("No callback was ever registered");
        }
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                throw new IllegalStateException("All callbacks are unregistered");
            }
        }
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (this.mBluetoothAdapter.isEnabled() && isValidDevice(sink)) {
            try {
                service.modifySource(sink, sourceId, updatedMetadata);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    @SystemApi
    public void removeSource(BluetoothDevice sink, int sourceId) {
        log("removeBroadcastSource: " + sourceId + " from " + sink);
        Objects.requireNonNull(sink, "sink cannot be null");
        if (this.mCallback == null) {
            throw new IllegalStateException("No callback was ever registered");
        }
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                throw new IllegalStateException("All callbacks are unregistered");
            }
        }
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (this.mBluetoothAdapter.isEnabled() && isValidDevice(sink)) {
            try {
                service.removeSource(sink, sourceId);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    @SystemApi
    public List<BluetoothLeBroadcastReceiveState> getAllSources(BluetoothDevice sink) {
        log("getAllSources()");
        Objects.requireNonNull(sink, "sink cannot be null");
        IBluetoothLeBroadcastAssistant service = getService();
        List<BluetoothLeBroadcastReceiveState> defaultValue = new ArrayList<>();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
        } else if (this.mBluetoothAdapter.isEnabled()) {
            try {
                return service.getAllSources(sink);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return defaultValue;
    }

    @SystemApi
    public int getMaximumSourceCapacity(BluetoothDevice sink) {
        Objects.requireNonNull(sink, "sink cannot be null");
        IBluetoothLeBroadcastAssistant service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            log(Log.getStackTraceString(new Throwable()));
            return 0;
        }
        if (this.mBluetoothAdapter.isEnabled() && isValidDevice(sink)) {
            try {
                return service.getMaximumSourceCapacity(sink);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        return 0;
    }

    private static void log(String msg) {
        Log.d(TAG, msg);
    }

    private static boolean isValidDevice(BluetoothDevice device) {
        return device != null && BluetoothAdapter.checkBluetoothAddress(device.getAddress());
    }
}
