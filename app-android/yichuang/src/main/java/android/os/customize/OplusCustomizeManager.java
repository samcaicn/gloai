package android.os.customize;

import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.customize.IOplusCustomizeService;
import android.util.ArrayMap;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusCustomizeManager {
    public static final int FLAG_BUSINESS = 1;
    public static final int FLAG_INVALID = 2;
    public static final int FLAG_OPEN_MARKET = 0;
    public static final String SERVICE_NAME = "opluscustomize";
    private static final String TAG = "OplusCustomizeManager";
    private static volatile OplusCustomizeManager sInstance;
    private IOplusCustomizeService mCustService;
    private static final Object mLock = new Object();
    private static final Object mServiceLock = new Object();
    private static final ArrayMap<String, IBinder> mDeviceManagerCache = new ArrayMap<>();

    private OplusCustomizeManager() {
    }

    public static final OplusCustomizeManager getInstance() {
        OplusCustomizeManager oplusCustomizeManager;
        if (sInstance == null) {
            synchronized (mLock) {
                if (sInstance == null) {
                    sInstance = new OplusCustomizeManager();
                }
                oplusCustomizeManager = sInstance;
            }
            return oplusCustomizeManager;
        }
        return sInstance;
    }

    public boolean isPlatformSigned(int uid) {
        getOplusCustomizeManagerService();
        if (this.mCustService != null) {
            try {
                boolean ret = this.mCustService.isPlatformSigned(uid);
                return ret;
            } catch (RemoteException e) {
                Log.i(TAG, "getOplusMdmManager error!");
                e.printStackTrace();
                return false;
            }
        }
        throw new SecurityException("OplusCustomizeService is not ready");
    }

    public void checkPermission() throws SecurityException {
        getOplusCustomizeManagerService();
        if (this.mCustService != null) {
            try {
                this.mCustService.checkPermission();
                return;
            } catch (RemoteException e) {
                Log.i(TAG, "getOplusMdmManager error!");
                e.printStackTrace();
                return;
            }
        }
        throw new SecurityException("OplusCustomizeService is not ready");
    }

    public boolean isOTAUpdated() throws SecurityException {
        getOplusCustomizeManagerService();
        if (this.mCustService != null) {
            try {
                boolean ret = this.mCustService.isOTAUpdated();
                return ret;
            } catch (RemoteException e) {
                Log.i(TAG, "getOplusMdmManager error!");
                e.printStackTrace();
                return false;
            }
        }
        throw new SecurityException("OplusCustomizeService is not ready");
    }

    private IOplusCustomizeService getOplusCustomizeManagerService() {
        IOplusCustomizeService iOplusCustomizeService;
        synchronized (mServiceLock) {
            if (this.mCustService == null) {
                this.mCustService = IOplusCustomizeService.Stub.asInterface(ServiceManager.getService(SERVICE_NAME));
            }
            iOplusCustomizeService = this.mCustService;
        }
        return iOplusCustomizeService;
    }

    public boolean isSimUnlockedState() {
        getOplusCustomizeManagerService();
        if (this.mCustService != null) {
            try {
                boolean ret = this.mCustService.isSimUnlockedState();
                return ret;
            } catch (RemoteException e) {
                Log.i(TAG, "isSimUnlockedState error!");
                e.printStackTrace();
                return false;
            }
        }
        throw new SecurityException("OplusCustomizeService is not ready");
    }

    public final IBinder getDeviceManagerServiceByName(String strManagerName) {
        synchronized (mDeviceManagerCache) {
            getOplusCustomizeManagerService();
            if (this.mCustService != null) {
                try {
                    if (mDeviceManagerCache.containsKey(strManagerName)) {
                        return mDeviceManagerCache.get(strManagerName);
                    }
                    IBinder manager = this.mCustService.getDeviceManagerServiceByName(strManagerName);
                    if (manager != null) {
                        mDeviceManagerCache.put(strManagerName, manager);
                    }
                    return manager;
                } catch (RemoteException e) {
                    Log.i(TAG, "getOplusMdmManager error!");
                    e.printStackTrace();
                }
            }
            return null;
        }
    }

    public int readBusinessFlag() {
        getOplusCustomizeManagerService();
        if (this.mCustService != null) {
            try {
                int ret = this.mCustService.readBusinessFlag();
                return ret;
            } catch (RemoteException e) {
                Log.i(TAG, "readBusinessFlag error: " + e);
                return 2;
            }
        }
        Log.i(TAG, "OplusCustomizeService is not ready");
        return 2;
    }

    public void writeBusinessFlag(int flag) {
        getOplusCustomizeManagerService();
        if (this.mCustService != null) {
            try {
                this.mCustService.writeBusinessFlag(flag);
                return;
            } catch (RemoteException e) {
                Log.i(TAG, "writeBusinessFlag error: " + e);
                return;
            }
        }
        Log.i(TAG, "OplusCustomizeService is not ready");
    }
}
