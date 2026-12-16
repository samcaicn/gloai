package com.oplus.hypermode;

import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.hypermode.IOplusHyperMode;
import com.oplus.wrapper.os.ServiceManager;
import com.oplus.wrapper.os.SystemProperties;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusHyperModeManager {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String TAG = "OplusHyperModeManager";
    private IOplusHyperMode mOplusHyperMode;

    public OplusHyperModeManager() {
        IBinder binder = ServiceManager.getService("oplushypermode");
        if (binder == null) {
            Log.d(TAG, "OplusHyperModeService is null");
        } else if (this.mOplusHyperMode != IOplusHyperMode.Stub.asInterface(binder)) {
            this.mOplusHyperMode = IOplusHyperMode.Stub.asInterface(binder);
        }
    }

    public void hyperModeSwitch(boolean onoff) {
        if (DEBUG) {
            Log.d(TAG, "hyperModeSwitch, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid() + ", onoff: " + onoff);
        }
        try {
            this.mOplusHyperMode.hyperModeSwitch(onoff);
        } catch (RemoteException e) {
            Log.e(TAG, "hyperModeSwitch failed, err: " + e);
        }
    }

    public void excuteHyperSmooths() {
        if (DEBUG) {
            Log.d(TAG, "excuteHyperSmooths, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            this.mOplusHyperMode.excuteHyperSmooths();
        } catch (RemoteException e) {
            Log.e(TAG, "excuteHyperSmooths failed, err: " + e);
        }
    }

    public long getStartupControlTimes(int mode) {
        if (DEBUG) {
            Log.d(TAG, "getStartupControlTimes, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            long result = this.mOplusHyperMode.getStartupControlTimes(mode);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getStartupControlTimes failed, err: " + e);
            return 0L;
        }
    }

    public long getCpuOptimizationTimes(int mode) {
        if (DEBUG) {
            Log.d(TAG, "getCpuOptimizationTimes, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            long result = this.mOplusHyperMode.getCpuOptimizationTimes(mode);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getCpuOptimizationTimes failed, err: " + e);
            return 0L;
        }
    }

    public long getHotPageProtectNum() {
        if (DEBUG) {
            Log.d(TAG, "getHotPageProtectNum, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            long result = this.mOplusHyperMode.getHotPageProtectNum();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getHotPageProtectNum failed, err: " + e);
            return 0L;
        }
    }

    public long getClickOptimizationTime() {
        if (DEBUG) {
            Log.d(TAG, "getClickOptimizationTime, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            long result = this.mOplusHyperMode.getClickOptimizationTime();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getClickOptimizationTime failed, err: " + e);
            return 0L;
        }
    }

    public long getColdStartupOptimizationTime() {
        if (DEBUG) {
            Log.d(TAG, "getColdStartupOptimizationTime, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            long result = this.mOplusHyperMode.getColdStartupOptimizationTime();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getColdStartupOptimizationTime failed, err: " + e);
            return 0L;
        }
    }

    public long getColdStartupOptimizationTimes() {
        if (DEBUG) {
            Log.d(TAG, "getColdStartupOptimizationTimes, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            long result = this.mOplusHyperMode.getColdStartupOptimizationTimes();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getColdStartupOptimizationTime failed, err: " + e);
            return 0L;
        }
    }

    public long getAppPrecompileNum() {
        if (DEBUG) {
            Log.d(TAG, "getAppPrecompileNum, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            long result = this.mOplusHyperMode.getAppPrecompileNum();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getAppPrecompileNum failed, err: " + e);
            return 0L;
        }
    }

    public long getMemoryOptimizationSize() {
        if (DEBUG) {
            Log.d(TAG, "getMemoryOptimizationSize, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            long result = this.mOplusHyperMode.getMemoryOptimizationSize();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getMemoryOptimizationSize failed, err: " + e);
            return 0L;
        }
    }

    public float getFluencyIncreaseRatio() {
        if (DEBUG) {
            Log.d(TAG, "getFluencyIncreaseRatio, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            float result = this.mOplusHyperMode.getFluencyIncreaseRatio();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getFluencyIncreaseRatio failed, err: " + e);
            return 0.0f;
        }
    }

    public Map<String, String> getAvailableRes() {
        Map<String, String> result = new HashMap<>();
        if (DEBUG) {
            Log.d(TAG, "getAvailableRes, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            Map<String, String> result2 = this.mOplusHyperMode.getAvailableRes();
            return result2;
        } catch (RemoteException e) {
            Log.e(TAG, "getAvailableRes failed, err: " + e);
            return result;
        }
    }

    public int hyperModeResRequest(String name, String value) {
        if (DEBUG) {
            Log.d(TAG, "hyperModeResRequest, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            int result = this.mOplusHyperMode.hyperModeResRequest(name, value);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "hyperModeResRequest failed, err: " + e);
            return -1;
        }
    }

    public String getHyperModeResInfo(String name) {
        if (DEBUG) {
            Log.d(TAG, "getHyperModeResInfo, uid: " + Binder.getCallingUid() + ", pid: " + Binder.getCallingPid());
        }
        try {
            String result = this.mOplusHyperMode.getHyperModeResInfo(name);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getHyperModeResInfo failed, err: " + e);
            return null;
        }
    }
}
