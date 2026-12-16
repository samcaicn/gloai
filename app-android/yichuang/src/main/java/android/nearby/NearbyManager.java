package android.nearby;

import android.annotation.SystemApi;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import android.nearby.FastPairDevice;
import android.nearby.IBroadcastListener;
import android.nearby.IScanListener;
import android.nearby.NearbyManager;
import android.nearby.aidl.IOffloadCallback;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class NearbyManager {
    public static final String FAST_PAIR_SCAN_ENABLED = "fast_pair_scan_enabled";
    private static final int POWERED_OFF_FINDING_EID_LENGTH = 20;
    public static final int POWERED_OFF_FINDING_MODE_DISABLED = 1;
    public static final int POWERED_OFF_FINDING_MODE_ENABLED = 2;
    public static final int POWERED_OFF_FINDING_MODE_UNSUPPORTED = 0;
    private static final String POWER_OFF_FINDING_SUPPORTED_PROPERTY = "ro.bluetooth.finder.supported";
    private static final String TAG = "NearbyManager";
    private final Context mContext;
    private final INearbyManager mService;
    private static final WeakHashMap<ScanCallback, WeakReference<ScanListenerTransport>> sScanListeners = new WeakHashMap<>();
    private static final WeakHashMap<BroadcastCallback, WeakReference<BroadcastListenerTransport>> sBroadcastListeners = new WeakHashMap<>();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface PoweredOffFindingMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface ScanStatus {
        public static final int ERROR = 2;
        public static final int SUCCESS = 1;
        public static final int UNKNOWN = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NearbyManager(Context context, INearbyManager service) {
        Objects.requireNonNull(context);
        Objects.requireNonNull(service);
        this.mContext = context;
        this.mService = service;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static NearbyDevice toClientNearbyDevice(NearbyDeviceParcelable nearbyDeviceParcelable, int scanType) {
        if (scanType == 1) {
            return new FastPairDevice.Builder().setName(nearbyDeviceParcelable.getName()).addMedium(nearbyDeviceParcelable.getMedium()).setRssi(nearbyDeviceParcelable.getRssi()).setTxPower(nearbyDeviceParcelable.getTxPower()).setModelId(nearbyDeviceParcelable.getFastPairModelId()).setBluetoothAddress(nearbyDeviceParcelable.getBluetoothAddress()).setData(nearbyDeviceParcelable.getData()).build();
        }
        if (scanType == 2) {
            PresenceDevice presenceDevice = nearbyDeviceParcelable.getPresenceDevice();
            if (presenceDevice == null) {
                Log.e(TAG, "Cannot find any Presence device in discovered NearbyDeviceParcelable");
            }
            return presenceDevice;
        }
        return null;
    }

    public int startScan(ScanRequest scanRequest, Executor executor, ScanCallback scanCallback) {
        Objects.requireNonNull(scanRequest, "scanRequest must not be null");
        Objects.requireNonNull(scanCallback, "scanCallback must not be null");
        Objects.requireNonNull(executor, "executor must not be null");
        try {
            synchronized (sScanListeners) {
                WeakReference<ScanListenerTransport> reference = sScanListeners.get(scanCallback);
                ScanListenerTransport transport = reference != null ? reference.get() : null;
                if (transport == null) {
                    transport = new ScanListenerTransport(scanRequest.getScanType(), scanCallback, executor);
                } else {
                    Preconditions.checkState(transport.isRegistered());
                    transport.setExecutor(executor);
                }
                int status = this.mService.registerScanListener(scanRequest, transport, this.mContext.getPackageName(), this.mContext.getAttributionTag());
                if (status != 1) {
                    return status;
                }
                sScanListeners.put(scanCallback, new WeakReference<>(transport));
                return 1;
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void stopScan(ScanCallback scanCallback) {
        Preconditions.checkArgument(scanCallback != null, "invalid null scanCallback");
        try {
            synchronized (sScanListeners) {
                WeakReference<ScanListenerTransport> reference = sScanListeners.remove(scanCallback);
                ScanListenerTransport transport = reference != null ? reference.get() : null;
                if (transport != null) {
                    transport.unregister();
                    this.mService.unregisterScanListener(transport, this.mContext.getPackageName(), this.mContext.getAttributionTag());
                } else {
                    Log.e(TAG, "Cannot stop scan with this callback because it is never registered.");
                }
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void startBroadcast(BroadcastRequest broadcastRequest, Executor executor, BroadcastCallback callback) {
        try {
            synchronized (sBroadcastListeners) {
                WeakReference<BroadcastListenerTransport> reference = sBroadcastListeners.get(callback);
                BroadcastListenerTransport transport = reference != null ? reference.get() : null;
                if (transport == null) {
                    transport = new BroadcastListenerTransport(callback, executor);
                } else {
                    Preconditions.checkState(transport.isRegistered());
                    transport.setExecutor(executor);
                }
                this.mService.startBroadcast(new BroadcastRequestParcelable(broadcastRequest), transport, this.mContext.getPackageName(), this.mContext.getAttributionTag());
                sBroadcastListeners.put(callback, new WeakReference<>(transport));
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void stopBroadcast(BroadcastCallback callback) {
        try {
            synchronized (sBroadcastListeners) {
                WeakReference<BroadcastListenerTransport> reference = sBroadcastListeners.remove(callback);
                BroadcastListenerTransport transport = reference != null ? reference.get() : null;
                if (transport != null) {
                    transport.unregister();
                    this.mService.stopBroadcast(transport, this.mContext.getPackageName(), this.mContext.getAttributionTag());
                } else {
                    Log.e(TAG, "Cannot stop broadcast with this callback because it is never registered.");
                }
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void queryOffloadCapability(Executor executor, Consumer<OffloadCapability> callback) {
        Objects.requireNonNull(executor);
        Objects.requireNonNull(callback);
        try {
            this.mService.queryOffloadCapability(new OffloadTransport(executor, callback));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class OffloadTransport extends IOffloadCallback.Stub {
        volatile Consumer<OffloadCapability> mConsumer;
        private final Executor mExecutor;

        OffloadTransport(Executor executor, Consumer<OffloadCapability> consumer) {
            Preconditions.checkArgument(executor != null, "illegal null executor");
            Preconditions.checkArgument(consumer != null, "illegal null consumer");
            this.mExecutor = executor;
            this.mConsumer = consumer;
        }

        @Override // android.nearby.aidl.IOffloadCallback
        public void onQueryComplete(final OffloadCapability capability) {
            this.mExecutor.execute(new Runnable() { // from class: android.nearby.NearbyManager$OffloadTransport$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NearbyManager.OffloadTransport.this.lambda$onQueryComplete$0(capability);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onQueryComplete$0(OffloadCapability capability) {
            if (this.mConsumer != null) {
                this.mConsumer.accept(capability);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class ScanListenerTransport extends IScanListener.Stub {
        private Executor mExecutor;
        private volatile ScanCallback mScanCallback;
        private int mScanType;

        ScanListenerTransport(int scanType, ScanCallback scanCallback, Executor executor) {
            Preconditions.checkArgument(scanCallback != null, "invalid null callback");
            Preconditions.checkState(ScanRequest.isValidScanType(scanType), "invalid scan type : " + scanType + ", scan type must be one of ScanRequest#SCAN_TYPE_");
            this.mScanType = scanType;
            this.mScanCallback = scanCallback;
            this.mExecutor = executor;
        }

        void setExecutor(Executor executor) {
            Preconditions.checkArgument(executor != null, "invalid null executor");
            this.mExecutor = executor;
        }

        boolean isRegistered() {
            return this.mScanCallback != null;
        }

        void unregister() {
            this.mScanCallback = null;
        }

        @Override // android.nearby.IScanListener
        public void onDiscovered(final NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException {
            this.mExecutor.execute(new Runnable() { // from class: android.nearby.NearbyManager$ScanListenerTransport$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    NearbyManager.ScanListenerTransport.this.lambda$onDiscovered$0(nearbyDeviceParcelable);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDiscovered$0(NearbyDeviceParcelable nearbyDeviceParcelable) {
            NearbyDevice nearbyDevice = NearbyManager.toClientNearbyDevice(nearbyDeviceParcelable, this.mScanType);
            if (this.mScanCallback != null && nearbyDevice != null) {
                this.mScanCallback.onDiscovered(nearbyDevice);
            }
        }

        @Override // android.nearby.IScanListener
        public void onUpdated(final NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException {
            this.mExecutor.execute(new Runnable() { // from class: android.nearby.NearbyManager$ScanListenerTransport$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NearbyManager.ScanListenerTransport.this.lambda$onUpdated$1(nearbyDeviceParcelable);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUpdated$1(NearbyDeviceParcelable nearbyDeviceParcelable) {
            NearbyDevice nearbyDevice = NearbyManager.toClientNearbyDevice(nearbyDeviceParcelable, this.mScanType);
            if (this.mScanCallback != null && nearbyDevice != null) {
                this.mScanCallback.onUpdated(NearbyManager.toClientNearbyDevice(nearbyDeviceParcelable, this.mScanType));
            }
        }

        @Override // android.nearby.IScanListener
        public void onLost(final NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException {
            this.mExecutor.execute(new Runnable() { // from class: android.nearby.NearbyManager$ScanListenerTransport$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    NearbyManager.ScanListenerTransport.this.lambda$onLost$2(nearbyDeviceParcelable);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLost$2(NearbyDeviceParcelable nearbyDeviceParcelable) {
            NearbyDevice nearbyDevice = NearbyManager.toClientNearbyDevice(nearbyDeviceParcelable, this.mScanType);
            if (this.mScanCallback != null && nearbyDevice != null) {
                this.mScanCallback.onLost(NearbyManager.toClientNearbyDevice(nearbyDeviceParcelable, this.mScanType));
            }
        }

        @Override // android.nearby.IScanListener
        public void onError(final int errorCode) {
            this.mExecutor.execute(new Runnable() { // from class: android.nearby.NearbyManager$ScanListenerTransport$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    NearbyManager.ScanListenerTransport.this.lambda$onError$3(errorCode);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$3(int errorCode) {
            if (this.mScanCallback != null) {
                this.mScanCallback.onError(errorCode);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class BroadcastListenerTransport extends IBroadcastListener.Stub {
        private volatile BroadcastCallback mBroadcastCallback;
        private Executor mExecutor;

        BroadcastListenerTransport(BroadcastCallback broadcastCallback, Executor executor) {
            this.mBroadcastCallback = broadcastCallback;
            this.mExecutor = executor;
        }

        void setExecutor(Executor executor) {
            Preconditions.checkArgument(executor != null, "invalid null executor");
            this.mExecutor = executor;
        }

        boolean isRegistered() {
            return this.mBroadcastCallback != null;
        }

        void unregister() {
            this.mBroadcastCallback = null;
        }

        @Override // android.nearby.IBroadcastListener
        public void onStatusChanged(final int status) {
            this.mExecutor.execute(new Runnable() { // from class: android.nearby.NearbyManager$BroadcastListenerTransport$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NearbyManager.BroadcastListenerTransport.this.lambda$onStatusChanged$0(status);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStatusChanged$0(int status) {
            if (this.mBroadcastCallback != null) {
                this.mBroadcastCallback.onStatusChanged(status);
            }
        }
    }

    public static boolean getFastPairScanEnabled(Context context) {
        int enabled = Settings.Secure.getInt(context.getContentResolver(), FAST_PAIR_SCAN_ENABLED, 0);
        return enabled != 0;
    }

    public static void setFastPairScanEnabled(Context context, boolean z) {
        Settings.Secure.putInt(context.getContentResolver(), FAST_PAIR_SCAN_ENABLED, z ? 1 : 0);
        Log.v(TAG, String.format("successfully %s Fast Pair scan", z ? "enables" : "disables"));
    }

    public void setPoweredOffFindingEphemeralIds(List<byte[]> eids) {
        Objects.requireNonNull(eids);
        if (!isPoweredOffFindingSupported()) {
            throw new UnsupportedOperationException("Powered off finding is not supported on this device");
        }
        List<PoweredOffFindingEphemeralId> ephemeralIdList = eids.stream().map(new Function() { // from class: android.nearby.NearbyManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return NearbyManager.lambda$setPoweredOffFindingEphemeralIds$0((byte[]) obj);
            }
        }).toList();
        try {
            this.mService.setPoweredOffFindingEphemeralIds(ephemeralIdList);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ PoweredOffFindingEphemeralId lambda$setPoweredOffFindingEphemeralIds$0(byte[] eid) {
        Preconditions.checkArgument(eid.length == 20);
        PoweredOffFindingEphemeralId ephemeralId = new PoweredOffFindingEphemeralId();
        ephemeralId.bytes = eid;
        return ephemeralId;
    }

    public void setPoweredOffFindingMode(int poweredOffFindingMode) {
        Preconditions.checkArgument(poweredOffFindingMode == 2 || poweredOffFindingMode == 1, "invalid poweredOffFindingMode");
        if (!isPoweredOffFindingSupported()) {
            throw new UnsupportedOperationException("Powered off finding is not supported on this device");
        }
        if (poweredOffFindingMode == 2) {
            Preconditions.checkState(areLocationAndBluetoothEnabled(), "Location services and Bluetooth must be on");
        }
        try {
            this.mService.setPoweredOffModeEnabled(poweredOffFindingMode == 2);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getPoweredOffFindingMode() {
        if (!isPoweredOffFindingSupported()) {
            return 0;
        }
        try {
            return this.mService.getPoweredOffModeEnabled() ? 2 : 1;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private boolean isPoweredOffFindingSupported() {
        return Boolean.parseBoolean(SystemProperties.get(POWER_OFF_FINDING_SUPPORTED_PROPERTY));
    }

    private boolean areLocationAndBluetoothEnabled() {
        return ((BluetoothManager) this.mContext.getSystemService(BluetoothManager.class)).getAdapter().isEnabled() && ((LocationManager) this.mContext.getSystemService(LocationManager.class)).isLocationEnabled();
    }
}
