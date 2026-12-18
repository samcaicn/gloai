package com.android.internal.telephony.satellite.metrics;

import androidx.annotation.NonNull;
import com.android.internal.telephony.metrics.SatelliteStats;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ProvisionMetricsStats {
    public static final int INVALID_TIME = -1;
    private static ProvisionMetricsStats sInstance;
    private boolean mIsCanceled;
    private boolean mIsProvisionRequest;
    private int mProvisioningStartTimeSec;
    private int mResultCode;

    private static void logd(@NonNull String str) {
    }

    private ProvisionMetricsStats() {
        initializeProvisionParams();
    }

    public static ProvisionMetricsStats getOrCreateInstance() {
        if (sInstance == null) {
            logd("Create new ProvisionMetricsStats.");
            sInstance = new ProvisionMetricsStats();
        }
        return sInstance;
    }

    public ProvisionMetricsStats setResultCode(int i) {
        this.mResultCode = i;
        return this;
    }

    public void setProvisioningStartTime() {
        this.mProvisioningStartTimeSec = (int) (System.currentTimeMillis() / 1000);
    }

    public ProvisionMetricsStats setIsProvisionRequest(boolean z) {
        this.mIsProvisionRequest = z;
        return this;
    }

    public ProvisionMetricsStats setIsCanceled(boolean z) {
        this.mIsCanceled = z;
        return this;
    }

    public void reportProvisionMetrics() {
        SatelliteStats.SatelliteProvisionParams build = new SatelliteStats.SatelliteProvisionParams.Builder().setResultCode(this.mResultCode).setProvisioningTimeSec(((int) (System.currentTimeMillis() / 1000)) - this.mProvisioningStartTimeSec).setIsProvisionRequest(this.mIsProvisionRequest).setIsCanceled(this.mIsCanceled).build();
        SatelliteStats.getInstance().onSatelliteProvisionMetrics(build);
        logd("reportProvisionMetrics: " + build.toString());
        initializeProvisionParams();
    }

    private void initializeProvisionParams() {
        this.mResultCode = -1;
        this.mProvisioningStartTimeSec = -1;
        this.mIsProvisionRequest = false;
        this.mIsCanceled = false;
    }
}
