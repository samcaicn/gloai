package android.hardware.display;

import android.hardware.display.IDisplayManager;
import android.hardware.display.IOplusDisplayManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import android.util.Singleton;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class OplusDisplayManager {
    private static final int DEFAULT_BACKLIGHT = 125;
    private static final Singleton<IOplusDisplayManager> IOplusDisplayManagerSingleton = new Singleton<IOplusDisplayManager>() { // from class: android.hardware.display.OplusDisplayManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOplusDisplayManager m366create() {
            try {
                IBinder b = ServiceManager.getService("display");
                IDisplayManager dm = IDisplayManager.Stub.asInterface(b);
                IBinder extbinder = dm.asBinder().getExtension();
                return IOplusDisplayManager.Stub.asInterface(extbinder);
            } catch (RemoteException e) {
                Log.e(OplusDisplayManager.TAG, "create OplusDisplayManagerServiceEnhance singleton failed: " + e.getMessage());
                return null;
            }
        }
    };
    private static final String TAG = "OplusDisplayManager";

    private static IOplusDisplayManager getService() {
        return (IOplusDisplayManager) IOplusDisplayManagerSingleton.get();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    private static class LazyHolder {
        private static final OplusDisplayManager INSTANCE = new OplusDisplayManager();

        private LazyHolder() {
        }
    }

    public static OplusDisplayManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    public void setSpecBrightness(int gear, String reason, int rate) {
        try {
            IOplusDisplayManager service = getService();
            if (service != null) {
                service.setSpecBrightness(gear, reason, rate);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setSpecBrightness error: " + e.getMessage());
        }
    }

    public void setFakeLux(int displayId, boolean on, int type, int fakeLux) {
        try {
            IOplusDisplayManager service = getService();
            if (service != null) {
                service.setFakeLux(displayId, on, type, fakeLux);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setFakeLux error: " + e.getMessage());
        }
    }

    public IBinder getPhysicalDisplayToken(long physicalDisplayId) {
        try {
            IOplusDisplayManager service = getService();
            if (service != null) {
                return service.getPhysicalDisplayToken(physicalDisplayId);
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getPhysicalDisplayToken error: " + e.getMessage());
            return null;
        }
    }

    public Bundle getScreenProductionTime() {
        try {
            IOplusDisplayManager service = getService();
            if (service == null) {
                return null;
            }
            Bundle info = service.getScreenProductionTime();
            return info;
        } catch (RemoteException e) {
            Log.e(TAG, "getScreenProductionTime error: " + e.getMessage());
            return null;
        }
    }

    public Bundle getScreenMultiBitsSupport() {
        try {
            IOplusDisplayManager service = getService();
            if (service == null) {
                return null;
            }
            Bundle info = service.getScreenMultiBitsSupport();
            return info;
        } catch (RemoteException e) {
            Log.e(TAG, "getScreenMultiBitsSupport error: " + e.getMessage());
            return null;
        }
    }

    public boolean isSupportSinglePulseDimming() {
        try {
            IOplusDisplayManager service = getService();
            if (service == null) {
                return false;
            }
            boolean ret = service.isSupportSinglePulseDimming();
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "isSupportSinglePulseDimming get error: " + e.getMessage());
            return false;
        }
    }

    public boolean isSupportSinglePulseDimmingInEyeProtect() {
        try {
            IOplusDisplayManager service = getService();
            if (service == null) {
                return false;
            }
            boolean ret = service.isSupportSinglePulseDimmingInEyeProtect();
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "isSupportSinglePulseDimmingInEyeProtect get error: " + e.getMessage());
            return false;
        }
    }

    public boolean isSupportUpgradeUIDevices() {
        try {
            IOplusDisplayManager service = getService();
            if (service == null) {
                return false;
            }
            boolean ret = service.isSupportUpgradeUIDevices();
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "isSupportUpgradeUIDevices get error: " + e.getMessage());
            return false;
        }
    }

    public void setGameEyeProtState(String pkgName, int status) {
        try {
            IOplusDisplayManager service = getService();
            if (service != null) {
                service.setGameEyeProtState(pkgName, status);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setGameEyeProtState get error: " + e.getMessage());
        }
    }

    public boolean isEyeProtBlackListGame(String pkgName) {
        try {
            IOplusDisplayManager service = getService();
            if (service == null) {
                return true;
            }
            boolean ret = service.isEyeProtBlackListGame(pkgName);
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "isEyeProtBlackListGame get error: " + e.getMessage());
            return true;
        }
    }

    public void setFatigueStatus(int status) {
        try {
            IOplusDisplayManager service = getService();
            if (service != null) {
                service.setFatigueStatus(status);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setFatigueStatus get error: " + e.getMessage());
        }
    }

    public void setGameColorSpaceData(String pkgName, int status, int mode, String data) {
        try {
            IOplusDisplayManager service = getService();
            if (service != null) {
                service.setGameColorSpaceData(pkgName, status, mode, data);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setGameColorSpaceData get error: " + e.getMessage());
        }
    }

    public boolean isGameColorSpaceBlackList(String pkgName) {
        try {
            IOplusDisplayManager service = getService();
            if (service == null) {
                return true;
            }
            boolean ret = service.isGameColorSpaceBlackList(pkgName);
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "isGameColorSpaceBlackList get error: " + e.getMessage());
            return true;
        }
    }

    public boolean isGameSceneBeautifyWhiteList(String pkgName) {
        try {
            IOplusDisplayManager service = getService();
            if (service == null) {
                return false;
            }
            boolean ret = service.isGameSceneBeautifyWhiteList(pkgName);
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "isGameSceneBeautifyWhiteList get error: " + e.getMessage());
            return false;
        }
    }

    public boolean setAutoBrightnessAdj(float value) {
        try {
            IOplusDisplayManager service = getService();
            if (service != null) {
                return service.setAutoBrightnessAdj(value);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setAutoBrightnessAdj get error: " + e.getMessage());
        }
        return false;
    }

    public void connectWifiDisplay(String address) throws RemoteException {
        IOplusDisplayManager service = getService();
        if (service != null) {
            service.connectWifiDisplay(address);
        }
    }

    public void startWifiDisplayScan() throws RemoteException {
        IOplusDisplayManager service = getService();
        if (service != null) {
            service.startWifiDisplayScan();
        }
    }

    public void stopWifiDisplayScan() throws RemoteException {
        IOplusDisplayManager service = getService();
        if (service != null) {
            service.stopWifiDisplayScan();
        }
    }

    public void setTemporaryAutoBrightnessAdjustment(float adjustment) throws RemoteException {
        IOplusDisplayManager service = getService();
        if (service != null) {
            service.setTemporaryAutoBrightnessAdjustment(adjustment);
        }
    }

    public void setTemporaryBrightness(int displayId, float brightness) throws RemoteException {
        IOplusDisplayManager service = getService();
        if (service != null) {
            service.setTemporaryBrightness(displayId, brightness);
        }
    }

    public void setDisplayPowerMode(int mode) throws RemoteException {
        IOplusDisplayManager service = getService();
        if (service != null) {
            service.setDisplayPowerMode(mode);
        }
    }

    public void setFakeCct(int displayId, boolean on, int cct) {
        try {
            IOplusDisplayManager service = getService();
            if (service != null) {
                service.setFakeCct(displayId, on, cct);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setFakeCct error: " + e.getMessage());
        }
    }

    public int getBacklightFromNit(int displayId, float nit) {
        try {
            IOplusDisplayManager service = getService();
            if (service == null) {
                return 125;
            }
            int ret = service.getBacklightFromNit(displayId, nit);
            return ret;
        } catch (RemoteException e) {
            Log.e(TAG, "getBacklightFromNit error: " + e.getMessage());
            return 125;
        }
    }
}
