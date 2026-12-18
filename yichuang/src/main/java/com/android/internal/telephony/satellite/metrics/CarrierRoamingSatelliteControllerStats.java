package com.android.internal.telephony.satellite.metrics;

import androidx.annotation.NonNull;
import android.util.Log;
import com.android.internal.telephony.metrics.SatelliteStats;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class CarrierRoamingSatelliteControllerStats {
    private static final String TAG = "CarrierRoamingSatelliteControllerStats";
    private static CarrierRoamingSatelliteControllerStats sInstance;
    private SatelliteStats mSatelliteStats = SatelliteStats.getInstance();

    private CarrierRoamingSatelliteControllerStats() {
    }

    public static CarrierRoamingSatelliteControllerStats getOrCreateInstance() {
        if (sInstance == null) {
            logd("Create new CarrierRoamingSatelliteControllerStats.");
            sInstance = new CarrierRoamingSatelliteControllerStats();
        }
        return sInstance;
    }

    public void reportConfigDataSource(int i) {
        this.mSatelliteStats.onCarrierRoamingSatelliteControllerStatsMetrics(new SatelliteStats.CarrierRoamingSatelliteControllerStatsParams.Builder().setConfigDataSource(i).build());
    }

    public void reportCountOfEntitlementStatusQueryRequest() {
        this.mSatelliteStats.onCarrierRoamingSatelliteControllerStatsMetrics(new SatelliteStats.CarrierRoamingSatelliteControllerStatsParams.Builder().setCountOfEntitlementStatusQueryRequest(1).build());
    }

    public void reportCountOfSatelliteConfigUpdateRequest() {
        this.mSatelliteStats.onCarrierRoamingSatelliteControllerStatsMetrics(new SatelliteStats.CarrierRoamingSatelliteControllerStatsParams.Builder().setCountOfSatelliteConfigUpdateRequest(1).build());
    }

    public void reportCountOfSatelliteNotificationDisplayed() {
        this.mSatelliteStats.onCarrierRoamingSatelliteControllerStatsMetrics(new SatelliteStats.CarrierRoamingSatelliteControllerStatsParams.Builder().setCountOfSatelliteNotificationDisplayed(1).build());
    }

    private static void logd(@NonNull String str) {
        Log.d(TAG, str);
    }
}
