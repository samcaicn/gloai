package android.net.connectivity.org.chromium.base.jank_tracker;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class JankEndScenarioTime {
    public final long endScenarioTimeNs;
    public final long timeoutDelayMs = 100;

    public static JankEndScenarioTime endAt(long uptimeNanos) {
        if (uptimeNanos <= 0) {
            return null;
        }
        return new JankEndScenarioTime(uptimeNanos);
    }

    private JankEndScenarioTime(long uptimeNanos) {
        this.endScenarioTimeNs = uptimeNanos;
    }
}
