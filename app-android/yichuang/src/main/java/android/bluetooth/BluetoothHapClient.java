package android.bluetooth;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothHapClient;
import android.bluetooth.IBluetoothHapClient;
import android.bluetooth.IBluetoothHapClientCallback;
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
public final class BluetoothHapClient implements BluetoothProfile, AutoCloseable {

    @SystemApi
    public static final String ACTION_HAP_CONNECTION_STATE_CHANGED = "android.bluetooth.action.HAP_CONNECTION_STATE_CHANGED";
    public static final String ACTION_HAP_DEVICE_AVAILABLE = "android.bluetooth.action.HAP_DEVICE_AVAILABLE";
    private static final boolean DBG = false;
    public static final String EXTRA_HAP_FEATURES = "android.bluetooth.extra.HAP_FEATURES";
    public static final int FEATURE_DYNAMIC_PRESETS_MASK = 16;
    public static final int FEATURE_HEARING_AID_TYPE_MASK = 3;
    public static final int FEATURE_INDEPENDENT_PRESETS_MASK = 8;
    public static final int FEATURE_SYNCHRONIZATED_PRESETS_MASK = 4;
    public static final int FEATURE_WRITABLE_PRESETS_MASK = 32;

    @SystemApi
    public static final int PRESET_INDEX_UNAVAILABLE = 0;
    private static final String TAG = "BluetoothHapClient";

    @SystemApi
    public static final int TYPE_BANDED = 2;

    @SystemApi
    public static final int TYPE_BINAURAL = 0;

    @SystemApi
    public static final int TYPE_MONAURAL = 1;

