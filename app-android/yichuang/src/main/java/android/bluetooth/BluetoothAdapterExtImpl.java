package android.bluetooth;

import android.app.ActivityThread;
import android.app.IActivityManager;
import android.bluetooth.IBluetooth;
import android.bluetooth.IBluetoothManagerCallback;
import android.bluetooth.IOplusBluetooth;
import android.bluetooth.IOplusBluetoothManager;
import android.bluetooth.IOplusBluetoothManagerCallback;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.AdvertisingSetCallback;
import android.bluetooth.le.AdvertisingSetParameters;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.IOplusChreScanCallback;
import android.bluetooth.le.IOplusRssiDetectCallback;
import android.bluetooth.le.PeriodicAdvertisingParameters;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.AttributionSource;
import android.content.pm.IPackageManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Log;
import com.oplus.bluetooth.OplusBluetoothClass;
import com.oplus.bluetooth.OplusBluetoothQoSData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class BluetoothAdapterExtImpl implements IBluetoothAdapterExt {
    private static final int ADDRESS_TYPE_SENSELESS_RANDOM = 254;
    private static final List<String> BACKUP_RESTORE_PKG_NAMES;
    private static final boolean DBG;
    public static final String DESCRIPTOR = "android.bluetooth.IBluetooth";
    public static final int OPLUS_CALL_TRANSACTION_INDEX = 10000;
    private static final String PERMISSION = "com.oplus.permission.safe.SECURITY";
    public static final String TAG = "BluetoothAdapterExtImpl";
    private static IOplusBluetooth mOplusBluetooth;
    private static BluetoothAdapterExtImpl sAdapter;
    private BluetoothAdapter mBluetoothAdapter;
    private Map<OplusBluetoothMonitorCallback, OplusBtMonitorCallbackWrapper> mBluetoothMonitorClients;
    private IBluetooth mService;
    private List<OplusServiceLifecycleCallback> mServiceLifecycleCallbacks;
    private final ReentrantReadWriteLock mServiceLock = new ReentrantReadWriteLock();
    private IBluetoothManagerCallback mStateChangeCallback = new IBluetoothManagerCallback.Stub() { // from class: android.bluetooth.BluetoothAdapterExtImpl.1
        public void onBluetoothServiceUp(IBinder bluetoothService) throws RemoteException {
            BluetoothAdapterExtImpl.this.mServiceLock.writeLock().lock();
            try {
                try {
                    if (BluetoothAdapterExtImpl.this.mService == null) {
                        Log.w(BluetoothAdapterExtImpl.TAG, "mService is NULL");
                        BluetoothAdapterExtImpl.this.mService = IBluetooth.Stub.asInterface(bluetoothService);
                        BluetoothAdapterExtImpl.mOplusBluetooth = IOplusBluetooth.Stub.asInterface(BluetoothAdapterExtImpl.this.mService.asBinder().getExtension());
                    }
                    if (BluetoothAdapterExtImpl.mOplusBluetooth == null) {
                        BluetoothAdapterExtImpl.this.debugLog("onBluetoothServiceUp mOplusBluetooth null");
                    }
                } catch (RemoteException e) {
                    Log.e(BluetoothAdapterExtImpl.TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                }
                synchronized (BluetoothAdapterExtImpl.this.mServiceLifecycleCallbacks) {
                    for (OplusServiceLifecycleCallback cb : BluetoothAdapterExtImpl.this.mServiceLifecycleCallbacks) {
                        if (cb != null) {
                            cb.onBluetoothServiceUp();
                        }
                    }
                }
            } finally {
                BluetoothAdapterExtImpl.this.mServiceLock.writeLock().unlock();
            }
        }

        public void onBluetoothServiceDown() throws RemoteException {
            synchronized (BluetoothAdapterExtImpl.this.mServiceLifecycleCallbacks) {
                for (OplusServiceLifecycleCallback cb : BluetoothAdapterExtImpl.this.mServiceLifecycleCallbacks) {
                    if (cb != null) {
                        cb.onBluetoothServiceDown();
                    }
                }
            }
            BluetoothAdapterExtImpl.this.mServiceLock.writeLock().lock();
            try {
                BluetoothAdapterExtImpl.mOplusBluetooth = null;
                BluetoothAdapterExtImpl.this.mService = null;
            } finally {
                BluetoothAdapterExtImpl.this.mServiceLock.writeLock().unlock();
            }
        }

        public void onBrEdrDown() throws RemoteException {
            Log.d(BluetoothAdapterExtImpl.TAG, "onBrEdrDown: reached BLE ON state");
        }

        public void onBluetoothOn() {
        }

        public void onBluetoothOff() {
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class OplusServiceLifecycleCallback {
        public abstract void onBluetoothServiceDown();

        public abstract void onBluetoothServiceUp();
    }

    static {
        DBG = !SystemProperties.getBoolean("ro.build.release_type", false) || SystemProperties.getBoolean("persist.sys.assert.panic", false);
        BACKUP_RESTORE_PKG_NAMES = Arrays.asList("com.coloros.backuprestore", "com.oneplus.backuprestore");
        sAdapter = null;
    }

    public static synchronized BluetoothAdapterExtImpl getInstance() {
        BluetoothAdapterExtImpl bluetoothAdapterExtImpl;
        synchronized (BluetoothAdapterExtImpl.class) {
            if (sAdapter == null) {
                sAdapter = createBluetoothAdapterExtImpl();
            }
            bluetoothAdapterExtImpl = sAdapter;
        }
        return bluetoothAdapterExtImpl;
    }

    public static synchronized BluetoothAdapterExtImpl getInstance(Object base) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImpl;
        synchronized (BluetoothAdapterExtImpl.class) {
            bluetoothAdapterExtImpl = getInstance();
        }
        return bluetoothAdapterExtImpl;
    }

    private BluetoothAdapterExtImpl(BluetoothAdapter adapter) {
        this.mServiceLifecycleCallbacks = null;
        this.mBluetoothAdapter = null;
        this.mBluetoothMonitorClients = null;
        this.mBluetoothAdapter = (BluetoothAdapter) Objects.requireNonNull(adapter);
        this.mServiceLifecycleCallbacks = new ArrayList();
        this.mBluetoothMonitorClients = new HashMap();
        getService();
    }

    private static BluetoothAdapterExtImpl createBluetoothAdapterExtImpl() {
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter != null && sAdapter == null) {
            return new BluetoothAdapterExtImpl(adapter);
        }
        Log.e(TAG, "Bluetooth Adapter is null");
        return sAdapter;
    }

    private void getService() {
        this.mServiceLock.writeLock().lock();
        try {
            try {
                IBluetooth tService = this.mBluetoothAdapter.getBluetoothService(this.mStateChangeCallback);
                if (this.mService == null) {
                    this.mService = tService;
                }
                if (mOplusBluetooth == null && this.mService != null) {
                    mOplusBluetooth = IOplusBluetooth.Stub.asInterface(this.mService.asBinder().getExtension());
                    if (mOplusBluetooth == null) {
                        debugLog("getService mOplusBluetooth null");
                    }
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.writeLock().unlock();
        }
    }

    public boolean oplusRegisterServiceLifecycleCallback(OplusServiceLifecycleCallback callback) {
        if (callback == null) {
            return false;
        }
        synchronized (this.mServiceLifecycleCallbacks) {
            this.mServiceLifecycleCallbacks.add(callback);
        }
        return true;
    }

    public void oplusUnregisterServiceLifecycleCallback(OplusServiceLifecycleCallback callback) {
        if (callback == null) {
            return;
        }
        synchronized (this.mServiceLifecycleCallbacks) {
            this.mServiceLifecycleCallbacks.remove(callback);
        }
    }

    public void setBLBlackOrWhiteList(List<String> addressList, int btCustomizeMode, boolean enable) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "setBLBlackOrWhiteList：mOplusBluetooth null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.setBLBlackOrWhiteList(addressList, btCustomizeMode, enable);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isBluetoothScoAvailableOffCall() {
        boolean result = true;
        if (mOplusBluetooth == null) {
            Log.w(TAG, "isBluetoothScoAvailableOffCall：mOplusBluetooth null!");
            return true;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    result = mOplusBluetooth.isBluetoothScoAvailableOffCall();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return result;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int getBluetoothConnectionCount() {
        int result = 0;
        if (mOplusBluetooth == null) {
            Log.w(TAG, "getBluetoothConnectionCount：mOplusBluetooth null!");
            return 0;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    result = mOplusBluetooth.getBluetoothConnectionCount();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return result;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int[] getBluetoothConnectedAppPID() {
        int[] result = null;
        if (mOplusBluetooth == null) {
            Log.w(TAG, "getBluetoothConnectedAppPID：mOplusBluetooth null!");
            return null;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    result = mOplusBluetooth.getBluetoothConnectedAppPID();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return result;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void enableAutoConnectPolicy(BluetoothDevice device) {
        if (mOplusBluetooth == null || device == null) {
            Log.w(TAG, "enableAutoConnectPolicy：mOplusBluetooth null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.enableAutoConnectPolicy(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean setPageScanCfg(int interval) {
        boolean ret = false;
        if (mOplusBluetooth == null) {
            Log.w(TAG, "setPageScanCfg：mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    ret = mOplusBluetooth.setPageScanCfg(interval);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return ret;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int getPageScanCfg() {
        int interval = 0;
        if (mOplusBluetooth == null) {
            Log.w(TAG, "getPageScanCfg：mOplusBluetooth null!");
            return 0;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    interval = mOplusBluetooth.getPageScanCfg();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return interval;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void disableAutoConnectPolicy(BluetoothDevice device) {
        if (mOplusBluetooth == null || device == null) {
            Log.w(TAG, "disableAutoConnectPolicy null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.disableAutoConnectPolicy(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void triggerFirmwareCrash() {
        Log.d(TAG, "triggerFirmwareCrash() call by:" + ActivityThread.currentPackageName());
        if (mOplusBluetooth == null) {
            Log.w(TAG, "triggerFirmwareCrash：mOplusBluetooth null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.triggerFirmwareCrash(ActivityThread.currentPackageName());
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void oplusEnableVerboseLogging(boolean verbose) {
        Log.d(TAG, "oplusEnableVerboseLogging v: " + verbose);
        if (mOplusBluetooth == null) {
            Log.e(TAG, "cannot set verbose because oplusbluetooth is null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.oplusEnableVerboseLogging(verbose);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isCarkit(BluetoothDevice device) {
        if (mOplusBluetooth == null || device == null) {
            Log.w(TAG, "oplusBluetoothAdapter isCarkit null!");
            return false;
        }
        boolean result = false;
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    result = mOplusBluetooth.isCarkit(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return result;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int isCarkitExt(BluetoothDevice device) {
        int identifyType = 0;
        if (mOplusBluetooth == null || device == null) {
            Log.w(TAG, "oplusBluetoothAdapter isCarkit null!");
            return 0;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    identifyType = mOplusBluetooth.isCarkitExt(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return identifyType;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void addCarkit(BluetoothDevice device, int brand, int identifyType) {
        if (mOplusBluetooth == null || device == null) {
            Log.w(TAG, "oplusBluetoothAdapter addCarkit null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.addCarkit(device, brand, identifyType);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void removeCarkit(BluetoothDevice device) {
        if (mOplusBluetooth == null || device == null) {
            Log.w(TAG, "oplusBluetoothAdapter removeCarkit null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.removeCarkit(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public Map<String, String> getBluetoothMonitorReport(int monitorId, boolean reset) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "oplusBluetoothAdapter getBluetoothMonitorReport null!");
            return null;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.getBluetoothMonitorReport(monitorId, reset);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return null;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void onVoipCallStateChange(int callState, String packageName) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "oplusBluetoothAdapter onVoipCallStateChange null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.onVoipCallStateChange(callState, packageName);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean registerBluetoothCallback(IOplusBluetoothCallback iCallback) {
        if (mOplusBluetooth == null || iCallback == null) {
            Log.w(TAG, "registerBluetoothCallback register null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    debugLog("registerBluetoothCallback");
                    mOplusBluetooth.registerBluetoothCallback(iCallback);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return true;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean unRegisterBluetoothCallback(IOplusBluetoothCallback iCallback) {
        if (mOplusBluetooth == null || iCallback == null) {
            Log.w(TAG, "unRegisterBluetoothCallback register null!");
            return false;
        }
        boolean result = false;
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.unRegisterBluetoothCallback(iCallback);
                    result = true;
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return result;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean registerBluetoothRssiDetectCallback(OplusBluetoothRssiDetectCallback callback) {
        if (callback == null) {
            Log.w(TAG, "callback null!");
            return false;
        }
        String packageName = ActivityThread.currentPackageName();
        BleRssiDetectCallback bleRssiDetectCallback = new BleRssiDetectCallback(callback);
        this.mBluetoothAdapter.getBluetoothManager();
        try {
            IBluetoothGatt iGatt = this.mBluetoothAdapter.getBluetoothGatt();
            if (iGatt == null) {
                Log.w(TAG, "iGatt null!");
                return false;
            }
            debugLog("registerBluetoothRssiDetectCallback");
            OplusBluetoothGatt.registerBluetoothRssiDetectCallback(iGatt, bleRssiDetectCallback, packageName);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "", e);
            return false;
        }
    }

    public boolean unregisterBluetoothRssiDetectCallback(OplusBluetoothRssiDetectCallback callback) {
        if (callback == null) {
            Log.w(TAG, "callback null!");
            return false;
        }
        String packageName = ActivityThread.currentPackageName();
        BleRssiDetectCallback bleRssiDetectCallback = new BleRssiDetectCallback(callback);
        this.mBluetoothAdapter.getBluetoothManager();
        try {
            IBluetoothGatt iGatt = this.mBluetoothAdapter.getBluetoothGatt();
            if (iGatt == null) {
                Log.w(TAG, "iGatt null!");
                return false;
            }
            return OplusBluetoothGatt.unregisterBluetoothRssiDetectCallback(iGatt, bleRssiDetectCallback, packageName);
        } catch (RemoteException e) {
            Log.e(TAG, "", e);
            return false;
        }
    }

    public boolean registerFilteredBluetoothRssiDetectCallback(OplusBluetoothRssiDetectCallback callback, List<ScanFilter> filters) {
        if (callback == null || filters == null || filters.size() == 0) {
            Log.w(TAG, "callback or filters null!");
            return false;
        }
        if (filters.size() > 64) {
            Log.w(TAG, "Too many filters!");
            return false;
        }
        String packageName = ActivityThread.currentPackageName();
        BleRssiDetectCallback bleRssiDetectCallback = new BleRssiDetectCallback(callback);
        try {
            IBluetoothGatt iGatt = this.mBluetoothAdapter.getBluetoothGatt();
            if (iGatt == null) {
                Log.w(TAG, "iGatt null!");
                return false;
            }
            debugLog("registerFilteredBluetoothRssiDetectCallback");
            boolean result = OplusBluetoothGatt.registerFilteredBluetoothRssiDetectCallback(iGatt, bleRssiDetectCallback, packageName, filters);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "", e);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class BleRssiDetectCallback extends IOplusRssiDetectCallback.Stub {
        private OplusBluetoothRssiDetectCallback mCallback;

        public BleRssiDetectCallback(OplusBluetoothRssiDetectCallback callback) {
            this.mCallback = callback;
        }

        @Override // android.bluetooth.le.IOplusRssiDetectCallback
        public void onRssiDetectResultCallback(ScanResult result, float modifRssi) {
            if (this.mCallback != null) {
                this.mCallback.onRssiDetectResultCallback(result, modifRssi);
            }
        }

        @Override // android.bluetooth.le.IOplusRssiDetectCallback
        public void onRssiDetectDistanceCallback(ScanResult result, float modifRssi, float distance) {
            if (this.mCallback != null) {
                this.mCallback.onRssiDetectDistanceCallback(result, modifRssi, distance);
            }
        }

        public OplusBluetoothRssiDetectCallback getCallback() {
            return this.mCallback;
        }
    }

    public void setMode(int mode, int callingPid, String callingPackage) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "oplusSetMode register null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.setMode(mode, callingPid, callingPackage);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int getBluetoothRecordConnectedType() {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "isBluetoothRecordConnected register null!");
            return 0;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.getBluetoothRecordConnectedType();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return 0;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isBluetoothRecordConnected() {
        boolean result = false;
        if (mOplusBluetooth == null) {
            Log.w(TAG, "isBluetoothRecordConnected register null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    result = mOplusBluetooth.isBluetoothRecordConnected();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return result;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void setSpeakerphoneOn(boolean on, int callingPid, String callingPackage) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "setSpeakerphoneOn register null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.setSpeakerphoneOn(on, callingPid, callingPackage);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void startBluetoothSco(int callingPid, String callingPackage) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "startBluetoothSco register null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.startBluetoothSco(callingPid, callingPackage);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void stopBluetoothSco(int callingPid, String callingPackage) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "stopBluetoothSco register null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.stopBluetoothSco(callingPid, callingPackage);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void setCommunicationDevice(int callingPid, String callingPackage, int deviceType) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "setCommunicationDevice register null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.setCommunicationDevice(callingPid, callingPackage, deviceType);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void clearCommunicationDevice(int callingPid, String callingPackage) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "clearCommunicationDevice register null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.clearCommunicationDevice(callingPid, callingPackage);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public String getRandomAddress() throws RemoteException {
        String address = null;
        if (mOplusBluetooth == null) {
            Log.w(TAG, "getRandomAddress register null!");
            return null;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    address = mOplusBluetooth.getRandomAddress();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return address;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void rejectScoState(boolean scostate, boolean isforeground, boolean isSetMode, boolean isRecordingActive, boolean isPlaybackActive, boolean isPackageInFocus, String callingPackage, boolean detectResult) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "rejectScoState register null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.rejectScoState(scostate, isforeground, isSetMode, isRecordingActive, isPlaybackActive, isPackageInFocus, callingPackage, detectResult);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean openBtAbnomalMonitor(String str, List<String> list, OplusBluetoothMonitorCallback oplusBluetoothMonitorCallback) {
        int size = list.size();
        String str2 = TAG;
        if (size == 0) {
            Log.w(TAG, "params flags is null");
            return false;
        }
        boolean z = false;
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (this.mBluetoothMonitorClients.containsKey(oplusBluetoothMonitorCallback)) {
                    Log.w(TAG, "callback has been registered");
                    str2 = str2;
                } else {
                    IOplusBluetoothManager asInterface = IOplusBluetoothManager.Stub.asInterface(this.mBluetoothAdapter.getBluetoothManager().asBinder().getExtension());
                    if (asInterface != null) {
                        OplusBtMonitorCallbackWrapper oplusBtMonitorCallbackWrapper = new OplusBtMonitorCallbackWrapper(oplusBluetoothMonitorCallback);
                        oplusBtMonitorCallbackWrapper.startRegistration();
                        boolean registerBtMonitStateCallback = asInterface.registerBtMonitStateCallback(str, list, oplusBtMonitorCallbackWrapper);
                        z = registerBtMonitStateCallback;
                        str2 = registerBtMonitStateCallback;
                    } else {
                        Log.w(TAG, "iOplusBluetoothManager null");
                        str2 = str2;
                    }
                }
            } catch (RemoteException e) {
                Log.e(str2, "", e);
            }
            return z;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean closeBtAbnomalMonitor(String str, List<String> list, OplusBluetoothMonitorCallback oplusBluetoothMonitorCallback) {
        debugLog("enter closeBtAbnomalMonitor");
        int size = list.size();
        String str2 = TAG;
        if (size == 0) {
            Log.w(TAG, "params flags is null");
            return false;
        }
        boolean z = false;
        this.mServiceLock.readLock().lock();
        try {
            try {
                OplusBtMonitorCallbackWrapper remove = this.mBluetoothMonitorClients.remove(oplusBluetoothMonitorCallback);
                if (remove == null) {
                    debugLog("could not find callback wrapper");
                    str2 = str2;
                } else {
                    IOplusBluetoothManager asInterface = IOplusBluetoothManager.Stub.asInterface(this.mBluetoothAdapter.getBluetoothManager().asBinder().getExtension());
                    str2 = str2;
                    if (asInterface != null) {
                        boolean unregisterBtMonitStateCallback = asInterface.unregisterBtMonitStateCallback(str, list, remove);
                        z = unregisterBtMonitStateCallback;
                        str2 = unregisterBtMonitStateCallback;
                    }
                }
            } catch (RemoteException e) {
                Log.e(str2, "", e);
            }
            return z;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean oplusSetBTCTddMode(int tddMode) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "oplusSetBTCTddMode register null!");
            return false;
        }
        boolean result = false;
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    result = mOplusBluetooth.oplusSetBTCTddMode(tddMode);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return result;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean allowToEnableFddMode() {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "allowToEnableFddMode register null!");
            return true;
        }
        boolean result = true;
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    result = mOplusBluetooth.allowToEnableFddMode();
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return result;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void senselessConnectionStartLeAdvertising(AdvertiseSettings settings, AdvertiseData advertiseData, AdvertiseData scanResponse, AdvertiseCallback appCallback) {
        if (!checkPermissions()) {
            return;
        }
        AdvertiseSettings.Builder newSettingsBuilder = new AdvertiseSettings.Builder();
        newSettingsBuilder.setAdvertiseMode(settings.getMode());
        newSettingsBuilder.setTxPowerLevel(settings.getTxPowerLevel());
        newSettingsBuilder.setConnectable(settings.isConnectable());
        newSettingsBuilder.setDiscoverable(settings.isDiscoverable());
        newSettingsBuilder.setTimeout(settings.getTimeout());
        if (BACKUP_RESTORE_PKG_NAMES.contains(getCallerPkgName())) {
            newSettingsBuilder.setAdvertiseMode(3);
            newSettingsBuilder.setOwnAddressType(settings.getOwnAddressType());
        } else {
            newSettingsBuilder.setOwnAddressType(254);
        }
        AdvertiseSettings newSettings = newSettingsBuilder.build();
        newSettings.setIsSenselessAdv(true);
        BluetoothLeAdvertiser advertiser = this.mBluetoothAdapter.getBluetoothLeAdvertiser();
        advertiser.startAdvertising(newSettings, advertiseData, scanResponse, appCallback);
    }

    public void senselessConnectionStartLeAdvertisingSet(AdvertisingSetParameters parameters, AdvertiseData advertiseData, AdvertiseData scanResponse, PeriodicAdvertisingParameters periodicParameters, AdvertiseData periodicData, AdvertisingSetCallback callback) {
        if (!checkPermissions()) {
            return;
        }
        parameters.setIsSenselessAdv(true);
        BluetoothLeAdvertiser advertiser = this.mBluetoothAdapter.getBluetoothLeAdvertiser();
        advertiser.startAdvertisingSet(parameters, advertiseData, scanResponse, periodicParameters, periodicData, callback);
    }

    public void senselessConnectionStartLeScan(List<ScanFilter> filters, ScanSettings settings, ScanCallback callback) {
        if (!checkPermissions()) {
            return;
        }
        settings.setIsSenselessScan(true);
        BluetoothLeScanner scanner = this.mBluetoothAdapter.getBluetoothLeScanner();
        scanner.startScan(filters, settings, callback);
    }

    public boolean isHDTSupported(BluetoothDevice device) {
        return false;
    }

    public int getA2dpTransmissionPath() {
        return 1;
    }

    public void setHDTEnable(boolean enable) {
    }

    public void sendDataToController(byte[] data) {
    }

    public void setSpatialAudioState(String deviceAddr, boolean spatialaudio, AttributionSource attributionSource) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "setSpatialAudioState register null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.setSpatialAudioState(deviceAddr, spatialaudio, attributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class OplusBtMonitorCallbackWrapper extends IOplusBluetoothManagerCallback.Stub {
        private OplusBluetoothMonitorCallback mCallback;

        public OplusBtMonitorCallbackWrapper(OplusBluetoothMonitorCallback callback) {
            this.mCallback = callback;
        }

        public void startRegistration() {
            BluetoothAdapterExtImpl.this.mBluetoothMonitorClients.put(this.mCallback, this);
        }

        @Override // android.bluetooth.IOplusBluetoothManagerCallback
        public void onBluetoothManagerMonitor(String monitorEvent, Map monitResult) {
            BluetoothAdapterExtImpl.this.debugLog("enter onBluetoothManagerMonitor");
            if (this.mCallback != null) {
                this.mCallback.onBluetoothMonitor(monitorEvent, monitResult);
            }
        }

        public OplusBluetoothMonitorCallback getCallback() {
            return this.mCallback;
        }
    }

    public void setInsecureRfcommEnhanceMode(String address, String uuid, int port, int mode) {
        debugLog("set insecure rfcomm mode " + mode);
        try {
            if (mOplusBluetooth == null) {
                Log.w(TAG, "setInsecureRfcommEnhanceMode mOplusBluetooth null!");
                return;
            }
            try {
                this.mServiceLock.readLock().lock();
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.setInsecureRfcommEnhanceMode(address, uuid, port, mode);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean createBondOutOfBand(int transport, BluetoothDevice device, OplusBluetoothOobData remoteP192Data, OplusBluetoothOobData remoteP256Data, AttributionSource attributionSource) {
        debugLog("createBondOutOfBand transport is " + transport);
        if (mOplusBluetooth == null) {
            Log.e(TAG, "createBondOutOfBand mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    Log.e(TAG, "mOplusBluetooth.createBondOutOfBand");
                    return mOplusBluetooth.createBondOutOfBand(transport, device, remoteP192Data, remoteP256Data, attributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void generateLocalOobData(int transport, IOplusBluetoothOobDataCallback callback, AttributionSource attributionSource) {
        debugLog("generateLocalOobData transport is " + transport);
        if (mOplusBluetooth == null) {
            Log.e(TAG, "createBondOutOfBand mOplusBluetooth null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    Log.e(TAG, "mOplusBluetooth.generateLocalOobData");
                    mOplusBluetooth.generateLocalOobData(transport, callback, attributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int getRemoteClass(BluetoothDevice device) {
        if (!checkPermissions() || mOplusBluetooth == null) {
            return OplusBluetoothClass.Device.UNKNOWN;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.getRemoteClass(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return OplusBluetoothClass.Device.UNKNOWN;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isSupportAbsoluteVolume(BluetoothDevice device) {
        debugLog("isSupportAbsoluteVolume()");
        if (mOplusBluetooth == null) {
            Log.e(TAG, "isSupportAbsoluteVolume mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.isSupportAbsoluteVolume(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isAbsoluteVolumeOn(BluetoothDevice device) {
        debugLog("isAbsoluteVolumeOn()");
        if (mOplusBluetooth == null) {
            Log.e(TAG, "isAbsoluteVolumeOn mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.isAbsoluteVolumeOn(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isPreferAbsoluteVolumeOff(BluetoothDevice device) {
        debugLog("isPreferAbsoluteVolumeOff()");
        if (mOplusBluetooth == null) {
            Log.e(TAG, "isPreferAbsoluteVolumeOff mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.isPreferAbsoluteVolumeOff(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean setAbsoluteVolumeOn(BluetoothDevice device, boolean on) {
        debugLog("setAbsoluteVolumeOn()");
        if (mOplusBluetooth == null) {
            Log.e(TAG, "setAbsoluteVolumeOn mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.setAbsoluteVolumeOn(device, on);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public OplusBluetoothQoSData getLinkStatus() {
        if (!checkPermissions()) {
            debugLog("caller has insufficient permission to get link status");
            return null;
        }
        if (mOplusBluetooth == null) {
            debugLog("mOplusBluetooth null");
            return null;
        }
        this.mServiceLock.readLock().lock();
        try {
            return mOplusBluetooth.getLinkStatus();
        } catch (RemoteException e) {
            Log.e(TAG, "getLinkStatus remote exception");
            return null;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void setConfigDelayReport(BluetoothDevice device, String avPlayer, int delayReport) {
        debugLog("setConfigDelayReport()");
        if (mOplusBluetooth == null) {
            Log.e(TAG, "setConfigDelayReport mOplusBluetooth null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.setConfigDelayReport(device, avPlayer, delayReport);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int getRemoteDelayReport(BluetoothDevice device) {
        debugLog("getRemoteDelayReport()");
        if (mOplusBluetooth == null) {
            Log.e(TAG, "getRemoteDelayReport mOplusBluetooth null!");
            return -1;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.getRemoteDelayReport(device);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return -1;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int getConfigDelayReport(BluetoothDevice device, String avPlayer) {
        debugLog("getConfigDelayReport()");
        if (mOplusBluetooth == null) {
            Log.e(TAG, "getConfigDelayReport mOplusBluetooth null!");
            return -1;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.getConfigDelayReport(device, avPlayer);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return -1;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean setApplicationBleScanMode(int appUid, String appName, int mode) {
        if (mOplusBluetooth == null) {
            Log.e(TAG, "setApplicationBleScanMode mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.setApplicationBleScanMode(appUid, appName, mode);
                }
            } catch (Exception e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean isCallSwitchSupported(BluetoothDevice device, AttributionSource attributionSource) {
        debugLog("isCallSwitchSupported()");
        if (mOplusBluetooth == null) {
            Log.e(TAG, "isCallSwitchSupported mOplusBluetooth null!");
            return false;
        }
        long features = 0;
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    features = mOplusBluetooth.getRemoteOplusFeatures(device, attributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return (features & 1) == 1;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void smartAudioEchoTest(int echo_cmd_id, int message_type, int echo_p1, int echo_p2) {
        debugLog("smartAudioEchoTest()");
        if (mOplusBluetooth == null) {
            Log.e(TAG, "smartAudioEchoTest mOplusBluetooth null!");
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.smartAudioEchoTest(echo_cmd_id, message_type, echo_p1, echo_p2);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void debugLog(String msg) {
        if (DBG) {
            Log.d(TAG, msg);
        }
    }

    private boolean checkPermissions() {
        int ret;
        IBinder b = ServiceManager.getService("activity");
        IActivityManager am = IActivityManager.Stub.asInterface(b);
        try {
            ret = am.checkPermission("com.oplus.permission.safe.SECURITY", Binder.getCallingPid(), Binder.getCallingUid());
        } catch (RemoteException e) {
            Log.e(TAG, "am remote exception");
            ret = -1;
        }
        return ret == 0;
    }

    private String getCallerPkgName() {
        int uid = Binder.getCallingUid();
        Log.w(TAG, "uid is " + uid);
        IBinder b = ServiceManager.getService("package");
        IPackageManager iPackageManager = IPackageManager.Stub.asInterface(b);
        if (iPackageManager == null) {
            return "null";
        }
        try {
            String packageName = iPackageManager.getNameForUid(uid);
            return packageName;
        } catch (RemoteException e) {
            Log.w(TAG, "remote exception");
            return "null";
        }
    }

    public boolean updateEirManufactureSpecificData(int featureId, int dataLength, String manufacSpecData) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "oplusUpdateEirManufactureSpecificData mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.updateEirManufactureSpecificData(featureId, dataLength, manufacSpecData);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean enableBrOptimizeParams(String btAddr, int btTransport, int featureID, boolean enableAutoFlush, int flushTimout, boolean enableLongDisMode, int transportRate, int maxPayload) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "oplusEnableBrOptimizeParams mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.enableBrOptimizeParams(btAddr, btTransport, featureID, enableAutoFlush, flushTimout, enableLongDisMode, transportRate, maxPayload);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean disableBrOptimizeParams(String btAddr, int btTransport, int featureID, boolean enableAutoFlush, boolean enableLongDisMode) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "oplusDisableBrOptimizeParams mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.disableBrOptimizeParams(btAddr, btTransport, featureID, enableAutoFlush, enableLongDisMode);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public boolean setBluetoothDeviceCod(BluetoothDevice device, int cod, AttributionSource attributionSource) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "oplusDisableBrOptimizeParams mOplusBluetooth null!");
            return false;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.setBluetoothDeviceCod(device, cod, attributionSource);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return false;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int initChre(String appId) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "initChre: mOplusBluetooth null!");
            return -1;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.initChre(appId);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return -1;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void deinitChre(String appId) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "deinitChre: mOplusBluetooth null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.deinitChre(appId);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public int startChreScan(String appId, List<ScanFilter> hwFilters, byte[] oemData, ScanSettings settings, int cacheExpireMs, ScanCallback callback) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "startChreScan: mOplusBluetooth null!");
            return -1;
        }
        OplusChreScanCallback scanCallback = new OplusChreScanCallback(callback);
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    return mOplusBluetooth.startChreScan(appId, hwFilters, oemData, settings, cacheExpireMs, scanCallback);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
            return -1;
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    public void stopChreScan(String appId) {
        if (mOplusBluetooth == null) {
            Log.w(TAG, "stopChreScan: mOplusBluetooth null!");
            return;
        }
        this.mServiceLock.readLock().lock();
        try {
            try {
                if (mOplusBluetooth != null) {
                    mOplusBluetooth.stopChreScan(appId);
                }
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.mServiceLock.readLock().unlock();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class OplusChreScanCallback extends IOplusChreScanCallback.Stub {
        private ScanCallback mCallback;

        public OplusChreScanCallback(ScanCallback callback) {
            this.mCallback = callback;
        }

        @Override // android.bluetooth.le.IOplusChreScanCallback
        public void onScanResult(int callbackType, ScanResult result) {
            if (this.mCallback != null) {
                this.mCallback.onScanResult(callbackType, result);
            }
        }

        @Override // android.bluetooth.le.IOplusChreScanCallback
        public void onBatchScanResults(List<ScanResult> results) {
            if (this.mCallback != null) {
                this.mCallback.onBatchScanResults(results);
            }
        }

        @Override // android.bluetooth.le.IOplusChreScanCallback
        public void onScanFailed(int errorCode) {
            Log.i(BluetoothAdapterExtImpl.TAG, "OplusChreScanCallback onScanFailed errorCode = " + errorCode);
            if (this.mCallback != null) {
                this.mCallback.onScanFailed(errorCode);
            }
        }

        public ScanCallback getCallback() {
            return this.mCallback;
        }
    }
}
