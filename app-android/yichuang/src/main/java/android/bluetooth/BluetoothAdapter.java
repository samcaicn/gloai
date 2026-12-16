package android.bluetooth;

import android.Manifest;
import android.annotation.SystemApi;
import android.app.ActivityThread;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.IBluetooth;
import android.bluetooth.IBluetoothActivityEnergyInfoListener;
import android.bluetooth.IBluetoothConnectionCallback;
import android.bluetooth.IBluetoothGatt;
import android.bluetooth.IBluetoothManager;
import android.bluetooth.IBluetoothManagerCallback;
import android.bluetooth.IBluetoothMetadataListener;
import android.bluetooth.IBluetoothOobDataCallback;
import android.bluetooth.IBluetoothPreferredAudioProfilesCallback;
import android.bluetooth.IBluetoothQualityReportReadyCallback;
import android.bluetooth.IBluetoothScan;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.DistanceMeasurementManager;
import android.bluetooth.le.PeriodicAdvertisingManager;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.AttributionSource;
import android.content.Context;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.os.Binder;
import android.os.BluetoothServiceManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IpcDataCache;
import android.os.Looper;
import android.os.ParcelUuid;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.sysprop.BluetoothProperties;
import android.util.Log;
import android.util.Pair;
import com.android.bluetooth.flags.Flags;
import com.android.modules.expresslog.Counter;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothAdapter {

    @SystemApi
    public static final String ACTION_AUTO_ON_STATE_CHANGED = "android.bluetooth.action.AUTO_ON_STATE_CHANGED";
    public static final String ACTION_BLE_ACL_CONNECTED = "android.bluetooth.adapter.action.BLE_ACL_CONNECTED";
    public static final String ACTION_BLE_ACL_DISCONNECTED = "android.bluetooth.adapter.action.BLE_ACL_DISCONNECTED";

    @SystemApi
    public static final String ACTION_BLE_STATE_CHANGED = "android.bluetooth.adapter.action.BLE_STATE_CHANGED";
    public static final String ACTION_BLUETOOTH_ADDRESS_CHANGED = "android.bluetooth.adapter.action.BLUETOOTH_ADDRESS_CHANGED";
    public static final String ACTION_CONNECTION_STATE_CHANGED = "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED";
    public static final String ACTION_DISCOVERY_FINISHED = "android.bluetooth.adapter.action.DISCOVERY_FINISHED";
    public static final String ACTION_DISCOVERY_STARTED = "android.bluetooth.adapter.action.DISCOVERY_STARTED";
    public static final String ACTION_LOCAL_NAME_CHANGED = "android.bluetooth.adapter.action.LOCAL_NAME_CHANGED";

    @SystemApi
    public static final String ACTION_REQUEST_BLE_SCAN_ALWAYS_AVAILABLE = "android.bluetooth.adapter.action.REQUEST_BLE_SCAN_ALWAYS_AVAILABLE";

    @SystemApi
    public static final String ACTION_REQUEST_DISABLE = "android.bluetooth.adapter.action.REQUEST_DISABLE";
    public static final String ACTION_REQUEST_DISCOVERABLE = "android.bluetooth.adapter.action.REQUEST_DISCOVERABLE";
    public static final String ACTION_REQUEST_ENABLE = "android.bluetooth.adapter.action.REQUEST_ENABLE";
    public static final String ACTION_SCAN_MODE_CHANGED = "android.bluetooth.adapter.action.SCAN_MODE_CHANGED";
    public static final String ACTION_STATE_CHANGED = "android.bluetooth.adapter.action.STATE_CHANGED";

    @SystemApi
    public static final int ACTIVE_DEVICE_ALL = 2;

    @SystemApi
    public static final int ACTIVE_DEVICE_AUDIO = 0;

    @SystemApi
    public static final int ACTIVE_DEVICE_PHONE_CALL = 1;
    private static final int ADDRESS_LENGTH = 17;

    @SystemApi
    public static final String AUDIO_MODE_DUPLEX = "audio_mode_duplex";

    @SystemApi
    public static final String AUDIO_MODE_OUTPUT_ONLY = "audio_mode_output_only";

    @SystemApi
    public static final int AUTO_ON_STATE_DISABLED = 1;

    @SystemApi
    public static final int AUTO_ON_STATE_ENABLED = 2;
    public static final String BLUETOOTH_MANAGER_SERVICE = "bluetooth_manager";

    @SystemApi
    public static final int BT_SNOOP_LOG_MODE_DISABLED = 0;

    @SystemApi
    public static final int BT_SNOOP_LOG_MODE_FILTERED = 1;

    @SystemApi
    public static final int BT_SNOOP_LOG_MODE_FULL = 2;
    private static final boolean DBG = true;
    public static final String DEFAULT_MAC_ADDRESS = "02:00:00:00:00:00";
    private static final String DESCRIPTOR = "android.bluetooth.BluetoothAdapter";
    public static final int ERROR = Integer.MIN_VALUE;

    @SystemApi
    public static final String EXTRA_AUTO_ON_STATE = "android.bluetooth.extra.AUTO_ON_STATE";
    public static final String EXTRA_BLUETOOTH_ADDRESS = "android.bluetooth.adapter.extra.BLUETOOTH_ADDRESS";
    public static final String EXTRA_CONNECTION_STATE = "android.bluetooth.adapter.extra.CONNECTION_STATE";
    public static final String EXTRA_DISCOVERABLE_DURATION = "android.bluetooth.adapter.extra.DISCOVERABLE_DURATION";
    public static final String EXTRA_LOCAL_NAME = "android.bluetooth.adapter.extra.LOCAL_NAME";
    public static final String EXTRA_PREVIOUS_CONNECTION_STATE = "android.bluetooth.adapter.extra.PREVIOUS_CONNECTION_STATE";
    public static final String EXTRA_PREVIOUS_SCAN_MODE = "android.bluetooth.adapter.extra.PREVIOUS_SCAN_MODE";
    public static final String EXTRA_PREVIOUS_STATE = "android.bluetooth.adapter.extra.PREVIOUS_STATE";

    @SystemApi
    public static final String EXTRA_RFCOMM_LISTENER_ID = "android.bluetooth.adapter.extra.RFCOMM_LISTENER_ID";
    public static final String EXTRA_SCAN_MODE = "android.bluetooth.adapter.extra.SCAN_MODE";
    public static final String EXTRA_STATE = "android.bluetooth.adapter.extra.STATE";
    private static final String GMS_PACKAGENAME = "com.google.android.gms";
    private static final String PROPERTY_DIS_GMS_ENABLE_BLE = "persist.sys.oplus.disable_gms_enableble";
    public static final int SCAN_MODE_CONNECTABLE = 21;
    public static final int SCAN_MODE_CONNECTABLE_DISCOVERABLE = 23;
    public static final int SCAN_MODE_NONE = 20;
    public static final int SOCKET_CHANNEL_AUTO_STATIC_NO_SDP = -2;

    @SystemApi
    public static final int STATE_BLE_ON = 15;
    public static final int STATE_BLE_TURNING_OFF = 16;
    public static final int STATE_BLE_TURNING_ON = 14;
    public static final int STATE_CONNECTED = 2;
    public static final int STATE_CONNECTING = 1;
    public static final int STATE_DISCONNECTED = 0;
    public static final int STATE_DISCONNECTING = 3;
    public static final int STATE_OFF = 10;
    public static final int STATE_ON = 12;
    public static final int STATE_TURNING_OFF = 13;
    public static final int STATE_TURNING_ON = 11;
    private static final String TAG = "BluetoothAdapter";
    private static BluetoothAdapter sAdapter;
    private static IBluetooth sService;
    private static boolean sServiceRegistered;
    private final AttributionSource mAttributionSource;
    private BluetoothLeAdvertiser mBluetoothLeAdvertiser;
    private BluetoothLeScanner mBluetoothLeScanner;
    private DistanceMeasurementManager mDistanceMeasurementManager;
    private final IBluetoothManager mManagerService;
    private PeriodicAdvertisingManager mPeriodicAdvertisingManager;
    private IBluetooth mService;
    private static final boolean VDBG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    public static final Map<Integer, BiFunction<Context, BluetoothAdapter, BluetoothProfile>> PROFILE_CONSTRUCTORS = Map.ofEntries(Map.entry(1, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda3
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothHeadset((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(2, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda14
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothA2dp((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(11, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda16
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothA2dpSink((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(12, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda17
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothAvrcpController((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(4, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda18
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothHidHost((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(5, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda19
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothPan((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(6, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda20
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothPbap((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(9, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda21
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothMap((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(16, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda22
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothHeadsetClient((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(10, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda23
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothSap((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(17, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda4
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothPbapClient((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(18, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda5
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothMapClient((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(19, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda6
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothHidDevice((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(28, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda7
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothHapClient((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(21, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda8
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothHearingAid((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(22, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda9
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothLeAudio((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(26, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda10
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothLeBroadcast((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(23, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda11
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothVolumeControl((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(25, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda12
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothCsipSetCoordinator((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(27, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda13
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new com.soc.bt.BluetoothLeCallControl((Context) obj, (BluetoothAdapter) obj2);
        }
    }), Map.entry(29, new BiFunction() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda15
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return new BluetoothLeBroadcastAssistant((Context) obj, (BluetoothAdapter) obj2);
        }
    }));
    private static final Object sServiceLock = new Object();
    private static final IpcDataCache.QueryHandler<IBluetooth, Integer> sBluetoothGetStateQuery = new IpcDataCache.QueryHandler<IBluetooth, Integer>() { // from class: android.bluetooth.BluetoothAdapter.2
        public Integer apply(IBluetooth serviceQuery) {
            try {
                return Integer.valueOf(serviceQuery.getState());
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    };
    private static final String GET_STATE_API = "BluetoothAdapter_getState";
    private static final IpcDataCache<IBluetooth, Integer> sBluetoothGetStateCache = new BluetoothCache(GET_STATE_API, sBluetoothGetStateQuery);
    private static final IpcDataCache.QueryHandler<IBluetooth, Boolean> sBluetoothFilteringQuery = new IpcDataCache.QueryHandler<IBluetooth, Boolean>() { // from class: android.bluetooth.BluetoothAdapter.3
        public Boolean apply(IBluetooth serviceQuery) {
            try {
                return Boolean.valueOf(serviceQuery.isOffloadedFilteringSupported());
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    };
    private static final String FILTERING_API = "BluetoothAdapter_isOffloadedFilteringSupported";
    private static final IpcDataCache<IBluetooth, Boolean> sBluetoothFilteringCache = new BluetoothCache(FILTERING_API, sBluetoothFilteringQuery);
    private static final IpcDataCache.QueryHandler<IBluetooth, Integer> sBluetoothGetAdapterConnectionStateQuery = new IpcDataCache.QueryHandler<IBluetooth, Integer>() { // from class: android.bluetooth.BluetoothAdapter.4
        public Integer apply(IBluetooth serviceQuery) {
            try {
                return Integer.valueOf(serviceQuery.getAdapterConnectionState());
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    };
    private static final String GET_CONNECTION_API = "BluetoothAdapter_getConnectionState";
    private static final IpcDataCache<IBluetooth, Integer> sBluetoothGetAdapterConnectionStateCache = new BluetoothCache(GET_CONNECTION_API, sBluetoothGetAdapterConnectionStateQuery);
    private static final IpcDataCache.QueryHandler<Pair<IBluetooth, Pair<AttributionSource, Integer>>, Integer> sBluetoothProfileQuery = new IpcDataCache.QueryHandler<Pair<IBluetooth, Pair<AttributionSource, Integer>>, Integer>() { // from class: android.bluetooth.BluetoothAdapter.5
        public Integer apply(Pair<IBluetooth, Pair<AttributionSource, Integer>> pairQuery) {
            IBluetooth service = (IBluetooth) pairQuery.first;
            AttributionSource source = (AttributionSource) ((Pair) pairQuery.second).first;
            Integer profile = (Integer) ((Pair) pairQuery.second).second;
            try {
                return Integer.valueOf(service.getProfileConnectionState(profile.intValue(), source));
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        }
    };
    private static final String PROFILE_API = "BluetoothAdapter_getProfileConnectionState";
    private static final IpcDataCache<Pair<IBluetooth, Pair<AttributionSource, Integer>>, Integer> sGetProfileConnectionStateCache = new BluetoothCache(PROFILE_API, sBluetoothProfileQuery);
    private static final IBluetoothManagerCallback sManagerCallback = new IBluetoothManagerCallback.Stub() { // from class: android.bluetooth.BluetoothAdapter.6
        @Override // android.bluetooth.IBluetoothManagerCallback
        public void onBluetoothServiceUp(IBinder bluetoothService) {
            Log.d(BluetoothAdapter.TAG, "onBluetoothServiceUp: " + bluetoothService);
            synchronized (BluetoothAdapter.sServiceLock) {
                BluetoothAdapter.sService = IBluetooth.Stub.asInterface(bluetoothService);
                for (IBluetoothManagerCallback cb : BluetoothAdapter.sProxyServiceStateCallbacks.keySet()) {
                    if (cb != null) {
                        try {
                            cb.onBluetoothServiceUp(bluetoothService);
                        } catch (Exception e) {
                            Log.e(BluetoothAdapter.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                        }
                    } else {
                        Log.d(BluetoothAdapter.TAG, "onBluetoothServiceUp: cb is null!");
                    }
                }
            }
        }

        @Override // android.bluetooth.IBluetoothManagerCallback
        public void onBluetoothServiceDown() {
            Log.d(BluetoothAdapter.TAG, "onBluetoothServiceDown");
            synchronized (BluetoothAdapter.sServiceLock) {
                BluetoothAdapter.sService = null;
                for (IBluetoothManagerCallback cb : BluetoothAdapter.sProxyServiceStateCallbacks.keySet()) {
                    if (cb != null) {
                        try {
                            cb.onBluetoothServiceDown();
                        } catch (Exception e) {
                            Log.e(BluetoothAdapter.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                        }
                    } else {
                        Log.d(BluetoothAdapter.TAG, "onBluetoothServiceDown: cb is null!");
                    }
                }
            }
        }

        @Override // android.bluetooth.IBluetoothManagerCallback
        public void onBluetoothOn() {
            Log.d(BluetoothAdapter.TAG, "onBluetoothOn");
            synchronized (BluetoothAdapter.sServiceLock) {
                for (IBluetoothManagerCallback cb : BluetoothAdapter.sProxyServiceStateCallbacks.keySet()) {
                    if (cb != null) {
                        try {
                            cb.onBluetoothOn();
                        } catch (Exception e) {
                            Log.e(BluetoothAdapter.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                        }
                    } else {
                        Log.d(BluetoothAdapter.TAG, "onBluetoothOn: cb is null!");
                    }
                }
            }
        }

        @Override // android.bluetooth.IBluetoothManagerCallback
        public void onBluetoothOff() {
            Log.d(BluetoothAdapter.TAG, "onBluetoothOff");
            synchronized (BluetoothAdapter.sServiceLock) {
                for (IBluetoothManagerCallback cb : BluetoothAdapter.sProxyServiceStateCallbacks.keySet()) {
                    if (cb != null) {
                        try {
                            cb.onBluetoothOff();
                        } catch (Exception e) {
                            Log.e(BluetoothAdapter.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                        }
                    } else {
                        Log.d(BluetoothAdapter.TAG, "onBluetoothOff: cb is null!");
                    }
                }
            }
        }
    };
    private static final WeakHashMap<IBluetoothManagerCallback, Void> sProxyServiceStateCallbacks = new WeakHashMap<>();
    private final IBinder mToken = new Binder(DESCRIPTOR);
    private final ReentrantReadWriteLock mServiceLock = new ReentrantReadWriteLock();
    private final Object mLock = new Object();
    private final Map<LeScanCallback, ScanCallback> mLeScanClients = new HashMap();
    private final Map<BluetoothDevice, List<Pair<OnMetadataChangedListener, Executor>>> mMetadataListeners = new HashMap();
    private final Map<BluetoothConnectionCallback, Executor> mBluetoothConnectionCallbackExecutorMap = new HashMap();
    private final Map<PreferredAudioProfilesChangedCallback, Executor> mAudioProfilesChangedCallbackExecutorMap = new HashMap();
    private final Map<BluetoothQualityReportReadyCallback, Executor> mBluetoothQualityReportReadyCallbackExecutorMap = new HashMap();
    private final Map<BluetoothProfile, ProfileConnection> mProfileConnections = new ConcurrentHashMap();
    private final Handler mMainHandler = new Handler(Looper.getMainLooper());
    private final IBluetoothMetadataListener mBluetoothMetadataListener = new AnonymousClass1();
    private final IBluetoothManagerCallback mManagerCallback = new AnonymousClass7();
    private final IBluetoothConnectionCallback mBluetoothConnectionCallback = new AnonymousClass9();
    private final IBluetoothPreferredAudioProfilesCallback mPreferredAudioProfilesChangedCallback = new AnonymousClass10();
    private final IBluetoothQualityReportReadyCallback mBluetoothQualityReportReadyCallback = new AnonymousClass11();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface ActiveDeviceProfile {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface ActiveDeviceUse {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface AdapterState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface BluetoothActivityEnergyInfoCallbackError {
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface BluetoothQualityReportReadyCallback {
        @SystemApi
        void onBluetoothQualityReportReady(BluetoothDevice bluetoothDevice, BluetoothQualityReport bluetoothQualityReport, int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface BluetoothSnoopLogMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface ConnectionState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface GetOffloadedTransportDiscoveryDataScanSupportedReturnValues {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface InternalAdapterState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface LeFeatureReturnValues {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface LeScanCallback {
        void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface NotifyActiveDeviceChangeAppliedReturnValues {
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface OnBluetoothActivityEnergyInfoCallback {
        void onBluetoothActivityEnergyInfoAvailable(BluetoothActivityEnergyInfo bluetoothActivityEnergyInfo);

        void onBluetoothActivityEnergyInfoError(int i);
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface OnMetadataChangedListener {
        void onMetadataChanged(BluetoothDevice bluetoothDevice, int i, byte[] bArr);
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface OobDataCallback {
        void onError(int i);

        void onOobData(int i, OobData oobData);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface OobError {
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface PreferredAudioProfilesChangedCallback {
        @SystemApi
        void onPreferredAudioProfilesChanged(BluetoothDevice bluetoothDevice, Bundle bundle, int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface RegisterBluetoothQualityReportReadyCallbackReturnValues {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface RegisterPreferredAudioProfilesCallbackReturnValues {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface RfcommListenerResult {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface ScanMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface ScanModeStatusCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface SetPreferredAudioProfilesReturnValues {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface SetSnoopLogModeStatusCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface UnRegisterBluetoothQualityReportReadyCallbackReturnValues {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface UnRegisterPreferredAudioProfilesCallbackReturnValues {
    }

    @SystemApi
    public static String nameForState(int state) {
        switch (state) {
            case 10:
                return "OFF";
            case 11:
                return "TURNING_ON";
            case 12:
                return "ON";
            case 13:
                return "TURNING_OFF";
            case 14:
                return "BLE_TURNING_ON";
            case 15:
                return "BLE_ON";
            case 16:
                return "BLE_TURNING_OFF";
            default:
                return "?!?!? (" + state + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class ProfileConnection {
        boolean mConnected = false;
        BluetoothProfile.ServiceListener mListener;
        int mProfile;

        ProfileConnection(int profile, BluetoothProfile.ServiceListener listener) {
            this.mProfile = profile;
            this.mListener = listener;
        }

        void connect(BluetoothProfile proxy, IBinder binder) {
            Log.d(BluetoothAdapter.TAG, BluetoothProfile.getProfileName(this.mProfile) + " connected");
            this.mConnected = true;
            proxy.onServiceConnected(binder);
            this.mListener.onServiceConnected(this.mProfile, proxy);
        }

        void disconnect(BluetoothProfile proxy) {
            Log.d(BluetoothAdapter.TAG, BluetoothProfile.getProfileName(this.mProfile) + " disconnected");
            this.mConnected = false;
            proxy.onServiceDisconnected();
            this.mListener.onServiceDisconnected(this.mProfile);
        }
    }

    /* renamed from: android.bluetooth.BluetoothAdapter$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    class AnonymousClass1 extends IBluetoothMetadataListener.Stub {
        AnonymousClass1() {
        }

        @Override // android.bluetooth.IBluetoothMetadataListener
        public void onMetadataChanged(final BluetoothDevice device, final int key, final byte[] value) {
            Attributable.setAttributionSource(device, BluetoothAdapter.this.mAttributionSource);
            synchronized (BluetoothAdapter.this.mMetadataListeners) {
                if (BluetoothAdapter.this.mMetadataListeners.containsKey(device)) {
                    List<Pair<OnMetadataChangedListener, Executor>> list = (List) BluetoothAdapter.this.mMetadataListeners.get(device);
                    for (Pair<OnMetadataChangedListener, Executor> pair : list) {
                        final OnMetadataChangedListener listener = (OnMetadataChangedListener) pair.first;
                        Executor executor = (Executor) pair.second;
                        executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                BluetoothAdapter.OnMetadataChangedListener.this.onMetadataChanged(device, key, value);
                            }
                        });
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private static class OnBluetoothActivityEnergyInfoProxy extends IBluetoothActivityEnergyInfoListener.Stub {
        private OnBluetoothActivityEnergyInfoCallback mCallback;
        private Executor mExecutor;
        private final Object mLock = new Object();

        OnBluetoothActivityEnergyInfoProxy(Executor executor, OnBluetoothActivityEnergyInfoCallback callback) {
            this.mExecutor = executor;
            this.mCallback = callback;
        }

        @Override // android.bluetooth.IBluetoothActivityEnergyInfoListener
        public void onBluetoothActivityEnergyInfoAvailable(final BluetoothActivityEnergyInfo info) {
            synchronized (this.mLock) {
                if (this.mExecutor != null && this.mCallback != null) {
                    Executor executor = this.mExecutor;
                    final OnBluetoothActivityEnergyInfoCallback callback = this.mCallback;
                    this.mExecutor = null;
                    this.mCallback = null;
                    long identity = Binder.clearCallingIdentity();
                    try {
                        if (info == null) {
                            executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$OnBluetoothActivityEnergyInfoProxy$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    BluetoothAdapter.OnBluetoothActivityEnergyInfoCallback.this.onBluetoothActivityEnergyInfoError(11);
                                }
                            });
                        } else {
                            executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$OnBluetoothActivityEnergyInfoProxy$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    BluetoothAdapter.OnBluetoothActivityEnergyInfoCallback.this.onBluetoothActivityEnergyInfoAvailable(info);
                                }
                            });
                        }
                    } finally {
                        Binder.restoreCallingIdentity(identity);
                    }
                }
            }
        }

        public void onError(final int errorCode) {
            synchronized (this.mLock) {
                if (this.mExecutor != null && this.mCallback != null) {
                    Executor executor = this.mExecutor;
                    final OnBluetoothActivityEnergyInfoCallback callback = this.mCallback;
                    this.mExecutor = null;
                    this.mCallback = null;
                    long identity = Binder.clearCallingIdentity();
                    try {
                        executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$OnBluetoothActivityEnergyInfoProxy$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                BluetoothAdapter.OnBluetoothActivityEnergyInfoCallback.this.onBluetoothActivityEnergyInfoError(errorCode);
                            }
                        });
                    } finally {
                        Binder.restoreCallingIdentity(identity);
                    }
                }
            }
        }
    }

    @Deprecated
    public static synchronized BluetoothAdapter getDefaultAdapter() {
        BluetoothAdapter bluetoothAdapter;
        synchronized (BluetoothAdapter.class) {
            if (sAdapter == null) {
                sAdapter = createAdapter(AttributionSource.myAttributionSource());
            }
            bluetoothAdapter = sAdapter;
        }
        return bluetoothAdapter;
    }

    public static BluetoothAdapter createAdapter(AttributionSource attributionSource) {
        BluetoothServiceManager manager = BluetoothFrameworkInitializer.getBluetoothServiceManager();
        if (manager == null) {
            Log.e(TAG, "BluetoothServiceManager is null");
            return null;
        }
        IBluetoothManager service = IBluetoothManager.Stub.asInterface(manager.getBluetoothManagerServiceRegisterer().get());
        if (service != null) {
            return new BluetoothAdapter(service, attributionSource);
        }
        Log.e(TAG, "Bluetooth service is null");
        return null;
    }

    BluetoothAdapter(IBluetoothManager managerService, AttributionSource attributionSource) {
        this.mManagerService = (IBluetoothManager) Objects.requireNonNull(managerService);
        this.mAttributionSource = (AttributionSource) Objects.requireNonNull(attributionSource);
        this.mServiceLock.writeLock().lock();
        try {
            this.mService = getBluetoothService(this.mManagerCallback);
        } finally {
            this.mServiceLock.writeLock().unlock();
        }
    }

    public BluetoothDevice getRemoteDevice(String address) {
        BluetoothDevice res = new BluetoothDevice(address);
        res.setAttributionSource(this.mAttributionSource);
        return res;
    }

    public BluetoothDevice getRemoteLeDevice(String address, int addressType) {
        BluetoothDevice res = new BluetoothDevice(address, addressType);
        res.setAttributionSource(this.mAttributionSource);
        return res;
    }

    public BluetoothDevice getRemoteDevice(byte[] address) {
        if (address == null || address.length != 6) {
            throw new IllegalArgumentException("Bluetooth address must have 6 bytes");
        }
        BluetoothDevice res = new BluetoothDevice(String.format(Locale.US, "%02X:%02X:%02X:%02X:%02X:%02X", Byte.valueOf(address[0]), Byte.valueOf(address[1]), Byte.valueOf(address[2]), Byte.valueOf(address[3]), Byte.valueOf(address[4]), Byte.valueOf(address[5])));
        res.setAttributionSource(this.mAttributionSource);
        return res;
    }

    public BluetoothLeAdvertiser getBluetoothLeAdvertiser() {
        BluetoothLeAdvertiser bluetoothLeAdvertiser;
        if (!getLeAccess()) {
            return null;
        }
        synchronized (this.mLock) {
            if (this.mBluetoothLeAdvertiser == null) {
                this.mBluetoothLeAdvertiser = new BluetoothLeAdvertiser(this);
            }
            bluetoothLeAdvertiser = this.mBluetoothLeAdvertiser;
        }
        return bluetoothLeAdvertiser;
    }

    public PeriodicAdvertisingManager getPeriodicAdvertisingManager() {
        PeriodicAdvertisingManager periodicAdvertisingManager;
        if (!getLeAccess() || !isLePeriodicAdvertisingSupported()) {
            return null;
        }
        synchronized (this.mLock) {
            if (this.mPeriodicAdvertisingManager == null) {
                this.mPeriodicAdvertisingManager = new PeriodicAdvertisingManager(this);
            }
            periodicAdvertisingManager = this.mPeriodicAdvertisingManager;
        }
        return periodicAdvertisingManager;
    }

    public BluetoothLeScanner getBluetoothLeScanner() {
        BluetoothLeScanner bluetoothLeScanner;
        if (!getLeAccess()) {
            return null;
        }
        synchronized (this.mLock) {
            if (this.mBluetoothLeScanner == null) {
                this.mBluetoothLeScanner = new BluetoothLeScanner(this);
            }
            bluetoothLeScanner = this.mBluetoothLeScanner;
        }
        return bluetoothLeScanner;
    }

    @SystemApi
    public DistanceMeasurementManager getDistanceMeasurementManager() {
        DistanceMeasurementManager distanceMeasurementManager;
        if (!getLeAccess()) {
            return null;
        }
        if (isDistanceMeasurementSupported() != 10) {
            throw new UnsupportedOperationException("Distance measurement is unsupported");
        }
        synchronized (this.mLock) {
            if (this.mDistanceMeasurementManager == null) {
                this.mDistanceMeasurementManager = new DistanceMeasurementManager(this);
            }
            distanceMeasurementManager = this.mDistanceMeasurementManager;
        }
        return distanceMeasurementManager;
    }

    public boolean isEnabled() {
        return getState() == 12;
    }

    @SystemApi
    public boolean isLeEnabled() {
        int state = getLeState();
        Log.d(TAG, "isLeEnabled(): " + nameForState(state));
        return state == 12 || state == 15 || state == 11 || state == 13;
    }

    @SystemApi
    public boolean disableBLE() {
        if (!isBleScanAlwaysAvailable()) {
            return false;
        }
        try {
            return this.mManagerService.disableBle(this.mAttributionSource, this.mToken);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    @SystemApi
    public boolean enableBLE() {
        Log.d(TAG, "enableBLE(): called by: " + ActivityThread.currentPackageName());
        if (!isBleScanAlwaysAvailable()) {
            return false;
        }
        String packageName = ActivityThread.currentPackageName();
        int state = getStateInternal();
        if (GMS_PACKAGENAME.equals(packageName) && state != 12 && SystemProperties.get(PROPERTY_DIS_GMS_ENABLE_BLE, "false").equals("true")) {
            Log.d(TAG, "Disable GMS ble scan when bt is off!");
            return false;
        }
        try {
            return this.mManagerService.enableBle(this.mAttributionSource, this.mToken);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private static class BluetoothCache<Q, R> extends IpcDataCache<Q, R> {
        BluetoothCache(String api, IpcDataCache.QueryHandler query) {
            super(8, "bluetooth", api, api, query);
        }
    }

    private static void invalidateCache(String api) {
        IpcDataCache.invalidateCache("bluetooth", api);
    }

    public void disableBluetoothGetStateCache() {
        sBluetoothGetStateCache.disableForCurrentProcess();
    }

    public static void invalidateBluetoothGetStateCache() {
        invalidateCache(GET_STATE_API);
    }

    private int getStateInternal() {
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return ((Integer) sBluetoothGetStateCache.query(this.mService)).intValue();
                }
            } catch (RuntimeException e) {
                if (!(e.getCause() instanceof RemoteException)) {
                    throw e;
                }
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return 10;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int getState() {
        int state = getStateInternal();
        if (state == 15 || state == 14 || state == 16) {
            if (VDBG) {
                Log.d(TAG, "Consider " + nameForState(state) + " state as OFF");
            }
            state = 10;
        }
        if (VDBG) {
            Log.d(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED + hashCode() + ": getState(). Returning " + nameForState(state));
        }
        return state;
    }

    public int getLeState() {
        int state = getStateInternal();
        if (VDBG) {
            Log.d(TAG, "getLeState() returning " + nameForState(state));
        }
        return state;
    }

    boolean getLeAccess() {
        return getLeState() == 12 || getLeState() == 15;
    }

    @Deprecated
    public boolean enable() {
        Log.d(TAG, "enable(): called by: " + ActivityThread.currentPackageName());
        if (isEnabled()) {
            Log.d(TAG, "enable(): BT already enabled!");
            return true;
        }
        if (!checkOplusPermission(Manifest.permission.BLUETOOTH_ADMIN, Binder.getCallingPid(), Binder.getCallingUid())) {
            return false;
        }
        try {
            return this.mManagerService.enable(this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    @Deprecated
    public boolean disable() {
        Log.d(TAG, "disable(): called by: " + ActivityThread.currentPackageName());
        return disable(true);
    }

    @SystemApi
    public boolean disable(boolean persist) {
        if (!checkOplusPermission(Manifest.permission.BLUETOOTH_ADMIN, Binder.getCallingPid(), Binder.getCallingUid())) {
            return false;
        }
        try {
            return this.mManagerService.disable(this.mAttributionSource, persist);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public String getAddress() {
        try {
            return this.mManagerService.getAddress(this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return null;
        }
    }

    public String getName() {
        try {
            return this.mManagerService.getName(this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return null;
        }
    }

    public int getNameLengthForAdvertise() {
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.getNameLengthForAdvertise(this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return -1;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public boolean clearBluetooth() {
        this.mServiceLock.readLock().lock();
        try {
            try {
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            if (this.mService != null && this.mService.factoryReset(this.mAttributionSource) && this.mManagerService.onFactoryReset(this.mAttributionSource)) {
                return true;
            }
            Log.e(TAG, "factoryReset(): Setting persist.bluetooth.factoryreset to retry later");
            BluetoothProperties.factory_reset(true);
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean factoryReset() {
        return clearBluetooth();
    }

    public ParcelUuid[] getUuids() {
        List<ParcelUuid> parcels = getUuidsList();
        return (ParcelUuid[]) parcels.toArray(new ParcelUuid[parcels.size()]);
    }

    @SystemApi
    public List<ParcelUuid> getUuidsList() {
        List<ParcelUuid> defaultValue = new ArrayList<>();
        int state = getState();
        if (state != 12 && state != 11) {
            return defaultValue;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.getUuids(this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return defaultValue;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean setName(String name) {
        if (getState() != 12) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.setName(name, this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int getScanMode() {
        if (getState() != 12) {
            return 20;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.getScanMode(this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return 20;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public int setScanMode(int mode) {
        if (getState() != 12) {
            return 1;
        }
        if (mode != 20 && mode != 21 && mode != 23) {
            throw new IllegalArgumentException("Invalid scan mode param value");
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    Log.i(TAG, "setScanMode(), mode: " + mode + ", called by: " + ActivityThread.currentPackageName());
                    return this.mService.setScanMode(mode, this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return Integer.MAX_VALUE;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public Duration getDiscoverableTimeout() {
        Duration duration = null;
        if (getState() != 12) {
            return null;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    long timeout = this.mService.getDiscoverableTimeout(this.mAttributionSource);
                    if (timeout != -1) {
                        duration = Duration.ofSeconds(timeout);
                    }
                    return duration;
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return null;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public int setDiscoverableTimeout(Duration timeout) {
        if (getState() != 12) {
            return 1;
        }
        if (timeout.toSeconds() > 2147483647L) {
            throw new IllegalArgumentException("Timeout in seconds must be less or equal to 2147483647");
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.setDiscoverableTimeout(timeout.toSeconds(), this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return Integer.MAX_VALUE;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public long getDiscoveryEndMillis() {
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.getDiscoveryEndMillis(this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return -1L;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean startDiscovery() {
        Log.d(TAG, "startDiscovery(): called by: " + ActivityThread.currentPackageName());
        if (getState() != 12) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.startDiscovery(this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean cancelDiscovery() {
        Log.d(TAG, "cancelDiscovery(): called by: " + ActivityThread.currentPackageName());
        if (getState() != 12) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.cancelDiscovery(this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isDiscovering() {
        if (getState() != 12) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isDiscovering(this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public boolean removeActiveDevice(int profiles) {
        if (profiles != 0 && profiles != 1 && profiles != 2) {
            Log.e(TAG, "Invalid profiles param value in removeActiveDevice");
            throw new IllegalArgumentException("Profiles must be one of BluetoothAdapter.ACTIVE_DEVICE_AUDIO, BluetoothAdapter.ACTIVE_DEVICE_PHONE_CALL, or BluetoothAdapter.ACTIVE_DEVICE_ALL");
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    Log.d(TAG, "removeActiveDevice, profiles: " + profiles);
                    return this.mService.removeActiveDevice(profiles, this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public boolean setActiveDevice(BluetoothDevice device, int profiles) {
        if (device == null) {
            Log.e(TAG, "setActiveDevice: Null device passed as parameter");
            throw new IllegalArgumentException("device cannot be null");
        }
        if (profiles != 0 && profiles != 1 && profiles != 2) {
            Log.e(TAG, "Invalid profiles param value in setActiveDevice");
            throw new IllegalArgumentException("Profiles must be one of BluetoothAdapter.ACTIVE_DEVICE_AUDIO, BluetoothAdapter.ACTIVE_DEVICE_PHONE_CALL, or BluetoothAdapter.ACTIVE_DEVICE_ALL");
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    Log.d(TAG, "setActiveDevice, device: " + device + ", profiles: " + profiles);
                    return this.mService.setActiveDevice(device, profiles, this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isBroadcastActive() {
        IBluetoothAdapterExt bluetoothAdapterExt = (IBluetoothAdapterExt) ExtLoader.type(IBluetoothAdapterExt.class).base(this).create();
        return bluetoothAdapterExt.isBroadcastActive(this.mAttributionSource);
    }

    @SystemApi
    public List<BluetoothDevice> getActiveDevices(int profile) {
        if (profile != 1 && profile != 2 && profile != 21 && profile != 22) {
            Log.e(TAG, "Invalid profile param value in getActiveDevices");
            throw new IllegalArgumentException("Profiles must be one of BluetoothProfile.A2DP, BluetoothProfile.HEADSET, BluetoothProfile.HEARING_AID, or BluetoothProfile.LE_AUDIO");
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    Log.d(TAG, "getActiveDevices(profile= " + BluetoothProfile.getProfileName(profile) + ")");
                    return this.mService.getActiveDevices(profile, this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return Collections.emptyList();
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isMultipleAdvertisementSupported() {
        if (getState() != 12) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isMultiAdvertisementSupported();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public boolean isBleScanAlwaysAvailable() {
        try {
            return this.mManagerService.isBleScanAvailable();
        } catch (RemoteException e) {
            Log.e(TAG, "remote exception when calling isBleScanAvailable", e);
            return false;
        }
    }

    public void disableIsOffloadedFilteringSupportedCache() {
        sBluetoothFilteringCache.disableForCurrentProcess();
    }

    public static void invalidateIsOffloadedFilteringSupportedCache() {
        invalidateCache(FILTERING_API);
    }

    public boolean isOffloadedFilteringSupported() {
        if (!getLeAccess()) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return ((Boolean) sBluetoothFilteringCache.query(this.mService)).booleanValue();
                }
            } catch (RuntimeException e) {
                if (!(e.getCause() instanceof RemoteException)) {
                    throw e;
                }
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isOffloadedScanBatchingSupported() {
        if (!getLeAccess()) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isOffloadedScanBatchingSupported();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isLe2MPhySupported() {
        if (!getLeAccess()) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isLe2MPhySupported();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isLeCodedPhySupported() {
        if (!getLeAccess()) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isLeCodedPhySupported();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isLeExtendedAdvertisingSupported() {
        if (!getLeAccess()) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isLeExtendedAdvertisingSupported();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isLePeriodicAdvertisingSupported() {
        if (!getLeAccess()) {
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isLePeriodicAdvertisingSupported();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int isLeAudioSupported() {
        if (!getLeAccess()) {
            return 1;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isLeAudioSupported();
                }
                throw new IllegalStateException("LE state is on, but there is no bluetooth service.");
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int isLeAudioBroadcastSourceSupported() {
        if (!getLeAccess()) {
            return 1;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isLeAudioBroadcastSourceSupported();
                }
                throw new IllegalStateException("LE state is on, but there is no bluetooth service.");
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int isLeAudioBroadcastAssistantSupported() {
        if (!getLeAccess()) {
            return 1;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isLeAudioBroadcastAssistantSupported();
                }
                throw new IllegalStateException("LE state is on, but there is no bluetooth service.");
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public int isDistanceMeasurementSupported() {
        if (!getLeAccess()) {
            return 1;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.isDistanceMeasurementSupported(this.mAttributionSource);
                }
                throw new IllegalStateException("LE state is on, but there is no bluetooth service.");
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int getLeMaximumAdvertisingDataLength() {
        if (!getLeAccess()) {
            return 0;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.getLeMaximumAdvertisingDataLength();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return 0;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void btCmdGetFunctionCallmap(boolean isdump) {
        Log.d(TAG, "btCmdGetFunctionCallmap: " + isdump);
    }

    private boolean isHearingAidProfileSupported() {
        try {
            return this.mManagerService.isHearingAidProfileSupported();
        } catch (RemoteException e) {
            Log.e(TAG, "remote exception when calling isHearingAidProfileSupported", e);
            return false;
        }
    }

    public int getMaxConnectedAudioDevices() {
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.getMaxConnectedAudioDevices(this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return -1;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isHardwareTrackingFiltersAvailable() {
        if (!getLeAccess()) {
            return false;
        }
        try {
            if (Flags.scanManagerRefactor()) {
                IBluetoothScan scan = getBluetoothScan();
                return (scan == null || scan.numHwTrackFiltersAvailable(this.mAttributionSource) == 0) ? false : true;
            }
            IBluetoothGatt iGatt = getBluetoothGatt();
            return (iGatt == null || iGatt.numHwTrackFiltersAvailable(this.mAttributionSource) == 0) ? false : true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    @SystemApi
    public void requestControllerActivityEnergyInfo(Executor executor, OnBluetoothActivityEnergyInfoCallback callback) {
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        OnBluetoothActivityEnergyInfoProxy proxy = new OnBluetoothActivityEnergyInfoProxy(executor, callback);
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    this.mService.requestActivityInfo(proxy, this.mAttributionSource);
                } else {
                    proxy.onError(9);
                }
            } catch (RemoteException e) {
                Log.e(TAG, "getControllerActivityEnergyInfoCallback: " + e);
                proxy.onError(Integer.MAX_VALUE);
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public List<BluetoothDevice> getMostRecentlyConnectedDevices() {
        if (getState() != 12) {
            return Collections.emptyList();
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return Attributable.setAttributionSource(this.mService.getMostRecentlyConnectedDevices(this.mAttributionSource), this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return Collections.emptyList();
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public Set<BluetoothDevice> getBondedDevices() {
        if (getState() != 12) {
            return toDeviceSet(Arrays.asList(new BluetoothDevice[0]));
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                return this.mService != null ? toDeviceSet(Attributable.setAttributionSource(this.mService.getBondedDevices(this.mAttributionSource), this.mAttributionSource)) : toDeviceSet(Arrays.asList(new BluetoothDevice[0]));
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                this.mServiceLock.readLock().unlock();
                return null;
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public List<Integer> getSupportedProfiles() {
        ArrayList<Integer> supportedProfiles = new ArrayList<>();
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    long supportedProfilesBitMask = this.mService.getSupportedProfiles(this.mAttributionSource);
                    for (int i = 0; i <= 39; i++) {
                        if (((1 << i) & supportedProfilesBitMask) != 0) {
                            supportedProfiles.add(Integer.valueOf(i));
                        }
                    }
                } else if (isHearingAidProfileSupported()) {
                    supportedProfiles.add(21);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return supportedProfiles;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void disableGetAdapterConnectionStateCache() {
        sBluetoothGetAdapterConnectionStateCache.disableForCurrentProcess();
    }

    public static void invalidateGetAdapterConnectionStateCache() {
        invalidateCache(GET_CONNECTION_API);
    }

    @SystemApi
    public int getConnectionState() {
        if (getState() != 12) {
            return 0;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return ((Integer) sBluetoothGetAdapterConnectionStateCache.query(this.mService)).intValue();
                }
            } catch (RuntimeException e) {
                if (!(e.getCause() instanceof RemoteException)) {
                    throw e;
                }
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return 0;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void disableGetProfileConnectionStateCache() {
        sGetProfileConnectionStateCache.disableForCurrentProcess();
    }

    public static void invalidateGetProfileConnectionStateCache() {
        invalidateCache(PROFILE_API);
    }

    public int getProfileConnectionState(int profile) {
        if (getState() != 12) {
            return 0;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return ((Integer) sGetProfileConnectionStateCache.query(new Pair(this.mService, new Pair(this.mAttributionSource, Integer.valueOf(profile))))).intValue();
                }
            } catch (RuntimeException e) {
                if (!(e.getCause() instanceof RemoteException)) {
                    throw e;
                }
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return 0;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public BluetoothServerSocket listenUsingRfcommOn(int channel) throws IOException {
        return listenUsingRfcommOn(channel, false, false);
    }

    public BluetoothServerSocket listenUsingRfcommOn(int channel, boolean mitm, boolean min16DigitPin) throws IOException {
        BluetoothServerSocket socket = new BluetoothServerSocket(1, true, true, channel, mitm, min16DigitPin);
        int errno = socket.mSocket.bindListen();
        if (channel == -2) {
            socket.setChannel(socket.mSocket.getPort());
        }
        if (errno == 0) {
            return socket;
        }
        throw new IOException("Error: " + errno);
    }

    public BluetoothServerSocket listenUsingRfcommWithServiceRecord(String name, UUID uuid) throws IOException {
        return createNewRfcommSocketAndRecord(name, uuid, true, true);
    }

    @SystemApi
    public int startRfcommServer(String name, UUID uuid, PendingIntent pendingIntent) {
        if (!pendingIntent.isImmutable()) {
            throw new IllegalArgumentException("The provided PendingIntent is not immutable");
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.startRfcommListener(name, new ParcelUuid(uuid), pendingIntent, this.mAttributionSource);
                }
                this.mServiceLock.readLock().unlock();
                return 9;
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to transact RFCOMM listener start request", e);
                this.mServiceLock.readLock().unlock();
                return 15;
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public int stopRfcommServer(UUID uuid) {
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.stopRfcommListener(new ParcelUuid(uuid), this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, "Failed to transact RFCOMM listener stop request", e);
            }
            return 9;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public BluetoothSocket retrieveConnectedRfcommSocket(UUID uuid) {
        this.mServiceLock.readLock().lock();
        try {
            IncomingRfcommSocketInfo socketInfo = this.mService != null ? this.mService.retrievePendingSocketForServiceRecord(new ParcelUuid(uuid), this.mAttributionSource) : null;
            if (socketInfo == null) {
                return null;
            }
            switch (socketInfo.status) {
                case 0:
                    try {
                        return BluetoothSocket.createSocketFromOpenFd(socketInfo.pfd, socketInfo.bluetoothDevice, new ParcelUuid(uuid));
                    } catch (IOException e) {
                        return null;
                    }
                case 2002:
                    throw new IllegalStateException(String.format("RFCOMM listener for UUID %s was not registered by this app", uuid));
                case 2005:
                    return null;
                default:
                    Log.e(TAG, String.format("Unexpected result: (%d), from the adapter service while retrieving an rfcomm socket", Integer.valueOf(socketInfo.status)));
                    return null;
            }
        } catch (RemoteException e2) {
            Log.e(TAG, e2.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return null;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public BluetoothServerSocket listenUsingInsecureRfcommWithServiceRecord(String name, UUID uuid) throws IOException {
        return createNewRfcommSocketAndRecord(name, uuid, false, false);
    }

    public BluetoothServerSocket listenUsingEncryptedRfcommWithServiceRecord(String name, UUID uuid) throws IOException {
        return createNewRfcommSocketAndRecord(name, uuid, false, true);
    }

    private BluetoothServerSocket createNewRfcommSocketAndRecord(String name, UUID uuid, boolean auth, boolean encrypt) throws IOException {
        BluetoothServerSocket socket = new BluetoothServerSocket(1, auth, encrypt, new ParcelUuid(uuid));
        socket.setServiceName(name);
        int errno = socket.mSocket.bindListen();
        if (errno != 0) {
            throw new IOException("Error: " + errno);
        }
        return socket;
    }

    public BluetoothServerSocket listenUsingInsecureRfcommOn(int port) throws IOException {
        BluetoothServerSocket socket = new BluetoothServerSocket(1, false, false, port);
        int errno = socket.mSocket.bindListen();
        if (port == -2) {
            socket.setChannel(socket.mSocket.getPort());
        }
        if (errno != 0) {
            throw new IOException("Error: " + errno);
        }
        return socket;
    }

    public BluetoothServerSocket listenUsingL2capOn(int port, boolean mitm, boolean min16DigitPin) throws IOException {
        BluetoothServerSocket socket = new BluetoothServerSocket(3, true, true, port, mitm, min16DigitPin);
        int errno = socket.mSocket.bindListen();
        if (port == -2) {
            int assignedChannel = socket.mSocket.getPort();
            Log.d(TAG, "listenUsingL2capOn: set assigned channel to " + assignedChannel);
            socket.setChannel(assignedChannel);
        }
        if (errno == 0) {
            return socket;
        }
        throw new IOException("Error: " + errno);
    }

    public BluetoothServerSocket listenUsingL2capOn(int port) throws IOException {
        return listenUsingL2capOn(port, false, false);
    }

    public BluetoothServerSocket listenUsingInsecureL2capOn(int port) throws IOException {
        Log.d(TAG, "listenUsingInsecureL2capOn: port=" + port);
        BluetoothServerSocket socket = new BluetoothServerSocket(3, false, false, port, false, false);
        int errno = socket.mSocket.bindListen();
        if (port == -2) {
            int assignedChannel = socket.mSocket.getPort();
            Log.d(TAG, "listenUsingInsecureL2capOn: set assigned channel to " + assignedChannel);
            socket.setChannel(assignedChannel);
        }
        if (errno != 0) {
            throw new IOException("Error: " + errno);
        }
        return socket;
    }

    public Pair<byte[], byte[]> readOutOfBandData() {
        return null;
    }

    public boolean getProfileProxy(Context context, BluetoothProfile.ServiceListener listener, final int profile) {
        if (profile == 5) {
            Log.e(TAG, "StackTrace:" + Log.getStackTraceString(new Throwable()));
        }
        if (context == null || listener == null) {
            return false;
        }
        if (profile == 3) {
            Log.e(TAG, "getProfileProxy(): BluetoothHealth is deprecated");
            return false;
        }
        if (profile == 21 && !isHearingAidProfileSupported()) {
            Log.e(TAG, "getProfileProxy(): BluetoothHearingAid is not supported");
            return false;
        }
        BiFunction<Context, BluetoothAdapter, BluetoothProfile> constructor = PROFILE_CONSTRUCTORS.get(Integer.valueOf(profile));
        if (constructor == null) {
            Log.e(TAG, "getProfileProxy(): Unknown profile " + profile);
            return false;
        }
        if (context.getApplicationInfo().targetSdkVersion <= 30 && context.checkSelfPermission(Manifest.permission.BLUETOOTH) != 0) {
            throw new SecurityException("Need BLUETOOTH permission");
        }
        final BluetoothProfile profileProxy = constructor.apply(context, this);
        final ProfileConnection connection = new ProfileConnection(profile, listener);
        this.mMainHandler.post(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BluetoothAdapter.this.lambda$getProfileProxy$0(profileProxy, connection, profile);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getProfileProxy$0(BluetoothProfile profileProxy, ProfileConnection connection, int profile) {
        this.mProfileConnections.put(profileProxy, connection);
        IBinder binder = getProfile(profile);
        if (binder != null) {
            connection.connect(profileProxy, binder);
        }
    }

    public void closeProfileProxy(BluetoothProfile proxy) {
        if (proxy instanceof BluetoothGatt) {
            BluetoothGatt gatt = (BluetoothGatt) proxy;
            gatt.close();
            return;
        }
        if (proxy instanceof BluetoothGattServer) {
            BluetoothGattServer gatt2 = (BluetoothGattServer) proxy;
            gatt2.close();
            return;
        }
        if (proxy.getAdapter() != this) {
            Log.e(TAG, "closeProfileProxy(): Called on wrong instance was " + proxy.getAdapter() + " but expected " + this);
            Counter.logIncrementWithUid("bluetooth.value_close_profile_proxy_adapter_mismatch", Process.myUid());
            proxy.getAdapter().closeProfileProxy(proxy);
            return;
        }
        ProfileConnection connection = this.mProfileConnections.remove(proxy);
        if (connection != null) {
            if (proxy instanceof com.soc.bt.BluetoothLeCallControl) {
                com.soc.bt.BluetoothLeCallControl callControl = (com.soc.bt.BluetoothLeCallControl) proxy;
                callControl.unregisterBearer();
            }
            connection.disconnect(proxy);
        }
    }

    public void closeProfileProxy(int unusedProfile, BluetoothProfile proxy) {
        if (proxy == null) {
            return;
        }
        closeProfileProxy(proxy);
        IBluetoothAdapterExt bluetoothAdapterExt = (IBluetoothAdapterExt) ExtLoader.type(IBluetoothAdapterExt.class).base(this).create();
        bluetoothAdapterExt.closeProfileProxy(unusedProfile, proxy);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.bluetooth.BluetoothAdapter$7, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public class AnonymousClass7 extends IBluetoothManagerCallback.Stub {
        AnonymousClass7() {
        }

        @Override // android.bluetooth.IBluetoothManagerCallback
        public void onBluetoothServiceUp(IBinder bluetoothService) {
            Objects.requireNonNull(bluetoothService, "bluetoothService cannot be null");
            BluetoothAdapter.this.mServiceLock.writeLock().lock();
            try {
                BluetoothAdapter.this.mService = IBluetooth.Stub.asInterface(bluetoothService);
                try {
                    synchronized (BluetoothAdapter.this.mMetadataListeners) {
                        BluetoothAdapter.this.mMetadataListeners.forEach(new BiConsumer() { // from class: android.bluetooth.BluetoothAdapter$7$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                BluetoothAdapter.AnonymousClass7.this.lambda$onBluetoothServiceUp$0((BluetoothDevice) obj, (List) obj2);
                            }
                        });
                    }
                    synchronized (BluetoothAdapter.this.mAudioProfilesChangedCallbackExecutorMap) {
                        if (!BluetoothAdapter.this.mAudioProfilesChangedCallbackExecutorMap.isEmpty()) {
                            try {
                                BluetoothAdapter.this.mService.registerPreferredAudioProfilesChangedCallback(BluetoothAdapter.this.mPreferredAudioProfilesChangedCallback, BluetoothAdapter.this.mAttributionSource);
                            } catch (RemoteException e) {
                                Log.e(BluetoothAdapter.TAG, "onBluetoothServiceUp: Failed to register bluetoothconnection callback", e);
                            }
                        }
                    }
                    synchronized (BluetoothAdapter.this.mBluetoothQualityReportReadyCallbackExecutorMap) {
                        if (!BluetoothAdapter.this.mBluetoothQualityReportReadyCallbackExecutorMap.isEmpty()) {
                            try {
                                BluetoothAdapter.this.mService.registerBluetoothQualityReportReadyCallback(BluetoothAdapter.this.mBluetoothQualityReportReadyCallback, BluetoothAdapter.this.mAttributionSource);
                            } catch (RemoteException e2) {
                                Log.e(BluetoothAdapter.TAG, "onBluetoothServiceUp: Failed to register bluetoothquality report callback", e2);
                            }
                        }
                    }
                    BluetoothAdapter.this.mServiceLock.readLock().unlock();
                    BluetoothAdapter.this.registerBluetoothConnectionCallbackIfNeeded();
                } catch (Throwable th) {
                    BluetoothAdapter.this.mServiceLock.readLock().unlock();
                    throw th;
                }
            } finally {
                BluetoothAdapter.this.mServiceLock.readLock().lock();
                BluetoothAdapter.this.mServiceLock.writeLock().unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBluetoothServiceUp$0(BluetoothDevice device, List pair) {
            try {
                BluetoothAdapter.this.mService.registerMetadataListener(BluetoothAdapter.this.mBluetoothMetadataListener, device, BluetoothAdapter.this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(BluetoothAdapter.TAG, "Failed to register metadata listener", e);
                Log.e(BluetoothAdapter.TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }

        @Override // android.bluetooth.IBluetoothManagerCallback
        public void onBluetoothServiceDown() {
            BluetoothAdapter.this.mServiceLock.writeLock().lock();
            try {
                BluetoothAdapter.this.mService = null;
                BluetoothAdapter.this.mLeScanClients.clear();
                synchronized (BluetoothAdapter.this.mLock) {
                    if (BluetoothAdapter.this.mBluetoothLeAdvertiser != null) {
                        BluetoothAdapter.this.mBluetoothLeAdvertiser.cleanup();
                    }
                    if (BluetoothAdapter.this.mBluetoothLeScanner != null) {
                        BluetoothAdapter.this.mBluetoothLeScanner.cleanup();
                    }
                }
            } finally {
                BluetoothAdapter.this.mServiceLock.writeLock().unlock();
            }
        }

        @Override // android.bluetooth.IBluetoothManagerCallback
        public void onBluetoothOn() {
            BluetoothAdapter.this.mMainHandler.post(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$7$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothAdapter.AnonymousClass7.this.lambda$onBluetoothOn$2();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBluetoothOn$2() {
            BluetoothAdapter.this.mProfileConnections.forEach(new BiConsumer() { // from class: android.bluetooth.BluetoothAdapter$7$$ExternalSyntheticLambda2
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    BluetoothAdapter.AnonymousClass7.this.lambda$onBluetoothOn$1((BluetoothProfile) obj, (BluetoothAdapter.ProfileConnection) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBluetoothOn$1(BluetoothProfile proxy, ProfileConnection connection) {
            if (connection.mConnected) {
                return;
            }
            IBinder binder = BluetoothAdapter.this.getProfile(connection.mProfile);
            if (binder != null) {
                connection.connect(proxy, binder);
            } else {
                Log.e(BluetoothAdapter.TAG, "onBluetoothOn: Binder null for " + BluetoothProfile.getProfileName(connection.mProfile));
            }
        }

        @Override // android.bluetooth.IBluetoothManagerCallback
        public void onBluetoothOff() {
            BluetoothAdapter.this.mMainHandler.post(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$7$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothAdapter.AnonymousClass7.this.lambda$onBluetoothOff$4();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBluetoothOff$4() {
            BluetoothAdapter.this.mProfileConnections.forEach(new BiConsumer() { // from class: android.bluetooth.BluetoothAdapter$7$$ExternalSyntheticLambda3
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    BluetoothAdapter.AnonymousClass7.lambda$onBluetoothOff$3((BluetoothProfile) obj, (BluetoothAdapter.ProfileConnection) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onBluetoothOff$3(BluetoothProfile proxy, ProfileConnection connection) {
            if (connection.mConnected) {
                connection.disconnect(proxy);
            }
        }
    }

    @SystemApi
    public boolean enableNoAutoConnect() {
        Log.d(TAG, "enableNoAutoConnect(): called by: " + ActivityThread.currentPackageName());
        if (isEnabled()) {
            Log.d(TAG, "enableNoAutoConnect(): BT already enabled!");
            return true;
        }
        try {
            return this.mManagerService.enableNoAutoConnect(this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class WrappedOobDataCallback extends IBluetoothOobDataCallback.Stub {
        private final OobDataCallback mCallback;
        private final Executor mExecutor;

        WrappedOobDataCallback(OobDataCallback callback, Executor executor) {
            Objects.requireNonNull(callback);
            Objects.requireNonNull(executor);
            this.mCallback = callback;
            this.mExecutor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOobData$0(int transport, OobData oobData) {
            this.mCallback.onOobData(transport, oobData);
        }

        @Override // android.bluetooth.IBluetoothOobDataCallback
        public void onOobData(final int transport, final OobData oobData) {
            this.mExecutor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$WrappedOobDataCallback$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothAdapter.WrappedOobDataCallback.this.lambda$onOobData$0(transport, oobData);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$1(int errorCode) {
            this.mCallback.onError(errorCode);
        }

        @Override // android.bluetooth.IBluetoothOobDataCallback
        public void onError(final int errorCode) {
            this.mExecutor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$WrappedOobDataCallback$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothAdapter.WrappedOobDataCallback.this.lambda$onError$1(errorCode);
                }
            });
        }
    }

    @SystemApi
    public void generateLocalOobData(int transport, Executor executor, OobDataCallback callback) {
        if (transport != 1 && transport != 2) {
            throw new IllegalArgumentException("Invalid transport '" + transport + "'!");
        }
        Objects.requireNonNull(callback);
        if (!isEnabled()) {
            Log.w(TAG, "generateLocalOobData(): Adapter isn't enabled!");
            callback.onError(1);
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    this.mService.generateLocalOobData(transport, new WrappedOobDataCallback(callback, executor), this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void unregisterAdapter() {
        try {
            if (this.mManagerService != null) {
                this.mManagerService.unregisterAdapter(this.mManagerCallback);
            }
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
        }
    }

    private Set<BluetoothDevice> toDeviceSet(List<BluetoothDevice> devices) {
        Set<BluetoothDevice> deviceSet = new HashSet<>(devices);
        return Collections.unmodifiableSet(deviceSet);
    }

    protected void finalize() throws Throwable {
        try {
            removeServiceStateCallback(this.mManagerCallback);
        } finally {
            super.finalize();
        }
    }

    public static boolean checkBluetoothAddress(String address) {
        if (address == null || address.length() != 17) {
            return false;
        }
        for (int i = 0; i < 17; i++) {
            char c = address.charAt(i);
            switch (i % 3) {
                case 0:
                case 1:
                    if ((c < '0' || c > '9') && (c < 'A' || c > 'F')) {
                        return false;
                    }
                    break;
                case 2:
                    if (c != ':') {
                        return false;
                    }
                    break;
            }
        }
        return true;
    }

    public static boolean isAddressRandomStatic(String address) {
        Objects.requireNonNull(address);
        return checkBluetoothAddress(address) && (Integer.parseInt(address.split(":")[0], 16) & 192) == 192;
    }

    public IBluetoothManager getBluetoothManager() {
        return this.mManagerService;
    }

    public AttributionSource getAttributionSource() {
        return this.mAttributionSource;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBluetooth getBluetoothService() {
        IBluetooth iBluetooth;
        synchronized (sServiceLock) {
            iBluetooth = sService;
        }
        return iBluetooth;
    }

    IBluetooth getBluetoothService(IBluetoothManagerCallback cb) {
        IBluetooth iBluetooth;
        Objects.requireNonNull(cb);
        synchronized (sServiceLock) {
            sProxyServiceStateCallbacks.put(cb, null);
            registerOrUnregisterAdapterLocked();
            iBluetooth = sService;
        }
        return iBluetooth;
    }

    public IBluetoothGatt getBluetoothGatt() {
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return IBluetoothGatt.Stub.asInterface(this.mService.getBluetoothGatt());
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return null;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public IBluetoothScan getBluetoothScan() {
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return IBluetoothScan.Stub.asInterface(this.mService.getBluetoothScan());
                }
            } catch (RemoteException e) {
                Log.e(TAG, e + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return null;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IBinder getProfile(int profile) {
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.getProfile(profile);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return null;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    void removeServiceStateCallback(IBluetoothManagerCallback cb) {
        Objects.requireNonNull(cb);
        synchronized (sServiceLock) {
            sProxyServiceStateCallbacks.remove(cb);
            registerOrUnregisterAdapterLocked();
        }
    }

    private void registerOrUnregisterAdapterLocked() {
        boolean isRegistered = sServiceRegistered;
        boolean wantRegistered = !sProxyServiceStateCallbacks.isEmpty();
        if (isRegistered != wantRegistered) {
            if (wantRegistered) {
                try {
                    sService = IBluetooth.Stub.asInterface(this.mManagerService.registerAdapter(sManagerCallback));
                } catch (RemoteException e) {
                    throw e.rethrowAsRuntimeException();
                }
            } else {
                try {
                    this.mManagerService.unregisterAdapter(sManagerCallback);
                    sService = null;
                } catch (RemoteException e2) {
                    throw e2.rethrowAsRuntimeException();
                }
            }
            sServiceRegistered = wantRegistered;
        }
    }

    @Deprecated
    public boolean startLeScan(LeScanCallback callback) {
        return startLeScan(null, callback);
    }

    @Deprecated
    public boolean startLeScan(final UUID[] serviceUuids, final LeScanCallback callback) {
        Log.d(TAG, "startLeScan(): " + Arrays.toString(serviceUuids));
        Log.d(TAG, "startLeScan(): called by: " + ActivityThread.currentPackageName());
        if (callback == null) {
            Log.e(TAG, "startLeScan: null callback");
            return false;
        }
        BluetoothLeScanner scanner = getBluetoothLeScanner();
        if (scanner == null) {
            Log.e(TAG, "startLeScan: cannot get BluetoothLeScanner");
            return false;
        }
        synchronized (this.mLeScanClients) {
            if (this.mLeScanClients.containsKey(callback)) {
                Log.e(TAG, "LE Scan has already started");
                return false;
            }
            IBluetoothGatt iGatt = getBluetoothGatt();
            if (iGatt == null) {
                return false;
            }
            ScanCallback scanCallback = new ScanCallback() { // from class: android.bluetooth.BluetoothAdapter.8
                @Override // android.bluetooth.le.ScanCallback
                public void onScanResult(int callbackType, ScanResult result) {
                    if (callbackType != 1) {
                        Log.e(BluetoothAdapter.TAG, "LE Scan has already started");
                        return;
                    }
                    ScanRecord scanRecord = result.getScanRecord();
                    if (scanRecord == null) {
                        return;
                    }
                    if (serviceUuids != null) {
                        List<ParcelUuid> uuids = new ArrayList<>();
                        for (UUID uuid : serviceUuids) {
                            uuids.add(new ParcelUuid(uuid));
                        }
                        List<ParcelUuid> scanServiceUuids = scanRecord.getServiceUuids();
                        if (scanServiceUuids == null || !scanServiceUuids.containsAll(uuids)) {
                            Log.d(BluetoothAdapter.TAG, "uuids does not match");
                            return;
                        }
                    }
                    callback.onLeScan(result.getDevice(), result.getRssi(), scanRecord.getBytes());
                }
            };
            ScanSettings settings = new ScanSettings.Builder().setCallbackType(1).setScanMode(2).build();
            List<ScanFilter> filters = new ArrayList<>();
            if (serviceUuids != null && serviceUuids.length > 0) {
                ScanFilter filter = new ScanFilter.Builder().setServiceUuid(new ParcelUuid(serviceUuids[0])).build();
                filters.add(filter);
            }
            scanner.startScan(filters, settings, scanCallback);
            this.mLeScanClients.put(callback, scanCallback);
            return true;
        }
    }

    @Deprecated
    public void stopLeScan(LeScanCallback callback) {
        Log.d(TAG, "stopLeScan()");
        Log.d(TAG, "stopLeScan(): called by: " + ActivityThread.currentPackageName());
        BluetoothLeScanner scanner = getBluetoothLeScanner();
        if (scanner == null) {
            return;
        }
        synchronized (this.mLeScanClients) {
            ScanCallback scanCallback = this.mLeScanClients.remove(callback);
            if (scanCallback == null) {
                Log.d(TAG, "scan not started yet");
            } else {
                scanner.stopScan(scanCallback);
            }
        }
    }

    public BluetoothServerSocket listenUsingL2capChannel() throws IOException {
        BluetoothServerSocket socket = new BluetoothServerSocket(4, true, true, -2, false, false);
        int errno = socket.mSocket.bindListen();
        if (errno != 0) {
            throw new IOException("Error: " + errno);
        }
        int assignedPsm = socket.mSocket.getPort();
        if (assignedPsm == 0) {
            throw new IOException("Error: Unable to assign PSM value");
        }
        Log.d(TAG, "listenUsingL2capChannel: set assigned PSM to " + assignedPsm);
        socket.setChannel(assignedPsm);
        return socket;
    }

    public BluetoothServerSocket listenUsingInsecureL2capChannel() throws IOException {
        BluetoothServerSocket socket = new BluetoothServerSocket(4, false, false, -2, false, false);
        int errno = socket.mSocket.bindListen();
        if (errno != 0) {
            throw new IOException("Error: " + errno);
        }
        int assignedPsm = socket.mSocket.getPort();
        if (assignedPsm == 0) {
            throw new IOException("Error: Unable to assign PSM value");
        }
        Log.d(TAG, "listenUsingInsecureL2capChannel: set assigned PSM to " + assignedPsm);
        socket.setChannel(assignedPsm);
        return socket;
    }

    @SystemApi
    public boolean addOnMetadataChangedListener(BluetoothDevice device, Executor executor, final OnMetadataChangedListener listener) {
        boolean ret;
        Map<BluetoothDevice, List<Pair<OnMetadataChangedListener, Executor>>> map;
        Log.d(TAG, "addOnMetadataChangedListener()");
        if (listener == null) {
            throw new NullPointerException("listener is null");
        }
        if (device == null) {
            throw new NullPointerException("device is null");
        }
        if (executor == null) {
            throw new NullPointerException("executor is null");
        }
        this.mServiceLock.readLock().lock();
        try {
            if (this.mService == null) {
                Log.e(TAG, "Bluetooth is not enabled. Cannot register metadata listener");
                this.mServiceLock.readLock().unlock();
                return false;
            }
            synchronized (this.mMetadataListeners) {
                List<Pair<OnMetadataChangedListener, Executor>> listenerList = this.mMetadataListeners.get(device);
                if (listenerList == null) {
                    listenerList = new ArrayList();
                    this.mMetadataListeners.put(device, listenerList);
                } else if (listenerList.stream().anyMatch(new Predicate() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean equals;
                        equals = ((BluetoothAdapter.OnMetadataChangedListener) ((Pair) obj).first).equals(BluetoothAdapter.OnMetadataChangedListener.this);
                        return equals;
                    }
                })) {
                    throw new IllegalArgumentException("listener was already registered for the device");
                }
                Pair<OnMetadataChangedListener, Executor> listenerPair = new Pair<>(listener, executor);
                listenerList.add(listenerPair);
                ret = false;
                try {
                    try {
                        ret = this.mService.registerMetadataListener(this.mBluetoothMetadataListener, device, this.mAttributionSource);
                    } catch (RemoteException e) {
                        Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                        if (0 == 0) {
                            listenerList.remove(listenerPair);
                            if (listenerList.isEmpty()) {
                                map = this.mMetadataListeners;
                            }
                        }
                    }
                    if (!ret) {
                        listenerList.remove(listenerPair);
                        if (listenerList.isEmpty()) {
                            map = this.mMetadataListeners;
                            map.remove(device);
                        }
                    }
                } catch (Throwable th) {
                    if (0 == 0) {
                        listenerList.remove(listenerPair);
                        if (listenerList.isEmpty()) {
                            this.mMetadataListeners.remove(device);
                        }
                    }
                    throw th;
                }
            }
            return ret;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public boolean removeOnMetadataChangedListener(BluetoothDevice device, final OnMetadataChangedListener listener) {
        Log.d(TAG, "removeOnMetadataChangedListener()");
        if (device == null) {
            throw new NullPointerException("device is null");
        }
        if (listener == null) {
            throw new NullPointerException("listener is null");
        }
        synchronized (this.mMetadataListeners) {
            if (!this.mMetadataListeners.containsKey(device)) {
                throw new IllegalArgumentException("device was not registered");
            }
            this.mMetadataListeners.get(device).removeIf(new Predicate() { // from class: android.bluetooth.BluetoothAdapter$$ExternalSyntheticLambda2
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean equals;
                    equals = ((BluetoothAdapter.OnMetadataChangedListener) ((Pair) obj).first).equals(BluetoothAdapter.OnMetadataChangedListener.this);
                    return equals;
                }
            });
            if (this.mMetadataListeners.get(device).isEmpty()) {
                this.mMetadataListeners.remove(device);
                this.mServiceLock.readLock().lock();
                try {
                    try {
                        if (this.mService != null) {
                            return this.mService.unregisterMetadataListener(device, this.mAttributionSource);
                        }
                    } finally {
                        this.mServiceLock.readLock().unlock();
                    }
                } catch (RemoteException e) {
                    Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: android.bluetooth.BluetoothAdapter$9, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    class AnonymousClass9 extends IBluetoothConnectionCallback.Stub {
        AnonymousClass9() {
        }

        @Override // android.bluetooth.IBluetoothConnectionCallback
        public void onDeviceConnected(final BluetoothDevice device) {
            Attributable.setAttributionSource(device, BluetoothAdapter.this.mAttributionSource);
            for (Map.Entry<BluetoothConnectionCallback, Executor> callbackExecutorEntry : BluetoothAdapter.this.mBluetoothConnectionCallbackExecutorMap.entrySet()) {
                final BluetoothConnectionCallback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$9$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothAdapter.BluetoothConnectionCallback.this.onDeviceConnected(device);
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothConnectionCallback
        public void onDeviceDisconnected(final BluetoothDevice device, final int hciReason) {
            Attributable.setAttributionSource(device, BluetoothAdapter.this.mAttributionSource);
            for (Map.Entry<BluetoothConnectionCallback, Executor> callbackExecutorEntry : BluetoothAdapter.this.mBluetoothConnectionCallbackExecutorMap.entrySet()) {
                final BluetoothConnectionCallback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$9$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothAdapter.BluetoothConnectionCallback.this.onDeviceDisconnected(device, hciReason);
                    }
                });
            }
        }
    }

    @SystemApi
    public boolean registerBluetoothConnectionCallback(Executor executor, BluetoothConnectionCallback callback) {
        Log.d(TAG, "registerBluetoothConnectionCallback()");
        if (callback == null || executor == null) {
            return false;
        }
        synchronized (this.mBluetoothConnectionCallbackExecutorMap) {
            if (this.mBluetoothConnectionCallbackExecutorMap.containsKey(callback)) {
                throw new IllegalArgumentException("This callback has already been registered");
            }
            if (this.mBluetoothConnectionCallbackExecutorMap.isEmpty()) {
                registerBluetoothConnectionCallback();
            }
            this.mBluetoothConnectionCallbackExecutorMap.put(callback, executor);
        }
        return true;
    }

    private void registerBluetoothConnectionCallback() {
        this.mServiceLock.readLock().lock();
        try {
            try {
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            if (this.mService == null) {
                return;
            }
            this.mService.registerBluetoothConnectionCallback(this.mBluetoothConnectionCallback, this.mAttributionSource);
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerBluetoothConnectionCallbackIfNeeded() {
        synchronized (this.mBluetoothConnectionCallbackExecutorMap) {
            if (this.mBluetoothConnectionCallbackExecutorMap.isEmpty()) {
                return;
            }
            registerBluetoothConnectionCallback();
        }
    }

    @SystemApi
    public boolean unregisterBluetoothConnectionCallback(BluetoothConnectionCallback callback) {
        ReentrantReadWriteLock.ReadLock readLock;
        Log.d(TAG, "unregisterBluetoothConnectionCallback()");
        if (callback == null) {
            return false;
        }
        synchronized (this.mBluetoothConnectionCallbackExecutorMap) {
            if (!this.mBluetoothConnectionCallbackExecutorMap.containsKey(callback)) {
                return true;
            }
            this.mBluetoothConnectionCallbackExecutorMap.remove(callback);
            if (this.mBluetoothConnectionCallbackExecutorMap.isEmpty()) {
                this.mServiceLock.readLock().lock();
                try {
                    try {
                    } catch (RemoteException e) {
                        Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                        readLock = this.mServiceLock.readLock();
                    }
                    if (this.mService == null) {
                        return true;
                    }
                    this.mService.unregisterBluetoothConnectionCallback(this.mBluetoothConnectionCallback, this.mAttributionSource);
                    readLock = this.mServiceLock.readLock();
                    readLock.unlock();
                } finally {
                    this.mServiceLock.readLock().unlock();
                }
            }
            return true;
        }
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class BluetoothConnectionCallback {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public @interface DisconnectReason {
        }

        public void onDeviceConnected(BluetoothDevice device) {
        }

        public void onDeviceDisconnected(BluetoothDevice device, int reason) {
        }

        public static String disconnectReasonToString(int reason) {
            switch (reason) {
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_LOCAL_REQUEST /* 1100 */:
                    return "Local request";
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_REMOTE_REQUEST /* 1101 */:
                    return "Remote request";
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_LOCAL /* 1102 */:
                    return "Local error";
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_REMOTE /* 1103 */:
                    return "Remote error";
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_TIMEOUT /* 1104 */:
                    return "Timeout";
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_SECURITY /* 1105 */:
                    return "Security";
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_SYSTEM_POLICY /* 1106 */:
                    return "System policy";
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_RESOURCE_LIMIT_REACHED /* 1107 */:
                    return "Resource constrained";
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_CONNECTION_ALREADY_EXISTS /* 1108 */:
                    return "Connection already exists";
                case BluetoothStatusCodes.ERROR_DISCONNECT_REASON_BAD_PARAMETERS /* 1109 */:
                    return "Bad parameters";
                case Integer.MAX_VALUE:
                    return "Reason unknown";
                default:
                    return "Unrecognized disconnect reason: " + reason;
            }
        }
    }

    @SystemApi
    public int setPreferredAudioProfiles(BluetoothDevice device, Bundle modeToProfileBundle) {
        Log.d(TAG, "setPreferredAudioProfiles( " + modeToProfileBundle + ", " + device + ")");
        Objects.requireNonNull(modeToProfileBundle, "modeToProfileBundle must not be null");
        Objects.requireNonNull(device, "device must not be null");
        if (!checkBluetoothAddress(getAddress())) {
            throw new IllegalArgumentException("device cannot have an invalid address");
        }
        if (!modeToProfileBundle.containsKey(AUDIO_MODE_OUTPUT_ONLY) && !modeToProfileBundle.containsKey(AUDIO_MODE_DUPLEX)) {
            throw new IllegalArgumentException("Bundle does not contain a key AUDIO_MODE_OUTPUT_ONLY or AUDIO_MODE_DUPLEX");
        }
        if (modeToProfileBundle.containsKey(AUDIO_MODE_OUTPUT_ONLY) && modeToProfileBundle.getInt(AUDIO_MODE_OUTPUT_ONLY) != 2 && modeToProfileBundle.getInt(AUDIO_MODE_OUTPUT_ONLY) != 22) {
            throw new IllegalArgumentException("Key AUDIO_MODE_OUTPUT_ONLY has an invalid value: " + modeToProfileBundle.getInt(AUDIO_MODE_OUTPUT_ONLY));
        }
        if (modeToProfileBundle.containsKey(AUDIO_MODE_DUPLEX) && modeToProfileBundle.getInt(AUDIO_MODE_DUPLEX) != 1 && modeToProfileBundle.getInt(AUDIO_MODE_DUPLEX) != 22) {
            throw new IllegalArgumentException("Key AUDIO_MODE_DUPLEX has an invalid value: " + modeToProfileBundle.getInt(AUDIO_MODE_DUPLEX));
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.setPreferredAudioProfiles(device, modeToProfileBundle, this.mAttributionSource);
                }
                return 1;
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                throw e.rethrowAsRuntimeException();
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public Bundle getPreferredAudioProfiles(BluetoothDevice device) {
        Log.d(TAG, "getPreferredAudioProfiles(" + device + ")");
        Objects.requireNonNull(device, "device cannot be null");
        if (!checkBluetoothAddress(device.getAddress())) {
            throw new IllegalArgumentException("device cannot have an invalid address");
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.getPreferredAudioProfiles(device, this.mAttributionSource);
                }
                this.mServiceLock.readLock().unlock();
                return Bundle.EMPTY;
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                throw e.rethrowAsRuntimeException();
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    @SystemApi
    public int notifyActiveDeviceChangeApplied(BluetoothDevice device) {
        Log.d(TAG, "notifyActiveDeviceChangeApplied(" + device + ")");
        Objects.requireNonNull(device, "device cannot be null");
        if (!checkBluetoothAddress(device.getAddress())) {
            throw new IllegalArgumentException("device cannot have an invalid address");
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.notifyActiveDeviceChangeApplied(device, this.mAttributionSource);
                }
                this.mServiceLock.readLock().unlock();
                return Integer.MAX_VALUE;
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                throw e.rethrowAsRuntimeException();
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    /* renamed from: android.bluetooth.BluetoothAdapter$10, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    class AnonymousClass10 extends IBluetoothPreferredAudioProfilesCallback.Stub {
        AnonymousClass10() {
        }

        @Override // android.bluetooth.IBluetoothPreferredAudioProfilesCallback
        public void onPreferredAudioProfilesChanged(final BluetoothDevice device, final Bundle preferredAudioProfiles, final int status) {
            for (Map.Entry<PreferredAudioProfilesChangedCallback, Executor> callbackExecutorEntry : BluetoothAdapter.this.mAudioProfilesChangedCallbackExecutorMap.entrySet()) {
                final PreferredAudioProfilesChangedCallback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$10$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothAdapter.PreferredAudioProfilesChangedCallback.this.onPreferredAudioProfilesChanged(device, preferredAudioProfiles, status);
                    }
                });
            }
        }
    }

    @SystemApi
    public int registerPreferredAudioProfilesChangedCallback(Executor executor, PreferredAudioProfilesChangedCallback callback) {
        Log.d(TAG, "registerPreferredAudioProfilesChangedCallback()");
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        synchronized (this.mAudioProfilesChangedCallbackExecutorMap) {
            if (this.mAudioProfilesChangedCallbackExecutorMap.isEmpty()) {
                int serviceCallStatus = Integer.MAX_VALUE;
                this.mServiceLock.readLock().lock();
                try {
                    try {
                        if (this.mService != null) {
                            serviceCallStatus = this.mService.registerPreferredAudioProfilesChangedCallback(this.mPreferredAudioProfilesChangedCallback, this.mAttributionSource);
                        }
                        if (serviceCallStatus != 0) {
                            return serviceCallStatus;
                        }
                    } catch (RemoteException e) {
                        throw e.rethrowAsRuntimeException();
                    }
                } finally {
                    this.mServiceLock.readLock().unlock();
                }
            }
            if (this.mAudioProfilesChangedCallbackExecutorMap.containsKey(callback)) {
                throw new IllegalArgumentException("This callback has already been registered");
            }
            this.mAudioProfilesChangedCallbackExecutorMap.put(callback, executor);
            return 0;
        }
    }

    @SystemApi
    public int unregisterPreferredAudioProfilesChangedCallback(PreferredAudioProfilesChangedCallback callback) {
        Log.d(TAG, "unregisterPreferredAudioProfilesChangedCallback()");
        Objects.requireNonNull(callback, "callback cannot be null");
        synchronized (this.mAudioProfilesChangedCallbackExecutorMap) {
            if (this.mAudioProfilesChangedCallbackExecutorMap.remove(callback) == null) {
                throw new IllegalArgumentException("This callback has not been registered");
            }
        }
        if (!this.mAudioProfilesChangedCallbackExecutorMap.isEmpty()) {
            return 0;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.unregisterPreferredAudioProfilesChangedCallback(this.mPreferredAudioProfilesChangedCallback, this.mAttributionSource);
                }
                this.mServiceLock.readLock().unlock();
                return Integer.MAX_VALUE;
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    /* renamed from: android.bluetooth.BluetoothAdapter$11, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    class AnonymousClass11 extends IBluetoothQualityReportReadyCallback.Stub {
        AnonymousClass11() {
        }

        @Override // android.bluetooth.IBluetoothQualityReportReadyCallback
        public void onBluetoothQualityReportReady(final BluetoothDevice device, final BluetoothQualityReport bluetoothQualityReport, final int status) {
            for (Map.Entry<BluetoothQualityReportReadyCallback, Executor> callbackExecutorEntry : BluetoothAdapter.this.mBluetoothQualityReportReadyCallbackExecutorMap.entrySet()) {
                final BluetoothQualityReportReadyCallback callback = callbackExecutorEntry.getKey();
                Executor executor = callbackExecutorEntry.getValue();
                executor.execute(new Runnable() { // from class: android.bluetooth.BluetoothAdapter$11$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BluetoothAdapter.BluetoothQualityReportReadyCallback.this.onBluetoothQualityReportReady(device, bluetoothQualityReport, status);
                    }
                });
            }
        }
    }

    @SystemApi
    public int registerBluetoothQualityReportReadyCallback(Executor executor, BluetoothQualityReportReadyCallback callback) {
        Log.d(TAG, "registerBluetoothQualityReportReadyCallback()");
        Objects.requireNonNull(executor, "executor cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        synchronized (this.mBluetoothQualityReportReadyCallbackExecutorMap) {
            if (this.mBluetoothQualityReportReadyCallbackExecutorMap.isEmpty()) {
                int serviceCallStatus = Integer.MAX_VALUE;
                this.mServiceLock.readLock().lock();
                try {
                    try {
                        if (this.mService != null) {
                            serviceCallStatus = this.mService.registerBluetoothQualityReportReadyCallback(this.mBluetoothQualityReportReadyCallback, this.mAttributionSource);
                        }
                        if (serviceCallStatus != 0) {
                            return serviceCallStatus;
                        }
                    } catch (RemoteException e) {
                        throw e.rethrowAsRuntimeException();
                    }
                } finally {
                    this.mServiceLock.readLock().unlock();
                }
            }
            if (this.mBluetoothQualityReportReadyCallbackExecutorMap.containsKey(callback)) {
                throw new IllegalArgumentException("This callback has already been registered");
            }
            this.mBluetoothQualityReportReadyCallbackExecutorMap.put(callback, executor);
            return 0;
        }
    }

    @SystemApi
    public int unregisterBluetoothQualityReportReadyCallback(BluetoothQualityReportReadyCallback callback) {
        Log.d(TAG, "unregisterBluetoothQualityReportReadyCallback()");
        Objects.requireNonNull(callback, "callback cannot be null");
        synchronized (this.mBluetoothQualityReportReadyCallbackExecutorMap) {
            if (this.mBluetoothQualityReportReadyCallbackExecutorMap.remove(callback) == null) {
                throw new IllegalArgumentException("This callback has not been registered");
            }
        }
        if (!this.mBluetoothQualityReportReadyCallbackExecutorMap.isEmpty()) {
            return 0;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.unregisterBluetoothQualityReportReadyCallback(this.mBluetoothQualityReportReadyCallback, this.mAttributionSource);
                }
                this.mServiceLock.readLock().unlock();
                return Integer.MAX_VALUE;
            } catch (RemoteException e) {
                throw e.rethrowAsRuntimeException();
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public static int priorityToConnectionPolicy(int priority) {
        switch (priority) {
            case -1:
                return -1;
            case 0:
                return 0;
            case 100:
                return 100;
            case 1000:
                return 100;
            default:
                Log.e(TAG, "setPriority: Invalid priority: " + priority);
                return -1;
        }
    }

    public static int connectionPolicyToPriority(int connectionPolicy) {
        switch (connectionPolicy) {
            case -1:
                return -1;
            case 0:
                return 0;
            case 100:
                return 100;
            default:
                return -1;
        }
    }

    @SystemApi
    public int setBluetoothHciSnoopLoggingMode(int mode) {
        if (mode != 0 && mode != 1 && mode != 2) {
            throw new IllegalArgumentException("Invalid Bluetooth HCI snoop log mode param value");
        }
        try {
            return this.mManagerService.setBtHciSnoopLogMode(mode);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return Integer.MAX_VALUE;
        }
    }

    @SystemApi
    public int getBluetoothHciSnoopLoggingMode() {
        try {
            return this.mManagerService.getBtHciSnoopLogMode();
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return 0;
        }
    }

    @SystemApi
    public boolean isAutoOnSupported() {
        try {
            return this.mManagerService.isAutoOnSupported();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public boolean isAutoOnEnabled() {
        try {
            return this.mManagerService.isAutoOnEnabled();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void setAutoOnEnabled(boolean status) {
        try {
            this.mManagerService.setAutoOnEnabled(status);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public int getOffloadedTransportDiscoveryDataScanSupported() {
        if (!getLeAccess()) {
            return 1;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mService != null) {
                    return this.mService.getOffloadedTransportDiscoveryDataScanSupported(this.mAttributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return Integer.MAX_VALUE;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    private static boolean checkOplusPermission(String permission, int pid, int uid) {
        if (permission == null) {
            return true;
        }
        try {
            Class<?> serviceManager = Class.forName("android.os.ServiceManager");
            Method getService = serviceManager.getDeclaredMethod("getService", String.class);
            getService.setAccessible(true);
            Object serviceManagerObject = serviceManager.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            IBinder permisisonBinder = (IBinder) getService.invoke(serviceManagerObject, "security_permission");
            Class<?> stub = Class.forName("android.os.ISecurityPermissionService$Stub");
            Method asInterface = stub.getDeclaredMethod("asInterface", IBinder.class);
            asInterface.setAccessible(true);
            Class<?> permissionController = Class.forName("android.os.ISecurityPermissionService");
            Method checkPermission = permissionController.getDeclaredMethod("checkOplusPermission", String.class, Integer.TYPE, Integer.TYPE);
            checkPermission.setAccessible(true);
            Object permissionControllerObject = asInterface.invoke(null, permisisonBinder);
            Boolean ret = (Boolean) checkPermission.invoke(permissionControllerObject, permission, Integer.valueOf(pid), Integer.valueOf(uid));
            if (ret != null) {
                try {
                } catch (Exception e) {
                    ex = e;
                    Log.e(TAG, "Exception in checkPermission: ", ex);
                    return true;
                }
                try {
                    Log.d(TAG, "checkPermission: " + permission + ", pid=" + pid + ", uid=" + uid + ", ret=" + ret);
                    return ret.booleanValue();
                } catch (Exception e2) {
                    ex = e2;
                    Log.e(TAG, "Exception in checkPermission: ", ex);
                    return true;
                }
            }
            return true;
        } catch (Exception e3) {
            ex = e3;
        }
    }
}
