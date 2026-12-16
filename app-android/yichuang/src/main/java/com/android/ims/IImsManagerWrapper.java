package com.android.ims;

import android.app.ActivityThread;
import android.content.Context;
import android.telephony.CarrierConfigManager;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public interface IImsManagerWrapper {
    default Context getContext() {
        return ActivityThread.currentApplication().getApplicationContext();
    }

    default int getPhoneId() {
        return -1;
    }

    default CarrierConfigManager getCarrierConfigManager() {
        return (CarrierConfigManager) getContext().getSystemService("carrier_config");
    }

    default Executor getExecutor() {
        return getContext().getMainExecutor();
    }

    default boolean getBooleanCarrierConfig(String key) {
        return false;
    }
}
