package android.net.connectivity.org.chromium.base.jank_tracker;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class JankReportingScheduler {
    private static final long PERIODIC_METRIC_DELAY_MS = 5000;
    private final FrameMetricsStore mFrameMetricsStore;
    private Handler mHandler;
    protected HandlerThread mHandlerThread;
    private final Runnable mPeriodicMetricReporter = new Runnable() { // from class: android.net.connectivity.org.chromium.base.jank_tracker.JankReportingScheduler.1
        @Override // java.lang.Runnable
        public void run() {
            JankReportingScheduler.this.finishTrackingScenario(1);
            if (JankReportingScheduler.this.mIsPeriodicReporterLooping.get()) {
                JankReportingScheduler.this.startTrackingScenario(1);
                JankReportingScheduler.this.getOrCreateHandler().postDelayed(JankReportingScheduler.this.mPeriodicMetricReporter, JankReportingScheduler.PERIODIC_METRIC_DELAY_MS);
            }
        }
    };
    private final AtomicBoolean mIsPeriodicReporterLooping = new AtomicBoolean(false);
    private final HashMap<Integer, JankReportingRunnable> mRunnableStore = new HashMap<>();

    public JankReportingScheduler(FrameMetricsStore frameMetricsStore) {
        this.mFrameMetricsStore = frameMetricsStore;
    }

    public void startTrackingScenario(int scenario) {
        JankReportingRunnable stopTask = this.mRunnableStore.get(Integer.valueOf(scenario));
        if (stopTask != null) {
            getOrCreateHandler().removeCallbacks(stopTask);
            this.mRunnableStore.remove(Integer.valueOf(scenario));
        }
        getOrCreateHandler().post(new JankReportingRunnable(this.mFrameMetricsStore, scenario, true, this.mHandler, null));
    }

    public void finishTrackingScenario(int scenario) {
        finishTrackingScenario(scenario, -1L);
    }

    public void finishTrackingScenario(int scenario, long endScenarioTimeNs) {
        finishTrackingScenario(scenario, JankEndScenarioTime.endAt(endScenarioTimeNs));
    }

    public void finishTrackingScenario(int scenario, JankEndScenarioTime endScenarioTime) {
        JankReportingRunnable runnable = this.mRunnableStore.getOrDefault(Integer.valueOf(scenario), new JankReportingRunnable(this.mFrameMetricsStore, scenario, false, this.mHandler, endScenarioTime));
        getOrCreateHandler().post(runnable);
    }

    public Handler getOrCreateHandler() {
        if (this.mHandler == null) {
            this.mHandlerThread = new HandlerThread("Jank-Tracker");
            this.mHandlerThread.start();
            this.mHandler = new Handler(this.mHandlerThread.getLooper());
            this.mHandler.post(new Runnable() { // from class: android.net.connectivity.org.chromium.base.jank_tracker.JankReportingScheduler.2
                @Override // java.lang.Runnable
                public void run() {
                    JankReportingScheduler.this.mFrameMetricsStore.initialize();
                }
            });
        }
        return this.mHandler;
    }

    public void startReportingPeriodicMetrics() {
        if (this.mIsPeriodicReporterLooping.getAndSet(true)) {
            return;
        }
        startTrackingScenario(1);
        getOrCreateHandler().postDelayed(this.mPeriodicMetricReporter, PERIODIC_METRIC_DELAY_MS);
    }

    public void stopReportingPeriodicMetrics() {
        if (!this.mIsPeriodicReporterLooping.getAndSet(false)) {
            return;
        }
        getOrCreateHandler().removeCallbacks(this.mPeriodicMetricReporter);
        getOrCreateHandler().post(this.mPeriodicMetricReporter);
    }
}
