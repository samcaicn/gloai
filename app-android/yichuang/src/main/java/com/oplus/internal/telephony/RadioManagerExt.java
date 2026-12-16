package com.oplus.internal.telephony;

import android.os.Handler;
import android.telephony.Rlog;
import com.android.internal.telephony.IOplusRadioManager;
import com.android.internal.telephony.OplusTelephonyFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RadioManagerExt {
    private static final String TAG = "RadioManagerExt";
    private static RadioManagerExt sInstance;
    private IOplusRadioManager mImpl = OplusTelephonyFactory.getInstance().getFeature(IOplusRadioManager.DEFAULT, new Object[0]);

    private RadioManagerExt() {
    }

    public static RadioManagerExt getInstance() {
        RadioManagerExt radioManagerExt;
        synchronized (RadioManagerExt.class) {
            if (sInstance == null) {
                sInstance = new RadioManagerExt();
            }
            radioManagerExt = sInstance;
        }
        return radioManagerExt;
    }

    public void notifyAirplaneModeChange(boolean state) {
        if (this.mImpl != null) {
            this.mImpl.notifyAirplaneModeChange(state);
        } else {
            loge("notifyAirplaneModeChange: null");
        }
    }

    public boolean isPowerOnFeatureAllClosed() {
        if (this.mImpl != null) {
            this.mImpl.isPowerOnFeatureAllClosed();
            return false;
        }
        loge("isPowerOnFeatureAllClosed: null");
        return false;
    }

    public void registerForRadioPowerChange(Handler h, int what, Object obj) {
        if (this.mImpl != null) {
            this.mImpl.registerForRadioPowerChange(h, what, obj);
        } else {
            loge("registerForRadioPowerChange: null");
        }
    }

    public void unregisterForRadioPowerChange(Handler h) {
        if (this.mImpl != null) {
            this.mImpl.unregisterForRadioPowerChange(h);
        } else {
            loge("unregisterForRadioPowerChange: null");
        }
    }

    public void notifySimModeChange(boolean power, int phoneId) {
        if (this.mImpl != null) {
            this.mImpl.notifySimModeChange(power, phoneId);
        } else {
            loge("notifySimModeChange: null");
        }
    }

    public boolean isModemPowerOff(int phoneId) {
        if (this.mImpl != null) {
            this.mImpl.isModemPowerOff(phoneId);
            return false;
        }
        loge("isModemPowerOff: null");
        return false;
    }

    public void setSilentRebootPropertyForAllModem(String isSilentReboot) {
        if (this.mImpl != null) {
            this.mImpl.setSilentRebootPropertyForAllModem(isSilentReboot);
        } else {
            loge("setSilentRebootPropertyForAllModem: null");
        }
    }

    public void forceRefreshSimState(boolean power, int phoneId) {
        if (this.mImpl != null) {
            this.mImpl.forceRefreshSimState(power, phoneId);
        } else {
            loge("forceRefreshSimState: null");
        }
    }

    public int setRadioPower(boolean power, int phoneId) {
        if (this.mImpl != null) {
            return this.mImpl.setRadioPower(power, phoneId);
        }
        loge("setRadioPower: null");
        return -1;
    }

    public void sendRequestBeforeSetRadioPower(boolean power, int phoneId) {
        if (this.mImpl != null) {
            this.mImpl.sendRequestBeforeSetRadioPower(power, phoneId);
        } else {
            loge("sendRequestBeforeSetRadioPower: null");
        }
    }

    private static void logd(String msg) {
        Rlog.d(TAG, msg);
    }

    private static void loge(String msg) {
        Rlog.e(TAG, msg);
    }
}
