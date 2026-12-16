package android.bluetooth;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothLeAudio;
import android.bluetooth.IBluetoothLeAudio;
import android.bluetooth.IBluetoothLeAudioCallback;
import android.content.AttributionSource;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.CloseGuard;
import android.util.Log;
import com.android.bluetooth.flags.Flags;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothLeAudio implements BluetoothProfile, AutoCloseable {

    @SystemApi
    public static final String ACTION_LE_AUDIO_ACTIVE_DEVICE_CHANGED = "android.bluetooth.action.LE_AUDIO_ACTIVE_DEVICE_CHANGED";
    public static final String ACTION_LE_AUDIO_CONNECTION_STATE_CHANGED = "android.bluetooth.action.LE_AUDIO_CONNECTION_STATE_CHANGED";

    @SystemApi
    public static final int AUDIO_LOCATION_BACK_CENTER = 256;

    @SystemApi
    public static final int AUDIO_LOCATION_BACK_LEFT = 16;

    @SystemApi
    public static final int AUDIO_LOCATION_BACK_RIGHT = 32;

    @SystemApi
    public static final int AUDIO_LOCATION_BOTTOM_FRONT_CENTER = 2097152;

    @SystemApi
    public static final int AUDIO_LOCATION_BOTTOM_FRONT_LEFT = 4194304;

    @SystemApi
    public static final int AUDIO_LOCATION_BOTTOM_FRONT_RIGHT = 8388608;

    @SystemApi
    public static final int AUDIO_LOCATION_FRONT_CENTER = 4;

    @SystemApi
    public static final int AUDIO_LOCATION_FRONT_LEFT = 1;

    @SystemApi
    public static final int AUDIO_LOCATION_FRONT_LEFT_OF_CENTER = 64;

    @SystemApi
    public static final int AUDIO_LOCATION_FRONT_LEFT_WIDE = 16777216;

    @SystemApi
    public static final int AUDIO_LOCATION_FRONT_RIGHT = 2;

    @SystemApi
    public static final int AUDIO_LOCATION_FRONT_RIGHT_OF_CENTER = 128;

    @SystemApi
    public static final int AUDIO_LOCATION_FRONT_RIGHT_WIDE = 33554432;

    @SystemApi
    public static final int AUDIO_LOCATION_INVALID = 0;

    @SystemApi
    public static final int AUDIO_LOCATION_LEFT_SURROUND = 67108864;

    @SystemApi
    public static final int AUDIO_LOCATION_LOW_FREQ_EFFECTS_ONE = 8;

    @SystemApi
    public static final int AUDIO_LOCATION_LOW_FREQ_EFFECTS_TWO = 512;

    @SystemApi
    public static final int AUDIO_LOCATION_RIGHT_SURROUND = 134217728;

    @SystemApi
    public static final int AUDIO_LOCATION_SIDE_LEFT = 1024;

    @SystemApi
    public static final int AUDIO_LOCATION_SIDE_RIGHT = 2048;

    @SystemApi
    public static final int AUDIO_LOCATION_TOP_BACK_CENTER = 1048576;

    @SystemApi
    public static final int AUDIO_LOCATION_TOP_BACK_LEFT = 65536;

    @SystemApi
    public static final int AUDIO_LOCATION_TOP_BACK_RIGHT = 131072;

    @SystemApi
    public static final int AUDIO_LOCATION_TOP_CENTER = 32768;

    @SystemApi
    public static final int AUDIO_LOCATION_TOP_FRONT_CENTER = 16384;

    @SystemApi
    public static final int AUDIO_LOCATION_TOP_FRONT_LEFT = 4096;

    @SystemApi
    public static final int AUDIO_LOCATION_TOP_FRONT_RIGHT = 8192;

    @SystemApi
    public static final int AUDIO_LOCATION_TOP_SIDE_LEFT = 262144;

    @SystemApi
    public static final int AUDIO_LOCATION_TOP_SIDE_RIGHT = 524288;
    public static final int CONTEXTS_ALL = 4095;
    public static final int CONTEXT_TYPE_ALERTS = 1024;
    public static final int CONTEXT_TYPE_CONVERSATIONAL = 2;
    public static final int CONTEXT_TYPE_EMERGENCY_ALARM = 2048;
    public static final int CONTEXT_TYPE_GAME = 8;
    public static final int CONTEXT_TYPE_INSTRUCTIONAL = 16;
    public static final int CONTEXT_TYPE_INVALID = 0;
    public static final int CONTEXT_TYPE_LIVE = 64;
    public static final int CONTEXT_TYPE_MEDIA = 4;
    public static final int CONTEXT_TYPE_NOTIFICATIONS = 256;
    public static final int CONTEXT_TYPE_RINGTONE = 512;
    public static final int CONTEXT_TYPE_SOUND_EFFECTS = 128;
    public static final int CONTEXT_TYPE_UNSPECIFIED = 1;
    public static final int CONTEXT_TYPE_VOICE_ASSISTANTS = 32;
    public static final String EXTRA_LE_AUDIO_AVAILABLE_CONTEXTS = "android.bluetooth.extra.LE_AUDIO_AVAILABLE_CONTEXTS";
    public static final String EXTRA_LE_AUDIO_DIRECTION = "android.bluetooth.extra.LE_AUDIO_DIRECTION";

    @SystemApi
    public static final String EXTRA_LE_AUDIO_GROUP_ID = "android.bluetooth.extra.LE_AUDIO_GROUP_ID";
    public static final String EXTRA_LE_AUDIO_SINK_LOCATION = "android.bluetooth.extra.LE_AUDIO_SINK_LOCATION";
    public static final String EXTRA_LE_AUDIO_SOURCE_LOCATION = "android.bluetooth.extra.LE_AUDIO_SOURCE_LOCATION";
    public static final int GROUP_ID_INVALID = -1;
    public static final int GROUP_STATUS_ACTIVE = 1;
    public static final int GROUP_STATUS_INACTIVE = 0;

    @SystemApi
    public static final int GROUP_STREAM_STATUS_IDLE = 0;

    @SystemApi
    public static final int GROUP_STREAM_STATUS_STREAMING = 1;
    private static final boolean VDBG = false;
    private final BluetoothAdapter mAdapter;
    private final AttributionSource mAttributionSource;
    private static final String TAG = "BluetoothLeAudio";
    private static final boolean DBG = Log.isLoggable(TAG, 3);
    private final Map<Callback, Executor> mCallbackExecutorMap = new HashMap();
    private final IBluetoothLeAudioCallback mCallback = new AnonymousClass1();
    private IBluetoothLeAudio mService = null;
    private CloseGuard mCloseGuard = new CloseGuard();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface AudioLocation {
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface Callback {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface GroupStatus {
        }

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface GroupStreamStatus {
        }

        @SystemApi
        void onCodecConfigChanged(int i, BluetoothLeAudioCodecStatus bluetoothLeAudioCodecStatus);

        @SystemApi
        void onGroupNodeAdded(BluetoothDevice bluetoothDevice, int i);

        @SystemApi
        void onGroupNodeRemoved(BluetoothDevice bluetoothDevice, int i);

        @SystemApi
        void onGroupStatusChanged(int i, int i2);

        @SystemApi
        default void onGroupStreamStatusChanged(int groupId, int groupStreamStatus) {
            if (BluetoothLeAudio.DBG) {
                Log.d(BluetoothLeAudio.TAG, " onGroupStreamStatusChanged is not implemented.");
            }
        }
    }

    /* renamed from: android.bluetooth.BluetoothLeAudio$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    class AnonymousClass1 extends IBluetoothLeAudioCallback.Stub {
        AnonymousClass1() {
        }

        @Override // android.bluetooth.IBluetoothLeAudioCallback
        public void onCodecConfigChanged(final int groupId, final BluetoothLeAudioCodecStatus status) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeAudio.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeAudio$1$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeAudio.Callback.this.onCodecConfigChanged(groupId, status);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeAudioCallback
        public void onGroupNodeAdded(final BluetoothDevice device, final int groupId) {
            Attributable.setAttributionSource(device, BluetoothLeAudio.this.mAttributionSource);
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeAudio.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeAudio$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeAudio.Callback.this.onGroupNodeAdded(device, groupId);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeAudioCallback
        public void onGroupNodeRemoved(final BluetoothDevice device, final int groupId) {
            Attributable.setAttributionSource(device, BluetoothLeAudio.this.mAttributionSource);
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeAudio.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeAudio$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeAudio.Callback.this.onGroupNodeRemoved(device, groupId);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeAudioCallback
        public void onGroupStatusChanged(final int groupId, final int groupStatus) {
            for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeAudio.this.mCallbackExecutorMap.entrySet()) {
                final Callback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeAudio$1$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothLeAudio.Callback.this.onGroupStatusChanged(groupId, groupStatus);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothLeAudioCallback
        public void onGroupStreamStatusChanged(final int groupId, final int groupStreamStatus) {
            if (Flags.leaudioCallbackOnGroupStreamStatus()) {
                for (Map.Entry<Callback, Executor> callbackExecutorEntry : BluetoothLeAudio.this.mCallbackExecutorMap.entrySet()) {
                    final Callback callback = callbackExecutorEntry.getKey();
                    Executor executor = callbackExecutorEntry.getValue();
                    executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothLeAudio$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            BluetoothLeAudio.Callback.this.onGroupStreamStatusChanged(groupId, groupStreamStatus);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothLeAudio(Context context, BluetoothAdapter adapter) {
        this.mAdapter = adapter;
        this.mAttributionSource = adapter.getAttributionSource();
        this.mCloseGuard.open("close");
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mAdapter.closeProfileProxy(this);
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
                    this.mService.registerCallback(this.mCallback, this.mAttributionSource);
                } catch (RemoteException e) {
                    Log.e(TAG, "Failed to register callback", e);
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

    protected void finalize() {
        if (this.mCloseGuard != null) {
            this.mCloseGuard.warnIfOpen();
        }
        close();
    }

    public boolean connect(BluetoothDevice device) {
        if (DBG) {
            log("connect(" + device + ")");
        }
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return false;
            }
            return false;
        }
        if (this.mAdapter.isEnabled() && isValidDevice(device)) {
            try {
                return service.connect(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean disconnect(BluetoothDevice device) {
        if (DBG) {
            log("disconnect(" + device + ")");
        }
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return false;
            }
            return false;
        }
        if (this.mAdapter.isEnabled() && isValidDevice(device)) {
            try {
                return service.disconnect(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public BluetoothDevice getConnectedGroupLeadDevice(int groupId) {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return null;
            }
            return null;
        }
        if (this.mAdapter.isEnabled()) {
            try {
                return (BluetoothDevice) Attributable.setAttributionSource(service.getConnectedGroupLeadDevice(groupId, this.mAttributionSource), this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return null;
            }
        }
        return null;
    }

    @Override // android.bluetooth.BluetoothProfile
    public List<BluetoothDevice> getConnectedDevices() {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
            }
        } else if (this.mAdapter.isEnabled()) {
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
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
            }
        } else if (this.mAdapter.isEnabled()) {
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
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return 0;
            }
            return 0;
        }
        if (this.mAdapter.isEnabled() && isValidDevice(device)) {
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
        if (DBG) {
            log("registerCallback");
        }
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.isEmpty()) {
                if (!this.mAdapter.isEnabled()) {
                    this.mCallbackExecutorMap.put(callback, executor);
                    return;
                }
                try {
                    IBluetoothLeAudio service = getService();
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
        if (DBG) {
            log("unregisterCallback");
        }
        synchronized (this.mCallbackExecutorMap) {
            if (this.mCallbackExecutorMap.remove(callback) == null) {
                throw new IllegalArgumentException("This callback has not been registered");
            }
        }
        if (this.mCallbackExecutorMap.isEmpty()) {
            try {
                IBluetoothLeAudio service = getService();
                if (service != null) {
                    service.unregisterCallback(this.mCallback, this.mAttributionSource);
                }
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    public boolean setActiveDevice(BluetoothDevice device) {
        if (DBG) {
            log("setActiveDevice(" + device + ")");
        }
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return false;
            }
            return false;
        }
        if (!this.mAdapter.isEnabled()) {
            return false;
        }
        if (device == null || isValidDevice(device)) {
            try {
                return service.setActiveDevice(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public List<BluetoothDevice> getActiveDevices() {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
            }
        } else if (this.mAdapter.isEnabled()) {
            try {
                return Attributable.setAttributionSource(service.getActiveDevices(this.mAttributionSource), this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return Collections.emptyList();
    }

    public int getGroupId(BluetoothDevice device) {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return -1;
            }
            return -1;
        }
        if (this.mAdapter.isEnabled()) {
            try {
                return service.getGroupId(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return -1;
            }
        }
        return -1;
    }

    @SystemApi
    public void setVolume(int volume) {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return;
            }
            return;
        }
        if (this.mAdapter.isEnabled()) {
            try {
                service.setVolume(volume, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    public boolean groupAddNode(int groupId, BluetoothDevice device) {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return false;
            }
            return false;
        }
        if (this.mAdapter.isEnabled()) {
            try {
                return service.groupAddNode(groupId, device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean groupRemoveNode(int groupId, BluetoothDevice device) {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return false;
            }
            return false;
        }
        if (this.mAdapter.isEnabled()) {
            try {
                return service.groupRemoveNode(groupId, device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    @SystemApi
    public int getAudioLocation(BluetoothDevice device) {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return 0;
            }
            return 0;
        }
        if (this.mAdapter.isEnabled() && isValidDevice(device)) {
            try {
                return service.getAudioLocation(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        return 0;
    }

    @SystemApi
    public boolean isInbandRingtoneEnabled(int groupId) {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return false;
            }
            return false;
        }
        if (this.mAdapter.isEnabled()) {
            try {
                return service.isInbandRingtoneEnabled(this.mAttributionSource, groupId);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                throw e.rethrowAsRuntimeException();
            }
        }
        return false;
    }

    @SystemApi
    public boolean setConnectionPolicy(BluetoothDevice device, int connectionPolicy) {
        if (DBG) {
            log("setConnectionPolicy(" + device + ", " + connectionPolicy + ")");
        }
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return false;
            }
            return false;
        }
        if (!this.mAdapter.isEnabled() || !isValidDevice(device)) {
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
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return 0;
            }
            return 0;
        }
        if (this.mAdapter.isEnabled() && isValidDevice(device)) {
            try {
                return service.getConnectionPolicy(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        return 0;
    }

    public static String stateToString(int state) {
        switch (state) {
            case 0:
                return "disconnected";
            case 1:
                return "connecting";
            case 2:
                return "connected";
            case 3:
                return "disconnecting";
            default:
                return "<unknown state " + state + ">";
        }
    }

    private boolean isValidDevice(BluetoothDevice device) {
        return device != null && BluetoothAdapter.checkBluetoothAddress(device.getAddress());
    }

    private static void log(String msg) {
        Log.d(TAG, msg);
    }

    @SystemApi
    public BluetoothLeAudioCodecStatus getCodecStatus(int groupId) {
        if (DBG) {
            Log.d(TAG, "getCodecStatus(" + groupId + ")");
        }
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return null;
            }
            return null;
        }
        if (this.mAdapter.isEnabled()) {
            try {
                return service.getCodecStatus(groupId, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                throw e.rethrowAsRuntimeException();
            }
        }
        return null;
    }

    @SystemApi
    public void setCodecConfigPreference(int groupId, BluetoothLeAudioCodecConfig inputCodecConfig, BluetoothLeAudioCodecConfig outputCodecConfig) {
        if (DBG) {
            Log.d(TAG, "setCodecConfigPreference(" + groupId + ")");
        }
        Objects.requireNonNull(inputCodecConfig, " inputCodecConfig shall not be null");
        Objects.requireNonNull(outputCodecConfig, " outputCodecConfig shall not be null");
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
            }
            throw new IllegalStateException("Service is unavailable");
        }
        if (this.mAdapter.isEnabled()) {
            try {
                service.setCodecConfigPreference(groupId, inputCodecConfig, outputCodecConfig, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                throw e.rethrowAsRuntimeException();
            }
        }
    }

    public void pauseBroadcastAndActiveUnicast() {
        IBluetoothLeAudio service = getService();
        Log.d(TAG, "pauseBroadcastAndActiveUnicast");
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
            }
            throw new IllegalStateException("Service is unavailable");
        }
        if (this.mAdapter.isEnabled()) {
            IBluetoothLeAudioSocExt bluetoothLeAudioExt = (IBluetoothLeAudioSocExt) ExtLoader.type(IBluetoothLeAudioSocExt.class).base(this).create();
            bluetoothLeAudioExt.pauseBroadcastAndActiveUnicast(service, this.mAttributionSource);
        }
    }

    public void inactiveUnicastProfile() {
        IBluetoothLeAudio service = getService();
        Log.d(TAG, "inactiveUnicastProfile");
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
            }
            throw new IllegalStateException("Service is unavailable");
        }
        if (this.mAdapter.isEnabled()) {
            IBluetoothLeAudioSocExt bluetoothLeAudioExt = (IBluetoothLeAudioSocExt) ExtLoader.type(IBluetoothLeAudioSocExt.class).base(this).create();
            bluetoothLeAudioExt.inactiveUnicastProfile(service, this.mAttributionSource);
        }
    }

    public boolean isBroadcastEnable() {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
            }
            throw new IllegalStateException("Service is unavailable");
        }
        if (this.mAdapter.isEnabled()) {
            IBluetoothLeAudioSocExt bluetoothLeAudioExt = (IBluetoothLeAudioSocExt) ExtLoader.type(IBluetoothLeAudioSocExt.class).base(this).create();
            return bluetoothLeAudioExt.isBroadcastEnable(service, this.mAttributionSource);
        }
        return false;
    }

    public boolean isPreventUnicastProfile() {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
            }
            throw new IllegalStateException("Service is unavailable");
        }
        if (this.mAdapter.isEnabled()) {
            IBluetoothLeAudioSocExt bluetoothLeAudioExt = (IBluetoothLeAudioSocExt) ExtLoader.type(IBluetoothLeAudioSocExt.class).base(this).create();
            return bluetoothLeAudioExt.isPreventUnicastProfile(service, this.mAttributionSource);
        }
        return false;
    }

    public void setCallState(boolean isCalling) {
        if (DBG) {
            Log.d(TAG, "setCallState(" + isCalling + ")");
        }
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
            }
            throw new IllegalStateException("Service is unavailable");
        }
        if (this.mAdapter.isEnabled()) {
            IBluetoothLeAudioSocExt bluetoothLeAudioExt = (IBluetoothLeAudioSocExt) ExtLoader.type(IBluetoothLeAudioSocExt.class).base(this).create();
            bluetoothLeAudioExt.setCallState(service, this.mAttributionSource, isCalling);
        }
    }

    public void notifyBluetoothCallState(boolean isCalling) {
        Log.d(TAG, "isCalling: " + isCalling);
        if (!this.mAdapter.isEnabled()) {
            Log.e(TAG, "Blutooth state is not on,return");
            return;
        }
        if (isCalling) {
            if (isPreventUnicastProfile()) {
                pauseBroadcastAndActiveUnicast();
            }
        } else if (isBroadcastEnable()) {
            inactiveUnicastProfile();
        }
        Log.d(TAG, "Notify le audio  call state ");
        setCallState(isCalling);
    }

    public boolean isFallbackDeviceUsable() {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return false;
            }
            return false;
        }
        IBluetoothLeAudioSocExt bluetoothLeAudioExt = (IBluetoothLeAudioSocExt) ExtLoader.type(IBluetoothLeAudioSocExt.class).base(this).create();
        return bluetoothLeAudioExt.isFallbackDeviceUsable(service, this.mAttributionSource);
    }

    public int getAudioLocationOfSrc(BluetoothDevice device) {
        IBluetoothLeAudio service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            if (DBG) {
                log(Log.getStackTraceString(new Throwable()));
                return 0;
            }
            return 0;
        }
        if (this.mAdapter.isEnabled() && isValidDevice(device)) {
            IBluetoothLeAudioSocExt bluetoothLeAudioExt = (IBluetoothLeAudioSocExt) ExtLoader.type(IBluetoothLeAudioSocExt.class).base(this).create();
            return bluetoothLeAudioExt.getAudioLocationOfSrc(device, service, this.mAttributionSource);
        }
        return 0;
    }
}
