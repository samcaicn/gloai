package android.bluetooth.le;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothUuid;
import android.bluetooth.IBluetoothGatt;
import android.bluetooth.le.AdvertisingSetParameters;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.bluetooth.le.IAdvertisingSetCallback;
import android.content.AttributionSource;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ParcelUuid;
import android.os.RemoteException;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothLeAdvertiser {
    private static final int FLAGS_FIELD_BYTES = 3;
    private static final int MANUFACTURER_SPECIFIC_DATA_LENGTH = 2;
    private static final int MAX_LEGACY_ADVERTISING_DATA_BYTES = 31;
    private static final int OVERHEAD_BYTES_PER_FIELD = 2;
    private static final String TAG = "BluetoothLeAdvertiser";
    private final AttributionSource mAttributionSource;
    private final BluetoothAdapter mBluetoothAdapter;
    private final Map<AdvertiseCallback, AdvertisingSetCallback> mLegacyAdvertisers = new HashMap();
    private final Map<AdvertisingSetCallback, IAdvertisingSetCallback> mCallbackWrappers = Collections.synchronizedMap(new HashMap());
    private final Map<Integer, AdvertisingSet> mAdvertisingSets = Collections.synchronizedMap(new HashMap());
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    public BluetoothLeAdvertiser(BluetoothAdapter bluetoothAdapter) {
        this.mBluetoothAdapter = (BluetoothAdapter) Objects.requireNonNull(bluetoothAdapter);
        this.mAttributionSource = this.mBluetoothAdapter.getAttributionSource();
    }

    public void startAdvertising(AdvertiseSettings settings, AdvertiseData advertiseData, AdvertiseCallback callback) {
        startAdvertising(settings, advertiseData, null, callback);
    }

    public void startAdvertising(AdvertiseSettings settings, AdvertiseData advertiseData, AdvertiseData scanResponse, AdvertiseCallback callback) {
        int duration;
        synchronized (this.mLegacyAdvertisers) {
            try {
                try {
                    BluetoothLeUtils.checkAdapterStateOn(this.mBluetoothAdapter);
                    if (callback == null) {
                        throw new IllegalArgumentException("callback cannot be null");
                    }
                    boolean isConnectable = settings.isConnectable();
                    boolean isDiscoverable = settings.isDiscoverable();
                    int i = 1;
                    boolean hasFlags = isConnectable && isDiscoverable;
                    if (totalBytes(advertiseData, hasFlags) <= 31 && totalBytes(scanResponse, false) <= 31) {
                        if (this.mLegacyAdvertisers.containsKey(callback)) {
                            postStartFailure(callback, 3);
                            return;
                        }
                        AdvertisingSetParameters.Builder parameters = new AdvertisingSetParameters.Builder();
                        if (settings.isSenselessAdv()) {
                            parameters.setIsSenselessAdv(true);
                            if (settings.getMode() == 3) {
                                parameters.setInterval(32);
                            }
                        }
                        parameters.setLegacyMode(true);
                        parameters.setConnectable(isConnectable);
                        parameters.setDiscoverable(isDiscoverable);
                        parameters.setScannable(true);
                        parameters.setOwnAddressType(settings.getOwnAddressType());
                        if (settings.getMode() == 0) {
                            parameters.setInterval(AdvertisingSetParameters.INTERVAL_HIGH);
                        } else if (settings.getMode() == 1) {
                            parameters.setInterval(400);
                        } else if (settings.getMode() == 2) {
                            parameters.setInterval(160);
                        }
                        if (settings.getTxPowerLevel() == 0) {
                            Log.d(TAG, "TxPower == ADVERTISE_TX_POWER_ULTRA_LOW");
                            parameters.setTxPowerLevel(-21);
                        } else if (settings.getTxPowerLevel() == 1) {
                            Log.d(TAG, "TxPower == ADVERTISE_TX_POWER_LOW");
                            parameters.setTxPowerLevel(-15);
                        } else if (settings.getTxPowerLevel() == 2) {
                            Log.d(TAG, "TxPower == ADVERTISE_TX_POWER_MEDIUM");
                            parameters.setTxPowerLevel(-7);
                        } else if (settings.getTxPowerLevel() == 3) {
                            Log.d(TAG, "TxPower == ADVERTISE_TX_POWER_HIGH");
                            parameters.setTxPowerLevel(1);
                        } else if (settings.getTxPowerLevel() == 4) {
                            Log.d(TAG, "start minimum advertising");
                            parameters.setTxPowerLevel(-28);
                        }
                        int timeoutMillis = settings.getTimeout();
                        if (timeoutMillis <= 0) {
                            duration = 0;
                        } else {
                            if (timeoutMillis >= 10) {
                                i = timeoutMillis / 10;
                            }
                            int duration2 = i;
                            duration = duration2;
                        }
                        AdvertisingSetCallback wrapped = wrapOldCallback(callback, settings);
                        this.mLegacyAdvertisers.put(callback, wrapped);
                        startAdvertisingSet(parameters.build(), advertiseData, scanResponse, null, null, duration, 0, wrapped);
                        return;
                    }
                    postStartFailure(callback, 1);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    AdvertisingSetCallback wrapOldCallback(final AdvertiseCallback callback, final AdvertiseSettings settings) {
        return new AdvertisingSetCallback() { // from class: android.bluetooth.le.BluetoothLeAdvertiser.1
            @Override // android.bluetooth.le.AdvertisingSetCallback
            public void onAdvertisingSetStarted(AdvertisingSet advertisingSet, int txPower, int status) {
                if (status != 0) {
                    BluetoothLeAdvertiser.this.postStartFailure(callback, status);
                } else {
                    BluetoothLeAdvertiser.this.postStartSuccess(callback, settings);
                }
            }

            @Override // android.bluetooth.le.AdvertisingSetCallback
            public void onAdvertisingEnabled(AdvertisingSet advertisingSet, boolean enabled, int status) {
                if (enabled) {
                    Log.e(BluetoothLeAdvertiser.TAG, "Legacy advertiser should be only disabled on timeout, but was enabled!");
                } else {
                    BluetoothLeAdvertiser.this.stopAdvertising(callback);
                }
            }
        };
    }

    public void stopAdvertising(AdvertiseCallback callback) {
        synchronized (this.mLegacyAdvertisers) {
            try {
                if (callback == null) {
                    throw new IllegalArgumentException("callback cannot be null");
                }
                AdvertisingSetCallback wrapper = this.mLegacyAdvertisers.get(callback);
                if (wrapper == null) {
                    return;
                }
                stopAdvertisingSet(wrapper);
                this.mLegacyAdvertisers.remove(callback);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void startAdvertisingSet(AdvertisingSetParameters parameters, AdvertiseData advertiseData, AdvertiseData scanResponse, PeriodicAdvertisingParameters periodicParameters, AdvertiseData periodicData, AdvertisingSetCallback callback) {
        startAdvertisingSet(parameters, advertiseData, scanResponse, periodicParameters, periodicData, 0, 0, callback, new Handler(Looper.getMainLooper()));
    }

    public void startAdvertisingSet(AdvertisingSetParameters parameters, AdvertiseData advertiseData, AdvertiseData scanResponse, PeriodicAdvertisingParameters periodicParameters, AdvertiseData periodicData, AdvertisingSetCallback callback, Handler handler) {
        startAdvertisingSet(parameters, advertiseData, scanResponse, periodicParameters, periodicData, 0, 0, callback, handler);
    }

    public void startAdvertisingSet(AdvertisingSetParameters parameters, AdvertiseData advertiseData, AdvertiseData scanResponse, PeriodicAdvertisingParameters periodicParameters, AdvertiseData periodicData, int duration, int maxExtendedAdvertisingEvents, AdvertisingSetCallback callback) {
        startAdvertisingSet(parameters, advertiseData, scanResponse, periodicParameters, periodicData, duration, maxExtendedAdvertisingEvents, callback, new Handler(Looper.getMainLooper()));
    }

    public void startAdvertisingSet(AdvertisingSetParameters parameters, AdvertiseData advertiseData, AdvertiseData scanResponse, PeriodicAdvertisingParameters periodicParameters, AdvertiseData periodicData, int duration, int maxExtendedAdvertisingEvents, AdvertisingSetCallback callback, Handler handler) {
        startAdvertisingSet(parameters, advertiseData, scanResponse, periodicParameters, periodicData, duration, maxExtendedAdvertisingEvents, null, callback, handler);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00b7, code lost:
    
        if (r29 > 255) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b9, code lost:
    
        if (r29 == 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c1, code lost:
    
        if (r22.mBluetoothAdapter.isLePeriodicAdvertisingSupported() == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00cb, code lost:
    
        throw new java.lang.IllegalArgumentException("Can't use maxExtendedAdvertisingEvents with controller that don't support LE Extended Advertising");
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00cc, code lost:
    
        if (r28 < 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d1, code lost:
    
        if (r28 > 65535) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d3, code lost:
    
        r18 = r22.mBluetoothAdapter.getBluetoothGatt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00dc, code lost:
    
        if (r18 != null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00de, code lost:
    
        android.util.Log.e(android.bluetooth.le.BluetoothLeAdvertiser.TAG, "Bluetooth GATT is null");
        postStartSetFailure(r32, r31, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e7, code lost:
    
        r5 = wrap(r31, r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f1, code lost:
    
        if (r22.mCallbackWrappers.putIfAbsent(r31, r5) != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f4, code lost:
    
        if (r30 != null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fb, code lost:
    
        r4 = r22.mAttributionSource;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00fd, code lost:
    
        r13 = android.bluetooth.le.BluetoothLeAdvertiser.TAG;
        r15 = r32;
        r14 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x011c, code lost:
    
        r18.startAdvertisingSet(r23, r24, r25, r26, r27, r28, r29, r0, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0120, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0123, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x013a, code lost:
    
        android.util.Log.e(r13, "Failed to start advertising set - ", r0);
        postStartSetFailure(r15, r14, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0143, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0121, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x012c, code lost:
    
        r22.mCallbackWrappers.remove(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0131, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0132, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0133, code lost:
    
        r13 = android.bluetooth.le.BluetoothLeAdvertiser.TAG;
        r15 = r32;
        r14 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0125, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0126, code lost:
    
        r14 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f7, code lost:
    
        r0 = r30.getServerIf();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x014b, code lost:
    
        throw new java.lang.IllegalArgumentException("callback instance already associated with advertising");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x016a, code lost:
    
        throw new java.lang.IllegalArgumentException("duration out of range: " + r28);
     */
    @android.annotation.SystemApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startAdvertisingSet(android.bluetooth.le.AdvertisingSetParameters r23, android.bluetooth.le.AdvertiseData r24, android.bluetooth.le.AdvertiseData r25, android.bluetooth.le.PeriodicAdvertisingParameters r26, android.bluetooth.le.AdvertiseData r27, int r28, int r29, android.bluetooth.BluetoothGattServer r30, android.bluetooth.le.AdvertisingSetCallback r31, android.os.Handler r32) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.bluetooth.le.BluetoothLeAdvertiser.startAdvertisingSet(android.bluetooth.le.AdvertisingSetParameters, android.bluetooth.le.AdvertiseData, android.bluetooth.le.AdvertiseData, android.bluetooth.le.PeriodicAdvertisingParameters, android.bluetooth.le.AdvertiseData, int, int, android.bluetooth.BluetoothGattServer, android.bluetooth.le.AdvertisingSetCallback, android.os.Handler):void");
    }

    public void stopAdvertisingSet(AdvertisingSetCallback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("callback cannot be null");
        }
        IAdvertisingSetCallback wrapped = this.mCallbackWrappers.remove(callback);
        if (wrapped == null) {
            return;
        }
        IBluetoothGatt gatt = this.mBluetoothAdapter.getBluetoothGatt();
        if (gatt == null) {
            Log.e(TAG, "Bluetooth GATT is null");
            return;
        }
        try {
            gatt.stopAdvertisingSet(wrapped, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to stop advertising - ", e);
        }
    }

    public void cleanup() {
        this.mLegacyAdvertisers.clear();
        this.mCallbackWrappers.clear();
        this.mAdvertisingSets.clear();
    }

    private int totalBytes(AdvertiseData data, boolean isFlagsIncluded) {
        int length;
        if (data == null) {
            return 0;
        }
        int size = isFlagsIncluded ? 3 : 0;
        if (data.getServiceUuids() != null) {
            int num16BitUuids = 0;
            int num32BitUuids = 0;
            int num128BitUuids = 0;
            for (ParcelUuid uuid : data.getServiceUuids()) {
                if (BluetoothUuid.is16BitUuid(uuid)) {
                    num16BitUuids++;
                } else if (BluetoothUuid.is32BitUuid(uuid)) {
                    num32BitUuids++;
                } else {
                    num128BitUuids++;
                }
            }
            if (num16BitUuids != 0) {
                size += (num16BitUuids * 2) + 2;
            }
            if (num32BitUuids != 0) {
                size += (num32BitUuids * 4) + 2;
            }
            if (num128BitUuids != 0) {
                size += (num128BitUuids * 16) + 2;
            }
        }
        if (data.getServiceSolicitationUuids() != null) {
            int num16BitUuids2 = 0;
            int num32BitUuids2 = 0;
            int num128BitUuids2 = 0;
            for (ParcelUuid uuid2 : data.getServiceSolicitationUuids()) {
                if (BluetoothUuid.is16BitUuid(uuid2)) {
                    num16BitUuids2++;
                } else if (BluetoothUuid.is32BitUuid(uuid2)) {
                    num32BitUuids2++;
                } else {
                    num128BitUuids2++;
                }
            }
            if (num16BitUuids2 != 0) {
                size += (num16BitUuids2 * 2) + 2;
            }
            if (num32BitUuids2 != 0) {
                size += (num32BitUuids2 * 4) + 2;
            }
            if (num128BitUuids2 != 0) {
                size += (num128BitUuids2 * 16) + 2;
            }
        }
        for (TransportDiscoveryData transportDiscoveryData : data.getTransportDiscoveryData()) {
            size += transportDiscoveryData.totalBytes() + 2;
        }
        for (ParcelUuid uuid3 : data.getServiceData().keySet()) {
            int uuidLen = BluetoothUuid.uuidToBytes(uuid3).length;
            size += uuidLen + 2 + byteLength(data.getServiceData().get(uuid3));
        }
        for (int i = 0; i < data.getManufacturerSpecificData().size(); i++) {
            size += byteLength(data.getManufacturerSpecificData().valueAt(i)) + 4;
        }
        if (data.getIncludeTxPowerLevel()) {
            size += 3;
        }
        if (data.getIncludeDeviceName() && (length = this.mBluetoothAdapter.getNameLengthForAdvertise()) >= 0) {
            return size + length + 2;
        }
        return size;
    }

    private int byteLength(byte[] array) {
        if (array == null) {
            return 0;
        }
        return array.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.bluetooth.le.BluetoothLeAdvertiser$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public class AnonymousClass2 extends IAdvertisingSetCallback.Stub {
        final /* synthetic */ AdvertisingSetCallback val$callback;
        final /* synthetic */ Handler val$handler;

        AnonymousClass2(Handler handler, AdvertisingSetCallback advertisingSetCallback) {
            this.val$handler = handler;
            this.val$callback = advertisingSetCallback;
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onAdvertisingSetStarted(final IBinder gattBinder, final int advertiserId, final int txPower, final int status) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onAdvertisingSetStarted$0(status, advertisingSetCallback, gattBinder, advertiserId, txPower);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAdvertisingSetStarted$0(int status, AdvertisingSetCallback callback, IBinder gattBinder, int advertiserId, int txPower) {
            if (status != 0) {
                callback.onAdvertisingSetStarted(null, 0, status);
                BluetoothLeAdvertiser.this.mCallbackWrappers.remove(callback);
            } else {
                AdvertisingSet advertisingSet = new AdvertisingSet(IBluetoothGatt.Stub.asInterface(gattBinder), advertiserId, BluetoothLeAdvertiser.this.mBluetoothAdapter, BluetoothLeAdvertiser.this.mAttributionSource);
                BluetoothLeAdvertiser.this.mAdvertisingSets.put(Integer.valueOf(advertiserId), advertisingSet);
                callback.onAdvertisingSetStarted(advertisingSet, txPower, status);
            }
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onOwnAddressRead(final int advertiserId, final int addressType, final String address) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onOwnAddressRead$1(advertiserId, advertisingSetCallback, addressType, address);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOwnAddressRead$1(int advertiserId, AdvertisingSetCallback callback, int addressType, String address) {
            AdvertisingSet advertisingSet = (AdvertisingSet) BluetoothLeAdvertiser.this.mAdvertisingSets.get(Integer.valueOf(advertiserId));
            callback.onOwnAddressRead(advertisingSet, addressType, address);
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onAdvertisingSetStopped(final int advertiserId) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onAdvertisingSetStopped$2(advertiserId, advertisingSetCallback);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAdvertisingSetStopped$2(int advertiserId, AdvertisingSetCallback callback) {
            AdvertisingSet advertisingSet = (AdvertisingSet) BluetoothLeAdvertiser.this.mAdvertisingSets.get(Integer.valueOf(advertiserId));
            callback.onAdvertisingSetStopped(advertisingSet);
            BluetoothLeAdvertiser.this.mAdvertisingSets.remove(Integer.valueOf(advertiserId));
            BluetoothLeAdvertiser.this.mCallbackWrappers.remove(callback);
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onAdvertisingEnabled(final int advertiserId, final boolean enabled, final int status) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onAdvertisingEnabled$3(advertiserId, advertisingSetCallback, enabled, status);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAdvertisingEnabled$3(int advertiserId, AdvertisingSetCallback callback, boolean enabled, int status) {
            AdvertisingSet advertisingSet = (AdvertisingSet) BluetoothLeAdvertiser.this.mAdvertisingSets.get(Integer.valueOf(advertiserId));
            callback.onAdvertisingEnabled(advertisingSet, enabled, status);
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onAdvertisingDataSet(final int advertiserId, final int status) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onAdvertisingDataSet$4(advertiserId, advertisingSetCallback, status);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAdvertisingDataSet$4(int advertiserId, AdvertisingSetCallback callback, int status) {
            AdvertisingSet advertisingSet = (AdvertisingSet) BluetoothLeAdvertiser.this.mAdvertisingSets.get(Integer.valueOf(advertiserId));
            callback.onAdvertisingDataSet(advertisingSet, status);
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onScanResponseDataSet(final int advertiserId, final int status) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onScanResponseDataSet$5(advertiserId, advertisingSetCallback, status);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onScanResponseDataSet$5(int advertiserId, AdvertisingSetCallback callback, int status) {
            AdvertisingSet advertisingSet = (AdvertisingSet) BluetoothLeAdvertiser.this.mAdvertisingSets.get(Integer.valueOf(advertiserId));
            callback.onScanResponseDataSet(advertisingSet, status);
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onAdvertisingParametersUpdated(final int advertiserId, final int txPower, final int status) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onAdvertisingParametersUpdated$6(advertiserId, advertisingSetCallback, txPower, status);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAdvertisingParametersUpdated$6(int advertiserId, AdvertisingSetCallback callback, int txPower, int status) {
            AdvertisingSet advertisingSet = (AdvertisingSet) BluetoothLeAdvertiser.this.mAdvertisingSets.get(Integer.valueOf(advertiserId));
            callback.onAdvertisingParametersUpdated(advertisingSet, txPower, status);
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onPeriodicAdvertisingParametersUpdated(final int advertiserId, final int status) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onPeriodicAdvertisingParametersUpdated$7(advertiserId, advertisingSetCallback, status);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPeriodicAdvertisingParametersUpdated$7(int advertiserId, AdvertisingSetCallback callback, int status) {
            AdvertisingSet advertisingSet = (AdvertisingSet) BluetoothLeAdvertiser.this.mAdvertisingSets.get(Integer.valueOf(advertiserId));
            callback.onPeriodicAdvertisingParametersUpdated(advertisingSet, status);
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onPeriodicAdvertisingDataSet(final int advertiserId, final int status) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onPeriodicAdvertisingDataSet$8(advertiserId, advertisingSetCallback, status);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPeriodicAdvertisingDataSet$8(int advertiserId, AdvertisingSetCallback callback, int status) {
            AdvertisingSet advertisingSet = (AdvertisingSet) BluetoothLeAdvertiser.this.mAdvertisingSets.get(Integer.valueOf(advertiserId));
            callback.onPeriodicAdvertisingDataSet(advertisingSet, status);
        }

        @Override // android.bluetooth.le.IAdvertisingSetCallback
        public void onPeriodicAdvertisingEnabled(final int advertiserId, final boolean enable, final int status) {
            Handler handler = this.val$handler;
            final AdvertisingSetCallback advertisingSetCallback = this.val$callback;
            handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser$2$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    BluetoothLeAdvertiser.AnonymousClass2.this.lambda$onPeriodicAdvertisingEnabled$9(advertiserId, advertisingSetCallback, enable, status);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPeriodicAdvertisingEnabled$9(int advertiserId, AdvertisingSetCallback callback, boolean enable, int status) {
            AdvertisingSet advertisingSet = (AdvertisingSet) BluetoothLeAdvertiser.this.mAdvertisingSets.get(Integer.valueOf(advertiserId));
            callback.onPeriodicAdvertisingEnabled(advertisingSet, enable, status);
        }
    }

    IAdvertisingSetCallback wrap(AdvertisingSetCallback callback, Handler handler) {
        return new AnonymousClass2(handler, callback);
    }

    private void postStartSetFailure(Handler handler, final AdvertisingSetCallback callback, final int error) {
        handler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser.3
            @Override // java.lang.Runnable
            public void run() {
                callback.onAdvertisingSetStarted(null, 0, error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postStartFailure(final AdvertiseCallback callback, final int error) {
        this.mHandler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser.4
            @Override // java.lang.Runnable
            public void run() {
                callback.onStartFailure(error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postStartSuccess(final AdvertiseCallback callback, final AdvertiseSettings settings) {
        this.mHandler.post(new Runnable() { // from class: android.bluetooth.le.BluetoothLeAdvertiser.5
            @Override // java.lang.Runnable
            public void run() {
                callback.onStartSuccess(settings);
            }
        });
    }
}
