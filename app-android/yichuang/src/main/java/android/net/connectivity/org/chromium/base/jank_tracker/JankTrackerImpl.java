package android.net.connectivity.org.chromium.base.jank_tracker;

import android.app.Activity;
import android.os.Build;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class JankTrackerImpl implements JankTracker {
    private static final boolean IS_TRACKING_ENABLED;
    private JankTrackerStateController mController;
    private JankReportingScheduler mReportingScheduler;

    static {
        IS_TRACKING_ENABLED = Build.VERSION.SDK_INT >= 31;
    }

    public JankTrackerImpl(Activity activity) {
        FrameMetricsStore metricsStore = new FrameMetricsStore();
        if (constructInternalPreController(new JankReportingScheduler(metricsStore))) {
            constructInternalFinal(new JankActivityTracker(activity, new FrameMetricsListener(metricsStore), this.mReportingScheduler));
        }
    }

    public JankTrackerImpl(JankTrackerStateController controller) {
        if (constructInternalPreController(controller.mReportingScheduler)) {
            constructInternalFinal(controller);
        }
    }

    private boolean constructInternalPreController(JankReportingScheduler scheduler) {
        if (!IS_TRACKING_ENABLED) {
            this.mReportingScheduler = null;
            this.mController = null;
            return false;
        }
        this.mReportingScheduler = scheduler;
        return true;
    }

    private void constructInternalFinal(JankTrackerStateController controller) {
        this.mController = controller;
        this.mController.initialize();
    }

    @Override // android.net.connectivity.org.chromium.base.jank_tracker.JankTracker
    public void startTrackingScenario(int scenario) {
        if (IS_TRACKING_ENABLED) {
            this.mReportingScheduler.startTrackingScenario(scenario);
        }
    }

    @Override // android.net.connectivity.org.chromium.base.jank_tracker.JankTracker
    public void finishTrackingScenario(int scenario) {
        finishTrackingScenario(scenario, -1L);
    }

    @Override // android.net.connectivity.org.chromium.base.jank_tracker.JankTracker
    public void finishTrackingScenario(int scenario, long endScenarioTimeNs) {
        if (IS_TRACKING_ENABLED) {
            this.mReportingScheduler.finishTrackingScenario(scenario, endScenarioTimeNs);
        }
    }

    @Override // android.net.connectivity.org.chromium.base.jank_tracker.JankTracker
    public void destroy() {
        if (IS_TRACKING_ENABLED) {
            this.mController.destroy();
        }
    }
}
