package android.net.connectivity.org.chromium.base.jank_tracker;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface JankTracker {
    void destroy();

    void finishTrackingScenario(int i);

    void finishTrackingScenario(int i, long j);

    void startTrackingScenario(int i);
}
