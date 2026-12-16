package android.net.connectivity.org.chromium.base.memory;

import android.net.connectivity.org.chromium.base.ApplicationStatus;
import android.net.connectivity.org.chromium.base.BaseFeatureMap;
import android.net.connectivity.org.chromium.base.BaseFeatures;
import android.net.connectivity.org.chromium.base.MemoryPressureListener;
import android.net.connectivity.org.chromium.base.ThreadUtils;
import android.net.connectivity.org.chromium.base.TimeUtils;
import android.net.connectivity.org.chromium.base.metrics.RecordHistogram;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class MemoryPurgeManager implements ApplicationStatus.ApplicationStateListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final String BACKGROUND_DURATION_HISTOGRAM_NAME = "Android.ApplicationState.TimeInBackgroundBeforeForegroundedAgain";
    private static final long NEVER = -1;
    static final long PURGE_DELAY_MS = 240000;
    private static final MemoryPurgeManager sInstance = new MemoryPurgeManager();
    private boolean mDelayedPurgeTaskPending;
    private boolean mHasBeenInForeground;
    private long mLastBackgroundPeriodStart = -1;
    private boolean mStarted;

    MemoryPurgeManager() {
    }

    public static MemoryPurgeManager getInstance() {
        return sInstance;
    }

    public void start() {
        ThreadUtils.assertOnUiThread();
        if (this.mStarted) {
            return;
        }
        this.mStarted = true;
        if (BaseFeatureMap.isEnabled(BaseFeatures.BROWSER_PROCESS_MEMORY_PURGE)) {
            ApplicationStatus.registerApplicationStateListener(this);
            onApplicationStateChange(getApplicationState());
        }
    }

    @Override // android.net.connectivity.org.chromium.base.ApplicationStatus.ApplicationStateListener
    public void onApplicationStateChange(int state) {
        switch (state) {
            case 0:
            case 1:
            case 2:
                if (this.mLastBackgroundPeriodStart != -1 && this.mHasBeenInForeground) {
                    long durationInBackgroundMs = TimeUtils.elapsedRealtimeMillis() - this.mLastBackgroundPeriodStart;
                    RecordHistogram.recordLongTimesHistogram(BACKGROUND_DURATION_HISTOGRAM_NAME, durationInBackgroundMs);
                }
                this.mHasBeenInForeground = true;
                this.mLastBackgroundPeriodStart = -1L;
                return;
            case 3:
                if (this.mLastBackgroundPeriodStart == -1) {
                    this.mLastBackgroundPeriodStart = TimeUtils.elapsedRealtimeMillis();
                    maybePostDelayedPurgingTask(PURGE_DELAY_MS);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private void delayedPurge() {
        if (this.mLastBackgroundPeriodStart == -1) {
            return;
        }
        long inBackgroundFor = TimeUtils.elapsedRealtimeMillis() - this.mLastBackgroundPeriodStart;
        if (inBackgroundFor < PURGE_DELAY_MS) {
            maybePostDelayedPurgingTask(PURGE_DELAY_MS - inBackgroundFor);
        } else {
            notifyMemoryPressure();
        }
    }

    protected void notifyMemoryPressure() {
        MemoryPressureListener.notifyMemoryPressure(2);
    }

    protected int getApplicationState() {
        return ApplicationStatus.getStateForApplication();
    }

    private void maybePostDelayedPurgingTask(long delayMillis) {
        ThreadUtils.assertOnUiThread();
        if (this.mDelayedPurgeTaskPending) {
            return;
        }
        ThreadUtils.postOnUiThreadDelayed(new Runnable() { // from class: android.net.connectivity.org.chromium.base.memory.MemoryPurgeManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MemoryPurgeManager.this.lambda$maybePostDelayedPurgingTask$0();
            }
        }, delayMillis);
        this.mDelayedPurgeTaskPending = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$maybePostDelayedPurgingTask$0() {
        this.mDelayedPurgeTaskPending = false;
        delayedPurge();
    }
}