    @SystemApi
    public static final int TYPE_RFU = 3;
    private static final boolean VDBG = false;
    private final BluetoothAdapter mAdapter;
    private final AttributionSource mAttributionSource;
    private final Map<Callback, Executor> mCallbackExecutorMap = new HashMap();
    private final IBluetoothHapClientCallback mCallback = new AnonymousClass1();
    private IBluetoothHapClient mService = null;
    private CloseGuard mCloseGuard = new CloseGuard();

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface Callback {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface GroupPresetNameChangeFailureReason {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface GroupPresetSelectionFailureReason {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface PresetInfoChangeReason {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface PresetNameChangeFailureReason {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface PresetSelectionFailureReason {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface PresetSelectionReason {
        }

        @SystemApi
        void onPresetInfoChanged(BluetoothDevice bluetoothDevice, List<BluetoothHapPresetInfo> list, int i);

        @SystemApi
        void onPresetSelected(BluetoothDevice bluetoothDevice, int i, int i2);

        @SystemApi
        void onPresetSelectionFailed(BluetoothDevice bluetoothDevice, int i);

        @SystemApi
        void onPresetSelectionForGroupFailed(int i, int i2);

        @SystemApi
        void onSetPresetNameFailed(BluetoothDevice bluetoothDevice, int i);

        @SystemApi
        void onSetPresetNameForGroupFailed(int i, int i2);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    @interface FeatureMask {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    @interface HearingAidType {
    }

    /* renamed from: android.bluetooth.BluetoothHapClient$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    class AnonymousClass1 extends IBluetoothHapClientCallback.Stub {
        AnonymousClass1() {
        }

        @Override // android.bluetooth.IBluetoothHapClientCallback
        public void onPresetSelected(final BluetoothDevice device, final int presetIndex, final int reasonCode) {
            Attributable.setAttributionSource(device, BluetoothHapClient.this.mAttributionSource);
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothHapClient.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothHapClient$1$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothHapClient.Callback.this.onPresetSelected(device, presetIndex, reasonCode);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothHapClientCallback
        public void onPresetSelectionFailed(final BluetoothDevice device, final int status) {
            Attributable.setAttributionSource(device, BluetoothHapClient.this.mAttributionSource);
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothHapClient.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothHapClient$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothHapClient.Callback.this.onPresetSelectionFailed(device, status);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothHapClientCallback
        public void onPresetSelectionForGroupFailed(final int hapGroupId, final int statusCode) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothHapClient.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothHapClient$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothHapClient.Callback.this.onPresetSelectionForGroupFailed(hapGroupId, statusCode);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothHapClientCallback
        public void onPresetInfoChanged(final BluetoothDevice device, final List<BluetoothHapPresetInfo> presetInfoList, final int statusCode) {
            Attributable.setAttributionSource(device, BluetoothHapClient.this.mAttributionSource);
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothHapClient.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothHapClient$1$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothHapClient.Callback.this.onPresetInfoChanged(device, presetInfoList, statusCode);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothHapClientCallback
        public void onSetPresetNameFailed(final BluetoothDevice device, final int status) {
            Attributable.setAttributionSource(device, BluetoothHapClient.this.mAttributionSource);
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothHapClient.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothHapClient$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothHapClient.Callback.this.onSetPresetNameFailed(device, status);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothHapClientCallback
        public void onSetPresetNameForGroupFailed(final int hapGroupId, final int status) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothHapClient.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothHapClient$1$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothHapClient.Callback.this.onSetPresetNameForGroupFailed(hapGroupId, status);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothHapClient(Context context, BluetoothAdapter adapter) {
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

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mAdapter.closeProfileProxy(this);
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceConnected(IBinder service) {
        this.mService = IBluetoothHapClient.Stub.asInterface(service);
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                return;
            }
            if (service != null) {
                try {
                    this.mService.registerCallback(this.mCallback, this.mAttributionSource);
                } catch (RemoteException e) {
                    Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                }
            }
        }
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceDisconnected() {
        this.mService = null;
    }

    private IBluetoothHapClient getService() {
        return this.mService;
    }

    @Override // android.bluetooth.BluetoothProfile
    public BluetoothAdapter getAdapter() {
        return this.mAdapter;
    }

    @SystemApi
    public void registerCallback(Executor executor, Callback callback) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                if (!isEnabled()) {
                    this.mCallbackExecutorMap.put(callback, executor);
                    return;
                }
                try {
                    IBluetoothHapClient service = getService();
                    if (service != null) {
                        service.registerCallback(this.mCallback, this.mAttributionSource);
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
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.remove(callback) == null) {
                throw new IllegalArgumentException("This callback has not been registered");
            }
        }
        if (this.mCallbackExecutorMap.isEmpty()) {
            try {
                IBluetoothHapClient service = getService();
                if (service != null) {
                    service.unregisterCallback(this.mCallback, this.mAttributionSource);
                }
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public boolean setConnectionPolicy(BluetoothDevice device, int connectionPolicy) {
        Objects.requireNonNull(device, "BluetoothDevice cannot be null");
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return false;
        }
        if (!this.mAdapter.isEnabled() || !isValidDevice(device)) {
            return false;
        }
        if (connectionPolicy == 0 || connectionPolicy == 100) {
            try {
                return service.setConnectionPolicy(device, connectionPolicy, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return false;
    }

    @SystemApi
    public int getConnectionPolicy(BluetoothDevice device) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return 0;
        }
        if (this.mAdapter.isEnabled() && isValidDevice(device)) {
            try {
                return service.getConnectionPolicy(device, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return 0;
    }

    @Override // android.bluetooth.BluetoothProfile
    @SystemApi
    public List<BluetoothDevice> getConnectedDevices() {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled()) {
            try {
                return Attributable.setAttributionSource(service.getConnectedDevices(this.mAttributionSource), this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return Collections.emptyList();
    }

    @Override // android.bluetooth.BluetoothProfile
    @SystemApi
    public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled()) {
            try {
                return Attributable.setAttributionSource(service.getDevicesMatchingConnectionStates(states, this.mAttributionSource), this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return Collections.emptyList();
    }

    @Override // android.bluetooth.BluetoothProfile
    @SystemApi
    public int getConnectionState(BluetoothDevice device) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return 0;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getConnectionState(device, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return 0;
    }

    @SystemApi
    public int getHapGroup(BluetoothDevice device) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return -1;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getHapGroup(device, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return -1;
    }

    @SystemApi
    public int getActivePresetIndex(BluetoothDevice device) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return 0;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getActivePresetIndex(device, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return 0;
    }

    @SystemApi
    public BluetoothHapPresetInfo getActivePresetInfo(BluetoothDevice device) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return null;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getActivePresetInfo(device, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return null;
    }

    @SystemApi
    public void selectPreset(BluetoothDevice device, int presetIndex) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled() && isValidDevice(device)) {
            try {
                service.selectPreset(device, presetIndex, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void selectPresetForGroup(int groupId, int presetIndex) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled()) {
            try {
                service.selectPresetForGroup(groupId, presetIndex, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void switchToNextPreset(BluetoothDevice device) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled() && isValidDevice(device)) {
            try {
                service.switchToNextPreset(device, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void switchToNextPresetForGroup(int groupId) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled()) {
            try {
                service.switchToNextPresetForGroup(groupId, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void switchToPreviousPreset(BluetoothDevice device) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled() && isValidDevice(device)) {
            try {
                service.switchToPreviousPreset(device, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void switchToPreviousPresetForGroup(int groupId) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled()) {
            try {
                service.switchToPreviousPresetForGroup(groupId, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public BluetoothHapPresetInfo getPresetInfo(BluetoothDevice device, int presetIndex) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return null;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getPresetInfo(device, presetIndex, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return null;
    }

    @SystemApi
    public List<BluetoothHapPresetInfo> getAllPresetInfo(BluetoothDevice device) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getAllPresetInfo(device, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return Collections.emptyList();
    }

    public int getFeatures(BluetoothDevice device) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            return 0;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getFeatures(device, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
        return 0;
    }

    @SystemApi
    public int getHearingAidType(BluetoothDevice device) {
        return getFeatures(device) & 3;
    }

    @SystemApi
    public boolean supportsSynchronizedPresets(BluetoothDevice device) {
        return (getFeatures(device) & 4) == 4;
    }

    @SystemApi
    public boolean supportsIndependentPresets(BluetoothDevice device) {
        return (getFeatures(device) & 8) == 8;
    }

    @SystemApi
    public boolean supportsDynamicPresets(BluetoothDevice device) {
        return (getFeatures(device) & 16) == 16;
    }

    @SystemApi
    public boolean supportsWritablePresets(BluetoothDevice device) {
        return (getFeatures(device) & 32) == 32;
    }

    @SystemApi
    public void setPresetName(BluetoothDevice device, int presetIndex, String name) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled() && isValidDevice(device)) {
            try {
                service.setPresetName(device, presetIndex, name, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    @SystemApi
    public void setPresetNameForGroup(int groupId, int presetIndex, String name) {
        IBluetoothHapClient service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
        } else if (isEnabled()) {
            try {
                service.setPresetNameForGroup(groupId, presetIndex, name, this.mAttributionSource);
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    private boolean isEnabled() {
        return this.mAdapter.getState() == 12;
    }

    private boolean isValidDevice(BluetoothDevice device) {
        return device != null && BluetoothAdapter.checkBluetoothAddress(device.getAddress());
    }

    private static void log(String msg) {
        Log.d(TAG, msg);
    }
}
