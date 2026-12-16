package com.oplus.screenmode;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import com.oplus.screenmode.IOplusScreenMode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusDisplayModeManager {
    private static final int DEBUG_CALLER_DEPTH = 8;
    private static final String KEY_DEATH_BINDER = "deathBinder";
    private static final String KEY_DEATH_LISTENER = "deathListener";
    private static final String OPLUS_SCREENMODE_SERVICE_NAME = "oplusscreenmode";
    private static final String TAG = "OplusDisplayModeManager";
    private static final int VALUE_DEATH_LISTENER = 1;
    private static final int VALUE_NO_DEATH_LISTENER = -1;
    private final Binder mBinder;
    private Binder mToken;
    private static final boolean OPLUS_DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.compat.debug", false);
    private static IOplusScreenMode sScreenModeService = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class InstanceHolder {
        static final OplusDisplayModeManager INSTANCE = new OplusDisplayModeManager();

        private InstanceHolder() {
        }
    }

    private OplusDisplayModeManager() {
        this.mBinder = new Binder();
        this.mToken = null;
        init();
    }

    private static void init() {
        synchronized (OplusDisplayModeManager.class) {
            if (sScreenModeService != null) {
                Log.e(TAG, "has been initialized.");
                return;
            }
            Trace.traceBegin(8L, "initoppposcreenmode");
            IBinder binder = ServiceManager.getService(OPLUS_SCREENMODE_SERVICE_NAME);
            if (binder == null) {
                Log.e(TAG, "failed to get oppposcreenmode service:binder null");
            } else {
                sScreenModeService = IOplusScreenMode.Stub.asInterface(binder);
            }
            if (OPLUS_DEBUG) {
                Log.d(TAG, " init end,service == null ? " + (sScreenModeService == null));
            }
            Trace.traceEnd(8L);
            if (DEBUG) {
                Log.d(TAG, "OplusDisplayModeManager init.");
            }
        }
    }

    public static OplusDisplayModeManager getInstance() {
        OplusDisplayModeManager instance = InstanceHolder.INSTANCE;
        init();
        return instance;
    }

    public void enterPSMode(boolean enter) {
        enterPSModeOnRate(enter, 7);
    }

    public void enterPSModeOnRate(boolean enter, int rate) {
        if (enter && this.mToken == null) {
            this.mToken = new Binder();
        }
        enterPSModeOnRateWithToken(enter, rate, this.mToken);
    }

    public boolean setHighTemperatureStatus(int status, int rate) {
        Log.d(TAG, "High Temperature Status " + status + "," + rate);
        if (sScreenModeService != null) {
            try {
                return sScreenModeService.setHighTemperatureStatus(status, rate);
            } catch (RemoteException e) {
                Log.e(TAG, "requestRefreshRate failed!", e);
                return false;
            }
        }
        if (OPLUS_DEBUG) {
            Log.d(TAG, "setHighTemperatureStatus service unavailable!!");
        }
        return false;
    }

    public boolean setAppOverrideRefreshRate(String pkg, int settingMode, int rate) {
        Log.d(TAG, "User Override RefreshRate " + pkg + "," + rate);
        if (sScreenModeService != null) {
            try {
                return sScreenModeService.setAppOverrideRefreshRate(pkg, settingMode, rate);
            } catch (RemoteException e) {
                Log.e(TAG, "setAppOverrideRefreshRate failed!", e);
                return false;
            }
        }
        if (OPLUS_DEBUG) {
            Log.d(TAG, "setAppOverrideRefreshRate service unavailable!!");
        }
        return false;
    }

    public int getAppOverrideRefreshRate(String pkg, int settingMode) {
        if (sScreenModeService != null) {
            try {
                return sScreenModeService.getAppOverrideRefreshRate(pkg, settingMode);
            } catch (RemoteException e) {
                Log.e(TAG, "setAppOverrideRefreshRate failed!", e);
                return 0;
            }
        }
        if (OPLUS_DEBUG) {
            Log.d(TAG, "setAppOverrideRefreshRate service unavailable!!");
        }
        return 0;
    }

    public Bundle getAppOverrideRefreshRateList() {
        if (sScreenModeService != null) {
            try {
                return sScreenModeService.getAppOverrideRefreshRateList();
            } catch (RemoteException e) {
                Log.e(TAG, "setAppOverrideRefreshRate failed!", e);
                return null;
            }
        }
        if (OPLUS_DEBUG) {
            Log.d(TAG, "setAppOverrideRefreshRate service unavailable!!");
        }
        return null;
    }

    public boolean removeCustomizeRefreshRate(String pkg) {
        if (sScreenModeService != null) {
            try {
                return sScreenModeService.removeCustomizeRefreshRate(pkg);
            } catch (RemoteException e) {
                Log.e(TAG, "removeCustomizeRefreshRate failed!", e);
                return false;
            }
        }
        if (OPLUS_DEBUG) {
            Log.d(TAG, "removeCustomizeRefreshRate service unavailable!!");
        }
        return false;
    }

    public boolean removeAllCustomizeRefreshRate() {
        if (sScreenModeService != null) {
            try {
                return sScreenModeService.removeAllCustomizeRefreshRate();
            } catch (RemoteException e) {
                Log.e(TAG, "removeAllCustomizeRefreshRate failed!", e);
                return false;
            }
        }
        if (OPLUS_DEBUG) {
            Log.d(TAG, "removeAllCustomizeRefreshRate service unavailable!!");
        }
        return false;
    }

    public void enterPSModeOnRateWithToken(boolean enter, int rate, Binder token) {
        Log.d(TAG, " performance spec mode, " + enter + "," + rate);
        if (sScreenModeService != null) {
            try {
                sScreenModeService.enterPSModeOnRateWithToken(enter, rate, token);
                return;
            } catch (RemoteException e) {
                Log.e(TAG, "performance spec mode failed!", e);
                return;
            }
        }
        Log.w(TAG, "performance spec mode service unavailable!!");
    }

    public void overrideWindowRefreshRate(IBinder window, int refreshRateId) {
        if (sScreenModeService != null) {
            try {
                sScreenModeService.overrideWindowRefreshRate(window, refreshRateId);
            } catch (RemoteException e) {
                Log.e(TAG, "performance spec mode failed!", e);
            }
        }
    }

    public boolean isDisplayCompat(String packageName, int uid) {
        if (DEBUG) {
            Log.d(TAG, " isDisplayCompat, pkg:" + packageName);
        }
        if (sScreenModeService != null) {
            try {
                return sScreenModeService.isDisplayCompat(packageName, uid);
            } catch (RemoteException e) {
                Log.e(TAG, "isDisplayCompat failed!", e);
                return false;
            }
        }
        Log.w(TAG, "isDisplayCompat service unavailable!!");
        return false;
    }

    public boolean requestRefreshRate(int priority, int status, float rate, Bundle extra) {
        Log.d(TAG, "requestRefreshRate priority " + priority + " status " + status + " rate " + rate);
        if (sScreenModeService == null) {
            Log.e(TAG, "requestRefreshRate priority " + priority + " service unavailable!!");
            return false;
        }
        Bundle extraTemp = extra;
        if (extraTemp == null) {
            try {
                extraTemp = new Bundle();
            } catch (RemoteException e) {
                Log.e(TAG, "requestRefreshRate failed!", e);
                return false;
            }
        }
        int needDeathListener = extraTemp.getInt(KEY_DEATH_LISTENER, 1);
        if (needDeathListener != -1) {
            extraTemp.putBinder(KEY_DEATH_BINDER, this.mBinder);
        }
        return sScreenModeService.requestRefreshRateCommon(priority, status, rate, extraTemp);
    }
}
