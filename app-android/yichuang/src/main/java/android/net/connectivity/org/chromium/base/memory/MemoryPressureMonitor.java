package android.net.connectivity.org.chromium.base.memory;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.net.connectivity.org.chromium.base.ContextUtils;
import android.net.connectivity.org.chromium.base.MemoryPressureListener;
import android.net.connectivity.org.chromium.base.ResettersForTesting;
import android.net.connectivity.org.chromium.base.ThreadUtils;
import android.net.connectivity.org.chromium.base.supplier.Supplier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class MemoryPressureMonitor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DEFAULT_THROTTLING_INTERVAL_MS = 60000;
    public static final MemoryPressureMonitor INSTANCE = new MemoryPressureMonitor(DEFAULT_THROTTLING_INTERVAL_MS);
    private Supplier<Integer> mCurrentPressureSupplierForTesting;
    private boolean mIsInsideThrottlingInterval;
    private boolean mPollingEnabled;
    private MemoryPressureCallback mReportingCallbackForTesting;
    private Integer mThrottledPressure;
    private final int mThrottlingIntervalMs;
    private int mLastReportedPressure = 0;
    private final Runnable mThrottlingIntervalTask = new Runnable() { // from class: android.net.connectivity.org.chromium.base.memory.MemoryPressureMonitor$$ExternalSyntheticLambda2
        @Override // java.lang.Runnable
        public final void run() {
            MemoryPressureMonitor.this.onThrottlingIntervalFinished();
        }
    };

    protected MemoryPressureMonitor(int throttlingIntervalMs) {
        this.mThrottlingIntervalMs = throttlingIntervalMs;
    }

    public void registerComponentCallbacks() {
        ThreadUtils.assertOnUiThread();
        ContextUtils.getApplicationContext().registerComponentCallbacks(new ComponentCallbacks2() { // from class: android.net.connectivity.org.chromium.base.memory.MemoryPressureMonitor.1
            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int level) {
                Integer pressure = MemoryPressureMonitor.memoryPressureFromTrimLevel(level);
                if (pressure != null) {
                    MemoryPressureMonitor.this.notifyPressure(pressure.intValue());
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
                MemoryPressureMonitor.this.notifyPressure(2);
            }

            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
            }
        });
    }

    public void enablePolling() {
        ThreadUtils.assertOnUiThread();
        if (this.mPollingEnabled) {
            return;
        }
        this.mPollingEnabled = true;
        if (!this.mIsInsideThrottlingInterval) {
            reportCurrentPressure();
        }
    }

    public void disablePolling() {
        ThreadUtils.assertOnUiThread();
        if (this.mPollingEnabled) {
            this.mPollingEnabled = false;
        }
    }

    public void notifyPressure(int pressure) {
        ThreadUtils.assertOnUiThread();
        if (this.mIsInsideThrottlingInterval) {
            this.mThrottledPressure = Integer.valueOf(pressure);
        } else {
            reportPressure(pressure);
        }
    }

    public int getLastReportedPressure() {
        ThreadUtils.assertOnUiThread();
        return this.mLastReportedPressure;
    }

    private void reportPressure(int pressure) {
        startThrottlingInterval();
        this.mLastReportedPressure = pressure;
        if (this.mReportingCallbackForTesting != null) {
            this.mReportingCallbackForTesting.onPressure(pressure);
        } else {
            MemoryPressureListener.notifyMemoryPressure(pressure);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onThrottlingIntervalFinished() {
        this.mIsInsideThrottlingInterval = false;
        if (this.mThrottledPressure != null && this.mLastReportedPressure != this.mThrottledPressure.intValue()) {
            int throttledPressure = this.mThrottledPressure.intValue();
            this.mThrottledPressure = null;
            reportPressure(throttledPressure);
        } else if (this.mPollingEnabled && this.mLastReportedPressure == 2) {
            reportCurrentPressure();
        }
    }

    private void reportCurrentPressure() {
        Integer pressure;
        if (this.mCurrentPressureSupplierForTesting != null) {
            pressure = this.mCurrentPressureSupplierForTesting.get();
        } else {
            pressure = getCurrentMemoryPressure();
        }
        if (pressure != null) {
            reportPressure(pressure.intValue());
        }
    }

    private void startThrottlingInterval() {
        ThreadUtils.postOnUiThreadDelayed(this.mThrottlingIntervalTask, this.mThrottlingIntervalMs);
        this.mIsInsideThrottlingInterval = true;
    }

    public void setCurrentPressureSupplierForTesting(Supplier<Integer> supplier) {
        this.mCurrentPressureSupplierForTesting = supplier;
        ResettersForTesting.register(new Runnable() { // from class: android.net.connectivity.org.chromium.base.memory.MemoryPressureMonitor$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MemoryPressureMonitor.this.lambda$setCurrentPressureSupplierForTesting$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCurrentPressureSupplierForTesting$0() {
        this.mCurrentPressureSupplierForTesting = null;
    }

    public void setReportingCallbackForTesting(MemoryPressureCallback callback) {
        this.mReportingCallbackForTesting = callback;
        ResettersForTesting.register(new Runnable() { // from class: android.net.connectivity.org.chromium.base.memory.MemoryPressureMonitor$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MemoryPressureMonitor.this.lambda$setReportingCallbackForTesting$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setReportingCallbackForTesting$1() {
        this.mReportingCallbackForTesting = null;
    }

    private static Integer getCurrentMemoryPressure() {
        try {
            ActivityManager.RunningAppProcessInfo processInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(processInfo);
            return memoryPressureFromTrimLevel(processInfo.lastTrimLevel);
        } catch (Exception e) {
            return null;
        }
    }

    public static Integer memoryPressureFromTrimLevel(int level) {
        if (level >= 80 || level == 15) {
            return 2;
        }
        if (level >= 40) {
            return 1;
        }
        return null;
    }
}
