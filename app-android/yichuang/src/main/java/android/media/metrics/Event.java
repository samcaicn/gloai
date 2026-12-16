package android.media.metrics;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public abstract class Event {
    Bundle mMetricsBundle;
    final long mTimeSinceCreatedMillis;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Event() {
        this.mMetricsBundle = new Bundle();
        this.mTimeSinceCreatedMillis = -1L;
    }

    Event(long timeSinceCreatedMillis, Bundle extras) {
        this.mMetricsBundle = new Bundle();
        this.mTimeSinceCreatedMillis = timeSinceCreatedMillis;
        this.mMetricsBundle = extras;
    }

    public long getTimeSinceCreatedMillis() {
        return this.mTimeSinceCreatedMillis;
    }

    public Bundle getMetricsBundle() {
        return this.mMetricsBundle;
    }
}
