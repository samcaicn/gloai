package com.oplus.vrr;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Singleton;
import android.util.Slog;
import com.oplus.vrr.IOPlusRefreshRate;
import com.oplus.vrr.IOPlusRefreshRateManager;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class OPlusRefreshRateManager implements IOPlusRefreshRateManager {
    public static final int ADFR_COVERWIN_WHITELIST = 0;
    public static final int ADFR_GAME_LIST = 1;
    public static final boolean DEBUG = true;
    public static final String OPLUS_VRR_SERVICE = "oplus_vrr_service";
    public static final String TAG = "VRR [OPlusRefreshRateManager]";
    public static final String PROPERTY_VRR = "persist.oplus.display.vrr";
    public static final String VRR_ENABLED = SystemProperties.get(PROPERTY_VRR, "0");
    public static final String PROPERTY_ADFR = "persist.oplus.display.vrr.adfr";
    public static final String ADFR_ENABLED = SystemProperties.get(PROPERTY_ADFR, "0");
    public static final String PROPERTY_ADFR_MULTI_DISPLAY_SUPPORT = "persist.oplus.display.vrr.adfr.muti.display.support";
    public static final String ADFR_MULTI_DISPLAY_SUPPORT = SystemProperties.get(PROPERTY_ADFR_MULTI_DISPLAY_SUPPORT, "0");
    public static final String PROPERTY_DEFECT_PANEL = "persist.oplus.display.vrr.defect.panel.mode";
    public static final String DEFECT_PANEL_MODE_ENABLE = SystemProperties.get(PROPERTY_DEFECT_PANEL, "0");
    public static final String PROPERTY_EXTEND_PANEL = "persist.oplus.display.vrr.extend.panel.mode";
    public static final String EXTEND_PANEL_MODE_ENABLE = SystemProperties.get(PROPERTY_EXTEND_PANEL, "0");
    public static final String PROPERTY_REFRESH_RATE_THREAD = "sys.oplus.display.refreshrate_thread";
    public static final boolean REFRESH_RATE_THREAD_ENABLE = !SystemProperties.get(PROPERTY_REFRESH_RATE_THREAD, "1").equals("0");
    public static final String PROPERTY_ADFR_SINGLE_PULSE_SUPPORT = "persist.oplus.display.vrr.adfr.single.pulse.support";
    public static final String ADFR_SINGLE_PULSE_SUPPORT = SystemProperties.get(PROPERTY_ADFR_SINGLE_PULSE_SUPPORT, "1");
    public static final String PROPERTY_HIGH_LOAD_REFRESH_RATE = "persist.oplus.display.vrr.high.load.refresh.rate";
    public static final boolean HIGH_LOAD_REFRESH_RATE_ENABLE = !SystemProperties.get(PROPERTY_HIGH_LOAD_REFRESH_RATE, "0").equals("0");
    private static final Singleton<IOPlusRefreshRate> SCREATOR = new Singleton<IOPlusRefreshRate>() { // from class: com.oplus.vrr.OPlusRefreshRateManager.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: create, reason: merged with bridge method [inline-methods] */
        public IOPlusRefreshRate m613create() {
            try {
                IBinder b = ServiceManager.getService(OPlusRefreshRateManager.OPLUS_VRR_SERVICE);
                if (b == null) {
                    Slog.d(OPlusRefreshRateManager.TAG, "can't get service binder: IOPlusRefreshRate");
                }
                IOPlusRefreshRate ret = IOPlusRefreshRate.Stub.asInterface(b);
                if (ret == null) {
                    Slog.d(OPlusRefreshRateManager.TAG, "can't get service interface: IOPlusRefreshRate");
                }
                return ret;
            } catch (Exception e) {
                Slog.w(OPlusRefreshRateManager.TAG, "can't get service interface: IOPlusRefreshRate");
                return null;
            }
        }
    };

    public static boolean hasADFRFeature() {
        boolean ret = !ADFR_ENABLED.equals("0");
        return ret;
    }

    public static boolean hasADFRMultiDisplaySupport() {
        boolean ret = !ADFR_MULTI_DISPLAY_SUPPORT.equals("0");
        Slog.i(TAG, "hasADFRMultiDisplaySupport return " + ret);
        return ret;
    }

    public static boolean defectPanelModeSupport() {
        boolean ret = !DEFECT_PANEL_MODE_ENABLE.equals("0");
        Slog.i(TAG, "isDefectPanelMode return " + ret);
        return ret;
    }

    public static boolean extendPanelModeSupport() {
        boolean ret = !EXTEND_PANEL_MODE_ENABLE.equals("0");
        Slog.i(TAG, "isExtendPanelMode return " + ret);
        return ret;
    }

    public static boolean adfrSinglePulseSupport() {
        boolean ret = ADFR_SINGLE_PULSE_SUPPORT.equals("1");
        Slog.i(TAG, "adfrSinglePulseSupport return " + ret);
        return ret;
    }

    public static String getADFRVersion() {
        return ADFR_ENABLED;
    }

    public static boolean hasVRRFeature() {
        boolean ret = VRR_ENABLED.equals("1");
        return ret;
    }

    public static IOPlusRefreshRate getDefault() {
        return (IOPlusRefreshRate) SCREATOR.get();
    }

    public static IOPlusRefreshRate getOPlusRefreshRateService() {
        try {
            IBinder b = ServiceManager.getService(OPLUS_VRR_SERVICE);
            if (b == null) {
                Slog.d(TAG, "can't get service binder: IOPlusRefreshRate");
            }
            IOPlusRefreshRate ret = IOPlusRefreshRate.Stub.asInterface(b);
            if (ret == null) {
                Slog.d(TAG, "can't get service interface: IOPlusRefreshRate");
            }
            return ret;
        } catch (Exception e) {
            Slog.w(TAG, "can't get service interface: IOPlusRefreshRate");
            return null;
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void setAppFrameRate(int frameRate, String pkgName, boolean strictMode, String keyDescription) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.setAppFrameRate(frameRate, pkgName, strictMode, keyDescription);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public boolean getAppLimitFpsCapability() {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                boolean enable = service.getAppLimitFpsCapability();
                return enable;
            } catch (RemoteException e) {
                return false;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return false;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void setExternalRefreshRateStatus(int status) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.setExternalRefreshRateStatus(status);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void updateDisplayModes(long physicalDisplayId) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.updateDisplayModes(physicalDisplayId);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public int findDisplayModeIdByPolicy(int policy, int displayId, int baseModeId) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                int policyMode = service.findDisplayModeIdByPolicy(policy, displayId, baseModeId);
                return policyMode;
            } catch (RemoteException e) {
                return baseModeId;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return baseModeId;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void screenStateChange(int displayId, int state) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.screenStateChange(displayId, state);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void screenStateChangeWarning(int displayId, int state) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.screenStateChangeWarning(displayId, state);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void notifyNitsChange(float nits) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.notifyNitsChange(nits);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void notifyBrightnessChange(int displayId, float brightness) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.notifyBrightnessChange(displayId, brightness);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void setRefreshRatePolicy(int displayId, float rate, int policy, boolean statusOn) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.setRefreshRatePolicy(displayId, rate, policy, statusOn);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public int getRefreshRatePolicy(float rate) {
        IOPlusRefreshRate service = getOPlusRefreshRateService();
        if (service != null) {
            try {
                int policy = service.getRefreshRatePolicy(rate);
                return policy;
            } catch (RemoteException e) {
                return 0;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return 0;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public boolean setVsyncConfig(int status, float appOffset, float sfOffset, String identity) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                boolean result = service.setVsyncConfig(status, appOffset, sfOffset, identity);
                return result;
            } catch (RemoteException e) {
                return false;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return false;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public int getModeType(int modeId) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                int modeType = service.getModeType(modeId);
                return modeType;
            } catch (RemoteException e) {
                return 0;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return 0;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void setLowFreqVideo(boolean enable) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.setLowFreqVideo(enable);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public float getPreferredFrameRate(String pkgName, String winName) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                float frameRate = service.getPreferredFrameRate(pkgName, winName);
                return frameRate;
            } catch (RemoteException e) {
                return -1.0f;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return -1.0f;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public boolean hasFlickerRisk() {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                boolean hasFlickerRisk = service.hasFlickerRisk();
                return hasFlickerRisk;
            } catch (RemoteException e) {
                return false;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return false;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void updateAccelerationPkgName(String pkgName, int targetFps, int currentFps) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.updateAccelerationPkgName(pkgName, targetFps, currentFps);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void setTgpaGameData(Bundle bundle) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                service.setTgpaGameData(bundle);
            } catch (RemoteException e) {
            }
        } else {
            Slog.w(TAG, "OPlusRefreshRate disconnected");
        }
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public boolean isGameAccelerationScene() {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                boolean isGameAccelerationScene = service.isGameAccelerationScene();
                return isGameAccelerationScene;
            } catch (RemoteException e) {
                return false;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return false;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public boolean isWhiteListGame(String pkgName) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                boolean isWhiteListGame = service.isWhiteListGame(pkgName);
                return isWhiteListGame;
            } catch (RemoteException e) {
                return false;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return false;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public List<String> getList(int listType) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                List<String> list = service.getList(listType);
                return list;
            } catch (RemoteException e) {
                return null;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return null;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public boolean setFrameRate(float frameRate, String windowTile, String pkgName, int pid) {
        IOPlusRefreshRate service = getDefault();
        if (service != null) {
            try {
                boolean success = service.setFrameRate(frameRate, windowTile, pkgName, pid);
                return success;
            } catch (RemoteException e) {
                return false;
            }
        }
        Slog.w(TAG, "OPlusRefreshRate disconnected");
        return false;
    }

    @Override // com.oplus.vrr.IOPlusRefreshRateManager
    public void requestRefreshRate(IOPlusRefreshRateManager.DisplayRefreshRateRequest request) {
        setRefreshRatePolicy(request.displayId, request.requestRefreshRate, request.policy, request.statusOn);
    }
}
