package android.bluetooth;

import android.bluetooth.IBluetoothGattCallback;
import android.content.AttributionSource;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.os.Handler;
import android.os.IBinder;
import android.os.ParcelUuid;
import android.os.RemoteException;
import android.util.Log;
import com.android.bluetooth.flags.Flags;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothGatt implements BluetoothProfile {
    static final int AUTHENTICATION_MITM = 2;
    static final int AUTHENTICATION_NONE = 0;
    static final int AUTHENTICATION_NO_MITM = 1;
    private static final int AUTH_RETRY_STATE_IDLE = 0;
    private static final int AUTH_RETRY_STATE_MITM = 2;
    public static final int CONNECTION_PRIORITY_BALANCED = 0;
    public static final int CONNECTION_PRIORITY_DCK = 3;
    public static final int CONNECTION_PRIORITY_HIGH = 1;
    public static final int CONNECTION_PRIORITY_LOW_POWER = 2;
    private static final int CONN_STATE_CLOSED = 4;
    private static final int CONN_STATE_CONNECTED = 2;
    private static final int CONN_STATE_CONNECTING = 1;
    private static final int CONN_STATE_IDLE = 0;
    private static final boolean DBG = true;
    public static final int GATT_CONNECTION_CONGESTED = 143;
    public static final int GATT_CONNECTION_TIMEOUT = 147;
    public static final int GATT_FAILURE = 257;
    public static final int GATT_INSUFFICIENT_AUTHENTICATION = 5;
    public static final int GATT_INSUFFICIENT_AUTHORIZATION = 8;
    public static final int GATT_INSUFFICIENT_ENCRYPTION = 15;
    public static final int GATT_INVALID_ATTRIBUTE_LENGTH = 13;
    public static final int GATT_INVALID_OFFSET = 7;
    private static final int GATT_MAX_ATTR_LEN = 512;
    public static final int GATT_READ_NOT_PERMITTED = 2;
    public static final int GATT_REQUEST_NOT_SUPPORTED = 6;
    public static final int GATT_SUCCESS = 0;
    public static final int GATT_WRITE_NOT_PERMITTED = 3;
    public static final int SUBRATE_REQUEST_MODE_BALANCED = 0;
    public static final int SUBRATE_REQUEST_MODE_HIGH = 1;
    public static final int SUBRATE_REQUEST_MODE_LOW_POWER = 2;
    private static final String TAG = "BluetoothGatt";
    private static final boolean VDBG = false;
    private static final int WRITE_CHARACTERISTIC_MAX_RETRIES = 5;
    private static final int WRITE_CHARACTERISTIC_TIME_TO_WAIT = 10;
    private final AttributionSource mAttributionSource;
    private boolean mAutoConnect;
    private volatile BluetoothGattCallback mCallback;
    private int mClientIf;
    private BluetoothDevice mDevice;
    private Handler mHandler;
    private boolean mOpportunistic;
    private int mPhy;
    private IBluetoothGatt mService;
    private int mTransport;
    private final Object mStateLock = new Object();
    private final Object mDeviceBusyLock = new Object();
    private Boolean mDeviceBusy = false;
    private final IBluetoothGattCallback mBluetoothGattCallback = new IBluetoothGattCallback.Stub() { // from class: android.bluetooth.BluetoothGatt.1
        @Override // android.bluetooth.IBluetoothGattCallback
        public void onClientRegistered(int status, int clientIf) {
            Log.d(BluetoothGatt.TAG, "onClientRegistered() - status=" + status + " clientIf=" + clientIf);
            BluetoothGatt.this.mClientIf = clientIf;
            synchronized (BluetoothGatt.this.mStateLock) {
                if (BluetoothGatt.this.mConnState == 4) {
                    Log.d(BluetoothGatt.TAG, "Client registration completed after closed, unregistering");
                    BluetoothGatt.this.unregisterApp();
                    return;
                }
                if (status != 0) {
                    BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                            if (callback != null) {
                                callback.onConnectionStateChange(BluetoothGatt.this, 257, 0);
                            }
                        }
                    });
                    synchronized (BluetoothGatt.this.mStateLock) {
                        BluetoothGatt.this.mConnState = 0;
                    }
                } else {
                    try {
                        BluetoothGatt.this.mService.clientConnect(BluetoothGatt.this.mClientIf, BluetoothGatt.this.mDevice.getAddress(), BluetoothGatt.this.mDevice.getAddressType(), BluetoothGatt.this.mAutoConnect ? false : true, BluetoothGatt.this.mTransport, BluetoothGatt.this.mOpportunistic, BluetoothGatt.this.mPhy, BluetoothGatt.this.mAttributionSource);
                    } catch (RemoteException e) {
                        Log.e(BluetoothGatt.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                    }
                }
            }
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onPhyUpdate(String address, final int txPhy, final int rxPhy, final int status) {
            Log.d(BluetoothGatt.TAG, "onPhyUpdate() - status=" + status + " address=" + address + " txPhy=" + txPhy + " rxPhy=" + rxPhy);
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.2
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onPhyUpdate(BluetoothGatt.this, txPhy, rxPhy, status);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onPhyRead(String address, final int txPhy, final int rxPhy, final int status) {
            Log.d(BluetoothGatt.TAG, "onPhyRead() - status=" + status + " address=" + address + " txPhy=" + txPhy + " rxPhy=" + rxPhy);
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.3
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onPhyRead(BluetoothGatt.this, txPhy, rxPhy, status);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onClientConnectionState(final int status, int clientIf, boolean connected, String address) {
            final int profileState;
            Log.d(BluetoothGatt.TAG, "onClientConnectionState() - status=" + status + " clientIf=" + clientIf + " connected=" + connected + " device=" + address);
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            if (connected) {
                profileState = 2;
            } else {
                profileState = 0;
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.4
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onConnectionStateChange(BluetoothGatt.this, status, profileState);
                    }
                }
            });
            synchronized (BluetoothGatt.this.mStateLock) {
                if (connected) {
                    BluetoothGatt.this.mConnState = 2;
                } else {
                    BluetoothGatt.this.mConnState = 0;
                }
            }
            synchronized (BluetoothGatt.this.mDeviceBusyLock) {
                BluetoothGatt.this.mDeviceBusy = false;
            }
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onSearchComplete(String address, List<BluetoothGattService> services, final int status) {
            Log.d(BluetoothGatt.TAG, "onSearchComplete() = Device=" + address + " Status=" + status);
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            for (BluetoothGattService s : services) {
                s.setDevice(BluetoothGatt.this.mDevice);
            }
            BluetoothGatt.this.mServices.addAll(services);
            for (BluetoothGattService fixedService : BluetoothGatt.this.mServices) {
                ArrayList<BluetoothGattService> includedServices = new ArrayList<>(fixedService.getIncludedServices());
                fixedService.getIncludedServices().clear();
                Iterator<BluetoothGattService> it = includedServices.iterator();
                while (it.hasNext()) {
                    BluetoothGattService brokenRef = it.next();
                    BluetoothGattService includedService = BluetoothGatt.this.getService(BluetoothGatt.this.mDevice, brokenRef.getUuid(), brokenRef.getInstanceId());
                    if (includedService != null) {
                        fixedService.addIncludedService(includedService);
                    } else {
                        Log.e(BluetoothGatt.TAG, "Broken GATT database: can't find included service.");
                    }
                }
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.5
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onServicesDiscovered(BluetoothGatt.this, status);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onCharacteristicRead(String address, final int status, int handle, final byte[] value) {
            int authReq;
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            synchronized (BluetoothGatt.this.mDeviceBusyLock) {
                BluetoothGatt.this.mDeviceBusy = false;
            }
            if ((status == 5 || status == 15) && BluetoothGatt.this.mAuthRetryState != 2) {
                try {
                    if (BluetoothGatt.this.mAuthRetryState == 0) {
                        authReq = 1;
                    } else {
                        authReq = 2;
                    }
                    BluetoothGatt.this.mService.readCharacteristic(BluetoothGatt.this.mClientIf, address, handle, authReq, BluetoothGatt.this.mAttributionSource);
                    BluetoothGatt.this.mAuthRetryState++;
                    return;
                } catch (RemoteException e) {
                    Log.e(BluetoothGatt.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                }
            }
            BluetoothGatt.this.mAuthRetryState = 0;
            final BluetoothGattCharacteristic characteristic = BluetoothGatt.this.getCharacteristicById(BluetoothGatt.this.mDevice, handle);
            if (characteristic == null) {
                Log.w(BluetoothGatt.TAG, "onCharacteristicRead() failed to find characteristic!");
            } else {
                BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                        if (callback != null) {
                            if (status == 0) {
                                characteristic.setValue(value);
                            }
                            callback.onCharacteristicRead(BluetoothGatt.this, characteristic, value, status);
                        }
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onCharacteristicWrite(String address, final int status, int handle, byte[] value) {
            int authReq;
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            synchronized (BluetoothGatt.this.mDeviceBusyLock) {
                try {
                    BluetoothGatt.this.mDeviceBusy = false;
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    throw th;
                }
            }
            final BluetoothGattCharacteristic characteristic = BluetoothGatt.this.getCharacteristicById(BluetoothGatt.this.mDevice, handle);
            if (characteristic == null) {
                return;
            }
            if ((status == 5 || status == 15) && BluetoothGatt.this.mAuthRetryState != 2) {
                try {
                    if (BluetoothGatt.this.mAuthRetryState == 0) {
                        authReq = 1;
                    } else {
                        authReq = 2;
                    }
                    int i = 0;
                    while (i < 5) {
                        int i2 = i;
                        int requestStatus = BluetoothGatt.this.mService.writeCharacteristic(BluetoothGatt.this.mClientIf, address, handle, characteristic.getWriteType(), authReq, characteristic.getValue(), BluetoothGatt.this.mAttributionSource);
                        if (requestStatus != 201) {
                            break;
                        }
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException e) {
                            Log.e(BluetoothGatt.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                        }
                        i = i2 + 1;
                    }
                    BluetoothGatt.this.mAuthRetryState++;
                    return;
                } catch (RemoteException e2) {
                    Log.e(BluetoothGatt.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e2);
                }
            }
            BluetoothGatt.this.mAuthRetryState = 0;
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.7
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onCharacteristicWrite(BluetoothGatt.this, characteristic, status);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onNotify(String address, int handle, final byte[] value) {
            final BluetoothGattCharacteristic characteristic;
            if (address.equals(BluetoothGatt.this.mDevice.getAddress()) && (characteristic = BluetoothGatt.this.getCharacteristicById(BluetoothGatt.this.mDevice, handle)) != null) {
                BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                        if (callback != null) {
                            characteristic.setValue(value);
                            callback.onCharacteristicChanged(BluetoothGatt.this, characteristic, value);
                        }
                    }
                });
            }
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onDescriptorRead(String address, final int status, int handle, final byte[] value) {
            int authReq;
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            synchronized (BluetoothGatt.this.mDeviceBusyLock) {
                BluetoothGatt.this.mDeviceBusy = false;
            }
            final BluetoothGattDescriptor descriptor = BluetoothGatt.this.getDescriptorById(BluetoothGatt.this.mDevice, handle);
            if (descriptor == null) {
                return;
            }
            if ((status == 5 || status == 15) && BluetoothGatt.this.mAuthRetryState != 2) {
                try {
                    if (BluetoothGatt.this.mAuthRetryState == 0) {
                        authReq = 1;
                    } else {
                        authReq = 2;
                    }
                    BluetoothGatt.this.mService.readDescriptor(BluetoothGatt.this.mClientIf, address, handle, authReq, BluetoothGatt.this.mAttributionSource);
                    BluetoothGatt.this.mAuthRetryState++;
                    return;
                } catch (RemoteException e) {
                    Log.e(BluetoothGatt.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                }
            }
            BluetoothGatt.this.mAuthRetryState = 0;
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.9
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        if (status == 0) {
                            descriptor.setValue(value);
                        }
                        callback.onDescriptorRead(BluetoothGatt.this, descriptor, status, value);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onDescriptorWrite(String address, final int status, int handle, byte[] value) {
            int authReq;
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            synchronized (BluetoothGatt.this.mDeviceBusyLock) {
                try {
                    BluetoothGatt.this.mDeviceBusy = false;
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    throw th;
                }
            }
            final BluetoothGattDescriptor descriptor = BluetoothGatt.this.getDescriptorById(BluetoothGatt.this.mDevice, handle);
            if (descriptor == null) {
                return;
            }
            if ((status == 5 || status == 15) && BluetoothGatt.this.mAuthRetryState != 2) {
                try {
                    if (BluetoothGatt.this.mAuthRetryState == 0) {
                        authReq = 1;
                    } else {
                        authReq = 2;
                    }
                    BluetoothGatt.this.mService.writeDescriptor(BluetoothGatt.this.mClientIf, address, handle, authReq, descriptor.getValue(), BluetoothGatt.this.mAttributionSource);
                    BluetoothGatt.this.mAuthRetryState++;
                    return;
                } catch (RemoteException e) {
                    Log.e(BluetoothGatt.TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                }
            }
            BluetoothGatt.this.mAuthRetryState = 0;
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.10
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onDescriptorWrite(BluetoothGatt.this, descriptor, status);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onExecuteWrite(String address, final int status) {
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            synchronized (BluetoothGatt.this.mDeviceBusyLock) {
                BluetoothGatt.this.mDeviceBusy = false;
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.11
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onReliableWriteCompleted(BluetoothGatt.this, status);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onReadRemoteRssi(String address, final int rssi, final int status) {
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.12
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onReadRemoteRssi(BluetoothGatt.this, rssi, status);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onConfigureMTU(String address, final int mtu, final int status) {
            Log.d(BluetoothGatt.TAG, "onConfigureMTU() - Device=" + address + " mtu=" + mtu + " status=" + status);
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.13
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onMtuChanged(BluetoothGatt.this, mtu, status);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onConnectionUpdated(String address, final int interval, final int latency, final int timeout, final int status) {
            Log.d(BluetoothGatt.TAG, "onConnectionUpdated() - Device=" + address + " interval=" + interval + " latency=" + latency + " timeout=" + timeout + " status=" + status);
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.14
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onConnectionUpdated(BluetoothGatt.this, interval, latency, timeout, status);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onServiceChanged(String address) {
            Log.d(BluetoothGatt.TAG, "onServiceChanged() - Device=" + address);
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.15
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onServiceChanged(BluetoothGatt.this);
                    }
                }
            });
        }

        @Override // android.bluetooth.IBluetoothGattCallback
        public void onSubrateChange(String address, final int subrateFactor, final int latency, final int contNum, final int timeout, final int status) {
            Log.d(BluetoothGatt.TAG, "onSubrateChange() -  Device=" + address + " subrateFactor=" + subrateFactor + " latency=" + latency + " contNum=" + contNum + " timeout=" + timeout + " status=" + status);
            if (!address.equals(BluetoothGatt.this.mDevice.getAddress())) {
                return;
            }
            BluetoothGatt.this.runOrQueueCallback(new Runnable() { // from class: android.bluetooth.BluetoothGatt.1.16
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothGattCallback callback = BluetoothGatt.this.mCallback;
                    if (callback != null) {
                        callback.onSubrateChange(BluetoothGatt.this, subrateFactor, latency, contNum, timeout, status);
                    }
                }
            });
        }
    };
    private List<BluetoothGattService> mServices = new ArrayList();
    private int mConnState = 0;
    private int mAuthRetryState = 0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface SubrateRequestMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface WriteOperationReturnValues {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothGatt(IBluetoothGatt iGatt, BluetoothDevice device, int transport, boolean opportunistic, int phy, AttributionSource attributionSource) {
        this.mService = iGatt;
        this.mDevice = device;
        this.mTransport = transport;
        this.mPhy = phy;
        this.mOpportunistic = opportunistic;
        this.mAttributionSource = attributionSource;
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceConnected(IBinder service) {
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceDisconnected() {
    }

    @Override // android.bluetooth.BluetoothProfile
    public BluetoothAdapter getAdapter() {
        return null;
    }

    public void close() {
        Log.d(TAG, "close()");
        unregisterApp();
        this.mConnState = 4;
        this.mAuthRetryState = 0;
    }

    BluetoothGattService getService(BluetoothDevice device, UUID uuid, int instanceId) {
        for (BluetoothGattService svc : this.mServices) {
            if (svc.getDevice().equals(device) && svc.getInstanceId() == instanceId && svc.getUuid().equals(uuid)) {
                return svc;
            }
        }
        return null;
    }

    BluetoothGattCharacteristic getCharacteristicById(BluetoothDevice device, int instanceId) {
        for (BluetoothGattService svc : this.mServices) {
            for (BluetoothGattCharacteristic charac : svc.getCharacteristics()) {
                if (charac.getInstanceId() == instanceId) {
                    return charac;
                }
            }
        }
        return null;
    }

    BluetoothGattDescriptor getDescriptorById(BluetoothDevice device, int instanceId) {
        for (BluetoothGattService svc : this.mServices) {
            for (BluetoothGattCharacteristic charac : svc.getCharacteristics()) {
                for (BluetoothGattDescriptor desc : charac.getDescriptors()) {
                    if (desc.getInstanceId() == instanceId) {
                        return desc;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runOrQueueCallback(Runnable cb) {
        if (this.mHandler == null) {
            try {
                cb.run();
                return;
            } catch (Exception ex) {
                Log.w(TAG, "Unhandled exception in callback", ex);
                return;
            }
        }
        this.mHandler.post(cb);
    }

    private boolean registerApp(BluetoothGattCallback callback, Handler handler) {
        return registerApp(callback, handler, false);
    }

    private boolean registerApp(BluetoothGattCallback callback, Handler handler, boolean eattSupport) {
        Log.d(TAG, "registerApp()");
        if (this.mService == null) {
            return false;
        }
        this.mCallback = callback;
        this.mHandler = handler;
        UUID uuid = UUID.randomUUID();
        Log.d(TAG, "registerApp() - UUID=" + uuid);
        try {
            this.mService.registerClient(new ParcelUuid(uuid), this.mBluetoothGattCallback, eattSupport, this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterApp() {
        if (this.mService == null || this.mClientIf == 0) {
            return;
        }
        Log.d(TAG, "unregisterApp() - mClientIf=" + this.mClientIf);
        try {
            this.mCallback = null;
            this.mService.unregisterClient(this.mClientIf, this.mAttributionSource);
            this.mClientIf = 0;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean connect(Boolean autoConnect, BluetoothGattCallback callback, Handler handler) {
        return connect(autoConnect, callback, handler, false);
    }

    boolean connect(Boolean autoConnect, BluetoothGattCallback callback, Handler handler, boolean eattSupport) {
        Log.d(TAG, "connect() - device: " + this.mDevice + ", auto: " + autoConnect);
        synchronized (this.mStateLock) {
            if (this.mConnState != 0) {
                throw new IllegalStateException("Not idle");
            }
            this.mConnState = 1;
        }
        this.mAutoConnect = autoConnect.booleanValue();
        if (registerApp(callback, handler, eattSupport)) {
            return true;
        }
        synchronized (this.mStateLock) {
            this.mConnState = 0;
        }
        Log.e(TAG, "Failed to register callback");
        return false;
    }

    public void disconnect() {
        Log.d(TAG, "cancelOpen() - device: " + this.mDevice);
        if (this.mService == null || this.mClientIf == 0) {
            return;
        }
        try {
            this.mService.clientDisconnect(this.mClientIf, this.mDevice.getAddress(), this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
        }
    }

    public boolean connect() {
        try {
            Log.d(TAG, "connect(void) - device: " + this.mDevice + ", auto=" + this.mAutoConnect);
            this.mService.clientConnect(this.mClientIf, this.mDevice.getAddress(), this.mDevice.getAddressType(), !this.mAutoConnect, this.mTransport, this.mOpportunistic, this.mPhy, this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public void setPreferredPhy(int txPhy, int rxPhy, int phyOptions) {
        try {
            this.mService.clientSetPreferredPhy(this.mClientIf, this.mDevice.getAddress(), txPhy, rxPhy, phyOptions, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
        }
    }

    public void readPhy() {
        try {
            this.mService.clientReadPhy(this.mClientIf, this.mDevice.getAddress(), this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
        }
    }

    public BluetoothDevice getDevice() {
        return this.mDevice;
    }

    public boolean discoverServices() {
        Log.d(TAG, "discoverServices() - device: " + this.mDevice);
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        this.mServices.clear();
        try {
            this.mService.discoverServices(this.mClientIf, this.mDevice.getAddress(), this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public boolean discoverServiceByUuid(UUID uuid) {
        Log.d(TAG, "discoverServiceByUuid() - device: " + this.mDevice);
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        this.mServices.clear();
        try {
            this.mService.discoverServiceByUuid(this.mClientIf, this.mDevice.getAddress(), new ParcelUuid(uuid), this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public List<BluetoothGattService> getServices() {
        List<BluetoothGattService> result = new ArrayList<>();
        for (BluetoothGattService service : this.mServices) {
            if (service.getDevice().equals(this.mDevice)) {
                result.add(service);
            }
        }
        return result;
    }

    public BluetoothGattService getService(UUID uuid) {
        for (BluetoothGattService service : this.mServices) {
            if (service.getDevice().equals(this.mDevice) && service.getUuid().equals(uuid)) {
                return service;
            }
        }
        return null;
    }

    public boolean readCharacteristic(BluetoothGattCharacteristic characteristic) {
        BluetoothGattService service;
        BluetoothDevice device;
        if ((characteristic.getProperties() & 2) == 0 || this.mService == null || this.mClientIf == 0 || (service = characteristic.getService()) == null || (device = service.getDevice()) == null) {
            return false;
        }
        synchronized (this.mDeviceBusyLock) {
            if (this.mDeviceBusy.booleanValue()) {
                return false;
            }
            this.mDeviceBusy = true;
            try {
                this.mService.readCharacteristic(this.mClientIf, device.getAddress(), characteristic.getInstanceId(), 0, this.mAttributionSource);
                return true;
            } catch (RemoteException e) {
                Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                synchronized (this.mDeviceBusyLock) {
                    this.mDeviceBusy = false;
                    return false;
                }
            }
        }
    }

    public boolean readUsingCharacteristicUuid(UUID uuid, int startHandle, int endHandle) {
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        synchronized (this.mDeviceBusyLock) {
            if (this.mDeviceBusy.booleanValue()) {
                return false;
            }
            this.mDeviceBusy = true;
            try {
                this.mService.readUsingCharacteristicUuid(this.mClientIf, this.mDevice.getAddress(), new ParcelUuid(uuid), startHandle, endHandle, 0, this.mAttributionSource);
                return true;
            } catch (RemoteException e) {
                Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                synchronized (this.mDeviceBusyLock) {
                    this.mDeviceBusy = false;
                    return false;
                }
            }
        }
    }

    @Deprecated
    public boolean writeCharacteristic(BluetoothGattCharacteristic characteristic) {
        try {
            return writeCharacteristic(characteristic, characteristic.getValue(), characteristic.getWriteType()) == 0;
        } catch (Exception e) {
            return false;
        }
    }

    public int writeCharacteristic(BluetoothGattCharacteristic characteristic, byte[] value, int writeType) {
        int requestStatus;
        if (characteristic == null) {
            throw new IllegalArgumentException("characteristic must not be null");
        }
        if (value == null) {
            throw new IllegalArgumentException("value must not be null");
        }
        if (value.length > 512) {
            throw new IllegalArgumentException("value should not be longer than max length of an attribute value");
        }
        if ((characteristic.getProperties() & 8) == 0 && (characteristic.getProperties() & 4) == 0) {
            return 200;
        }
        if (this.mService == null || this.mClientIf == 0) {
            return 9;
        }
        BluetoothGattService service = characteristic.getService();
        if (service == null) {
            throw new IllegalArgumentException("Characteristic must have a non-null service");
        }
        BluetoothDevice device = service.getDevice();
        if (device == null) {
            throw new IllegalArgumentException("Service must have a non-null device");
        }
        synchronized (this.mDeviceBusyLock) {
            if (this.mDeviceBusy.booleanValue()) {
                return 201;
            }
            this.mDeviceBusy = true;
            int requestStatus2 = Integer.MAX_VALUE;
            for (int i = 0; i < 5; i++) {
                try {
                    requestStatus2 = this.mService.writeCharacteristic(this.mClientIf, device.getAddress(), characteristic.getInstanceId(), writeType, 0, value, this.mAttributionSource);
                    if (requestStatus2 != 201) {
                        break;
                    }
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                    }
                } catch (RemoteException e2) {
                    requestStatus = requestStatus2;
                    Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e2);
                    synchronized (this.mDeviceBusyLock) {
                        this.mDeviceBusy = false;
                    }
                }
            }
            requestStatus = requestStatus2;
            if (Flags.gattFixDeviceBusy() && requestStatus != 0) {
                synchronized (this.mDeviceBusyLock) {
                    this.mDeviceBusy = false;
                }
            }
            return requestStatus;
        }
    }

    public boolean readDescriptor(BluetoothGattDescriptor descriptor) {
        BluetoothGattCharacteristic characteristic;
        BluetoothGattService service;
        BluetoothDevice device;
        if (this.mService == null || this.mClientIf == 0 || (characteristic = descriptor.getCharacteristic()) == null || (service = characteristic.getService()) == null || (device = service.getDevice()) == null) {
            return false;
        }
        synchronized (this.mDeviceBusyLock) {
            if (this.mDeviceBusy.booleanValue()) {
                return false;
            }
            this.mDeviceBusy = true;
            try {
                this.mService.readDescriptor(this.mClientIf, device.getAddress(), descriptor.getInstanceId(), 0, this.mAttributionSource);
                return true;
            } catch (RemoteException e) {
                Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                synchronized (this.mDeviceBusyLock) {
                    this.mDeviceBusy = false;
                    return false;
                }
            }
        }
    }

    @Deprecated
    public boolean writeDescriptor(BluetoothGattDescriptor descriptor) {
        try {
            return writeDescriptor(descriptor, descriptor.getValue()) == 0;
        } catch (Exception e) {
            return false;
        }
    }

    public int writeDescriptor(BluetoothGattDescriptor descriptor, byte[] value) {
        if (descriptor == null) {
            throw new IllegalArgumentException("descriptor must not be null");
        }
        if (value == null) {
            throw new IllegalArgumentException("value must not be null");
        }
        if (this.mService == null || this.mClientIf == 0) {
            return 9;
        }
        BluetoothGattCharacteristic characteristic = descriptor.getCharacteristic();
        if (characteristic == null) {
            throw new IllegalArgumentException("Descriptor must have a non-null characteristic");
        }
        BluetoothGattService service = characteristic.getService();
        if (service == null) {
            throw new IllegalArgumentException("Characteristic must have a non-null service");
        }
        BluetoothDevice device = service.getDevice();
        if (device == null) {
            throw new IllegalArgumentException("Service must have a non-null device");
        }
        synchronized (this.mDeviceBusyLock) {
            if (this.mDeviceBusy.booleanValue()) {
                return 201;
            }
            this.mDeviceBusy = true;
            try {
                return this.mService.writeDescriptor(this.mClientIf, device.getAddress(), descriptor.getInstanceId(), 0, value, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                synchronized (this.mDeviceBusyLock) {
                    this.mDeviceBusy = false;
                    throw e.rethrowAsRuntimeException();
                }
            }
        }
    }

    public boolean beginReliableWrite() {
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        try {
            this.mService.beginReliableWrite(this.mClientIf, this.mDevice.getAddress(), this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public boolean executeReliableWrite() {
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        synchronized (this.mDeviceBusyLock) {
            if (this.mDeviceBusy.booleanValue()) {
                return false;
            }
            this.mDeviceBusy = true;
            try {
                this.mService.endReliableWrite(this.mClientIf, this.mDevice.getAddress(), true, this.mAttributionSource);
                return true;
            } catch (RemoteException e) {
                Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                synchronized (this.mDeviceBusyLock) {
                    this.mDeviceBusy = false;
                    return false;
                }
            }
        }
    }

    public void abortReliableWrite() {
        if (this.mService == null || this.mClientIf == 0) {
            return;
        }
        try {
            this.mService.endReliableWrite(this.mClientIf, this.mDevice.getAddress(), false, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
        }
    }

    @Deprecated
    public void abortReliableWrite(BluetoothDevice mDevice) {
        abortReliableWrite();
    }

    public boolean setCharacteristicNotification(BluetoothGattCharacteristic characteristic, boolean enable) {
        BluetoothGattService service;
        BluetoothDevice device;
        Log.d(TAG, "setCharacteristicNotification() - uuid: " + characteristic.getUuid() + " enable: " + enable);
        if (this.mService == null || this.mClientIf == 0 || (service = characteristic.getService()) == null || (device = service.getDevice()) == null) {
            return false;
        }
        try {
            this.mService.registerForNotification(this.mClientIf, device.getAddress(), characteristic.getInstanceId(), enable, this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public boolean refresh() {
        Log.d(TAG, "refresh() - device: " + this.mDevice);
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        try {
            this.mService.refreshDevice(this.mClientIf, this.mDevice.getAddress(), this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public boolean readRemoteRssi() {
        Log.d(TAG, "readRssi() - device: " + this.mDevice);
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        try {
            this.mService.readRemoteRssi(this.mClientIf, this.mDevice.getAddress(), this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public boolean requestMtu(int mtu) {
        Log.d(TAG, "configureMTU() - device: " + this.mDevice + " mtu: " + mtu);
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        try {
            this.mService.configureMTU(this.mClientIf, this.mDevice.getAddress(), mtu, this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public boolean requestConnectionPriority(int connectionPriority) {
        if (connectionPriority < 0 || connectionPriority > 3) {
            throw new IllegalArgumentException("connectionPriority not within valid range");
        }
        Log.d(TAG, "requestConnectionPriority() - params: " + connectionPriority);
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        try {
            this.mService.connectionParameterUpdate(this.mClientIf, this.mDevice.getAddress(), connectionPriority, this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public boolean requestLeConnectionUpdate(int minConnectionInterval, int maxConnectionInterval, int slaveLatency, int supervisionTimeout, int minConnectionEventLen, int maxConnectionEventLen) {
        String str;
        IBluetoothGatt iBluetoothGatt;
        int i;
        String address;
        AttributionSource attributionSource;
        Log.d(TAG, "requestLeConnectionUpdate() - min=(" + minConnectionInterval + ")" + (minConnectionInterval * 1.25d) + "msec, max=(" + maxConnectionInterval + ")" + (maxConnectionInterval * 1.25d) + "msec, latency=" + slaveLatency + ", timeout=" + supervisionTimeout + "msec, min_ce=" + minConnectionEventLen + ", max_ce=" + maxConnectionEventLen);
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        try {
            iBluetoothGatt = this.mService;
            i = this.mClientIf;
            address = this.mDevice.getAddress();
            attributionSource = this.mAttributionSource;
            str = TAG;
        } catch (RemoteException e) {
            e = e;
            str = TAG;
        }
        try {
            iBluetoothGatt.leConnectionUpdate(i, address, minConnectionInterval, maxConnectionInterval, slaveLatency, supervisionTimeout, minConnectionEventLen, maxConnectionEventLen, attributionSource);
            return true;
        } catch (RemoteException e2) {
            e = e2;
            Log.e(str, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public boolean requestSubrateMode(int subrateMode) {
        if (subrateMode < 0 || subrateMode > 2) {
            throw new IllegalArgumentException("Subrate Mode not within valid range");
        }
        Log.d(TAG, "requestsubrateMode() - subrateMode: " + subrateMode);
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        try {
            this.mService.subrateModeRequest(this.mClientIf, this.mDevice.getAddress(), subrateMode, this.mAttributionSource);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return false;
        }
    }

    public boolean bleSubrateRequest(int subrateMin, int subrateMax, int maxLatency, int contNumber, int supervisionTimeout) {
        String str;
        Log.d(TAG, "bleSubrateRequest() - subrateMin=" + subrateMin + " subrateMax=" + subrateMax + " maxLatency= " + maxLatency + "contNumber=" + contNumber + " supervisionTimeout=" + supervisionTimeout);
        if (this.mService == null || this.mClientIf == 0) {
            return false;
        }
        try {
            IBluetoothGatt iBluetoothGatt = this.mService;
            int i = this.mClientIf;
            String address = this.mDevice.getAddress();
            AttributionSource attributionSource = this.mAttributionSource;
            str = TAG;
            try {
                iBluetoothGatt.leSubrateRequest(i, address, subrateMin, subrateMax, maxLatency, contNumber, supervisionTimeout, attributionSource);
                return true;
            } catch (RemoteException e) {
                e = e;
                Log.e(str, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
                return false;
            }
        } catch (RemoteException e2) {
            e = e2;
            str = TAG;
        }
    }

    @Override // android.bluetooth.BluetoothProfile
    @Deprecated
    public int getConnectionState(BluetoothDevice device) {
        throw new UnsupportedOperationException("Use BluetoothManager#getConnectionState instead.");
    }

    @Override // android.bluetooth.BluetoothProfile
    @Deprecated
    public List<BluetoothDevice> getConnectedDevices() {
        throw new UnsupportedOperationException("Use BluetoothManager#getConnectedDevices instead.");
    }

    @Override // android.bluetooth.BluetoothProfile
    @Deprecated
    public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states) {
        throw new UnsupportedOperationException("Use BluetoothManager#getDevicesMatchingConnectionStates instead.");
    }
}
