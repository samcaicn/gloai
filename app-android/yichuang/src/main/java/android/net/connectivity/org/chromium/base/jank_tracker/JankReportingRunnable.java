package android.net.connectivity.org.chromium.base.jank_tracker;

import android.net.connectivity.org.chromium.base.TimeUtils;
import android.net.connectivity.org.chromium.base.TraceEvent;
import android.os.Handler;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class JankReportingRunnable implements Runnable {
    private final Handler mHandler;
    private final boolean mIsStartingTracking;
    private final JankEndScenarioTime mJankEndScenarioTime;
    private final FrameMetricsStore mMetricsStore;
    private final int mScenario;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    private class FinalReportingRunnable implements Runnable {
        private FinalReportingRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JankMetrics metrics;
            TraceEvent e = TraceEvent.scoped("ReportingCUJScenarioData", JankReportingRunnable.this.mScenario);
            try {
                if (JankReportingRunnable.this.mJankEndScenarioTime == null) {
                    metrics = JankReportingRunnable.this.mMetricsStore.stopTrackingScenario(JankReportingRunnable.this.mScenario);
                } else {
                    metrics = JankReportingRunnable.this.mMetricsStore.stopTrackingScenario(JankReportingRunnable.this.mScenario, JankReportingRunnable.this.mJankEndScenarioTime.endScenarioTimeNs);
                }
                if (metrics != null && metrics.timestampsNs.length != 0) {
                    long startTime = metrics.timestampsNs[0] / TimeUtils.NANOSECONDS_PER_MILLISECOND;
                    long lastTime = metrics.timestampsNs[metrics.timestampsNs.length - 1] / TimeUtils.NANOSECONDS_PER_MILLISECOND;
                    long lastDuration = metrics.durationsNs[metrics.durationsNs.length - 1] / TimeUtils.NANOSECONDS_PER_MILLISECOND;
                    long endTime = (lastTime - startTime) + lastDuration;
                    JankMetricUMARecorderJni.get();
                    JankMetricUMARecorder.recordJankMetricsToUMA(metrics, startTime, endTime, JankReportingRunnable.this.mScenario);
                    if (e != null) {
                        e.close();
                        return;
                    }
                    return;
                }
                TraceEvent.instant("no metrics");
                if (e != null) {
                    e.close();
                }
            } catch (Throwable th) {
                if (e == null) {
                    throw th;
                }
                try {
                    e.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JankReportingRunnable(FrameMetricsStore metricsStore, int scenario, boolean isStartingTracking, Handler handler, JankEndScenarioTime endScenarioTime) {
        this.mMetricsStore = metricsStore;
        this.mScenario = scenario;
        this.mIsStartingTracking = isStartingTracking;
        this.mHandler = handler;
        this.mJankEndScenarioTime = endScenarioTime;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006a A[Catch: all -> 0x008a, TryCatch #1 {all -> 0x008a, blocks: (B:3:0x002f, B:5:0x0033, B:7:0x0037, B:13:0x0042, B:18:0x004f, B:20:0x0053, B:22:0x0057, B:28:0x006a, B:33:0x0073), top: B:2:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #1 {all -> 0x008a, blocks: (B:3:0x002f, B:5:0x0033, B:7:0x0037, B:13:0x0042, B:18:0x004f, B:20:0x0053, B:22:0x0057, B:28:0x006a, B:33:0x0073), top: B:2:0x002f }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "StartingScenario:"
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r7.mIsStartingTracking
            java.lang.String r1 = java.lang.Boolean.toString(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ",Scenario:"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r7.mScenario
            java.lang.String r1 = java.lang.Integer.toString(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StartingOrStoppingJankScenario"
            android.net.connectivity.org.chromium.base.TraceEvent r0 = android.net.connectivity.org.chromium.base.TraceEvent.scoped(r1, r0)
            boolean r1 = r7.mIsStartingTracking     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto L4f
            android.net.connectivity.org.chromium.base.jank_tracker.FrameMetricsStore r1 = r7.mMetricsStore     // Catch: java.lang.Throwable -> L8a
            if (r1 != 0) goto L42
            java.lang.String r1 = "StartTrackingScenario metrics store null"
            android.net.connectivity.org.chromium.base.TraceEvent.instant(r1)     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L41
            r0.close()
        L41:
            return
        L42:
            android.net.connectivity.org.chromium.base.jank_tracker.FrameMetricsStore r1 = r7.mMetricsStore     // Catch: java.lang.Throwable -> L8a
            int r2 = r7.mScenario     // Catch: java.lang.Throwable -> L8a
            r1.startTrackingScenario(r2)     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L4e
            r0.close()
        L4e:
            return
        L4f:
            android.net.connectivity.org.chromium.base.jank_tracker.JankEndScenarioTime r1 = r7.mJankEndScenarioTime     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto L66
            android.net.connectivity.org.chromium.base.jank_tracker.JankEndScenarioTime r1 = r7.mJankEndScenarioTime     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto L64
            android.net.connectivity.org.chromium.base.jank_tracker.FrameMetricsStore r1 = r7.mMetricsStore     // Catch: java.lang.Throwable -> L8a
            android.net.connectivity.org.chromium.base.jank_tracker.JankEndScenarioTime r2 = r7.mJankEndScenarioTime     // Catch: java.lang.Throwable -> L8a
            long r2 = r2.endScenarioTimeNs     // Catch: java.lang.Throwable -> L8a
            boolean r1 = r1.hasReceivedMetricsPast(r2)     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto L64
            goto L66
        L64:
            r1 = 0
            goto L67
        L66:
            r1 = 1
        L67:
            r2 = 0
            if (r1 == 0) goto L73
            android.net.connectivity.org.chromium.base.jank_tracker.JankReportingRunnable$FinalReportingRunnable r3 = new android.net.connectivity.org.chromium.base.jank_tracker.JankReportingRunnable$FinalReportingRunnable     // Catch: java.lang.Throwable -> L8a
            r3.<init>()     // Catch: java.lang.Throwable -> L8a
            r3.run()     // Catch: java.lang.Throwable -> L8a
            goto L84
        L73:
            android.os.Handler r3 = r7.mHandler     // Catch: java.lang.Throwable -> L8a
            android.net.connectivity.org.chromium.base.jank_tracker.JankReportingRunnable$FinalReportingRunnable r4 = new android.net.connectivity.org.chromium.base.jank_tracker.JankReportingRunnable$FinalReportingRunnable     // Catch: java.lang.Throwable -> L8a
            r4.<init>()     // Catch: java.lang.Throwable -> L8a
            android.net.connectivity.org.chromium.base.jank_tracker.JankEndScenarioTime r2 = r7.mJankEndScenarioTime     // Catch: java.lang.Throwable -> L8a
            java.util.Objects.requireNonNull(r2)     // Catch: java.lang.Throwable -> L8a
            r5 = 100
            r3.postDelayed(r4, r5)     // Catch: java.lang.Throwable -> L8a
        L84:
            if (r0 == 0) goto L89
            r0.close()
        L89:
            return
        L8a:
            r1 = move-exception
            if (r0 == 0) goto L95
            r0.close()     // Catch: java.lang.Throwable -> L91
            goto L95
        L91:
            r2 = move-exception
            r1.addSuppressed(r2)
        L95:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.org.chromium.base.jank_tracker.JankReportingRunnable.run():void");
    }
}
