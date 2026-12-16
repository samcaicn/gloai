package com.mediatek.view.impl;

import android.content.pm.IPackageManager;
import android.os.Binder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Log;
import com.mediatek.appresolutiontuner.ResolutionTunerAppList;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.view.SurfaceExt;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class SurfaceExtimpl extends SurfaceExt {
    private static final String TAG = "SurfaceExt";
    private String mPackageName;
    private static final boolean ENABLE_WHITE_LIST = SystemProperties.getBoolean("debug.enable.whitelist", false);
    private static final int ENABLE_RESOLUTION_TUNING = SystemProperties.getInt("ro.vendor.app_resolution_tuner", 0);
    private static final String[] WHITE_LIST = new String[0];
    private static ResolutionTunerAppList mApplist = null;
    private static final boolean APP_RESOLUTION_TUNING_AI_ENABLE = Config.USER_CONFIG_DEFAULT_TYPE.equals(SystemProperties.get("ro.vendor.game_aisr_enable"));
    private boolean mIsContainPackageName = false;
    private boolean mIsScaledByGameMode = false;
    private float mXScaleValue = 1.0f;
    private float mYScaleValue = 1.0f;

    public boolean isInWhiteList() {
        if (ENABLE_WHITE_LIST) {
            return true;
        }
        if (WHITE_LIST == null || WHITE_LIST.length == 0) {
            return false;
        }
        String packageName = getCallerProcessName();
        if (WHITE_LIST == null || packageName == null) {
            return false;
        }
        for (String item : WHITE_LIST) {
            if (item.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    public void initResolutionTunner() {
        if (ENABLE_RESOLUTION_TUNING == 1 && mApplist == null) {
            this.mPackageName = getCallerProcessName();
            mApplist = getTunerList();
            this.mIsContainPackageName = mApplist.isScaledBySurfaceView(this.mPackageName);
            this.mIsScaledByGameMode = mApplist.isScaledByGameMode(this.mPackageName);
            if (mApplist.getScaleWidth(this.mPackageName) == 0.0f || mApplist.getScaleHeight(this.mPackageName) == 0.0f) {
                this.mXScaleValue = mApplist.getScaleValue(this.mPackageName);
                this.mYScaleValue = this.mXScaleValue;
            } else {
                this.mXScaleValue = mApplist.getScaleWidth(this.mPackageName);
                this.mYScaleValue = mApplist.getScaleHeight(this.mPackageName);
            }
            Log.d(TAG, "initResolutionTunner, mPackageName:" + this.mPackageName + ",mContainPackageName:" + this.mIsContainPackageName + "mXScaleValue:" + this.mXScaleValue + ",mYScaleValue:" + this.mYScaleValue);
        }
    }

    public boolean isResolutionTuningPackage() {
        return this.mIsContainPackageName;
    }

    public boolean isScaledByGameMode() {
        return this.mIsScaledByGameMode;
    }

    public float getXScale() {
        return this.mXScaleValue;
    }

    public float getYScale() {
        return this.mYScaleValue;
    }

    private ResolutionTunerAppList getTunerList() {
        ResolutionTunerAppList applist = ResolutionTunerAppList.getInstance();
        applist.loadTunerAppList();
        return applist;
    }

    private String getCallerProcessName() {
        int binderuid = Binder.getCallingUid();
        IPackageManager pm = IPackageManager.Stub.asInterface(ServiceManager.getService("package"));
        if (pm != null) {
            try {
                String callingApp = pm.getNameForUid(binderuid);
                return callingApp;
            } catch (RemoteException e) {
                Log.e(TAG, "getCallerProcessName exception :" + e);
                return null;
            }
        }
        return null;
    }
}
