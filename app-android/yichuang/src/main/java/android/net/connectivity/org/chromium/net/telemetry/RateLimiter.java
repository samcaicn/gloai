package android.net.connectivity.org.chromium.net.telemetry;

import android.os.SystemClock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class RateLimiter {
    private static final long ONE_SECOND_MILLIS = 1000;
    private int mSamplesLoggedDuringSecond;
    private final int mSamplesPerSeconds;
    private final Object mLock = new Object();
    private long mLastPermitMillis = Long.MIN_VALUE;

    public RateLimiter(int samplesPerSeconds) {
        if (samplesPerSeconds <= 0) {
            throw new IllegalArgumentException("Expect sample rate to be > 0 sample(s) per second");
        }
        this.mSamplesPerSeconds = samplesPerSeconds;
    }

    public boolean tryAcquire() {
        synchronized (this.mLock) {
            long currentMillis = SystemClock.elapsedRealtime();
            if (this.mLastPermitMillis + 1000 <= currentMillis) {
                this.mSamplesLoggedDuringSecond = 1;
                this.mLastPermitMillis = currentMillis;
                return true;
            }
            if (this.mSamplesLoggedDuringSecond >= this.mSamplesPerSeconds) {
                return false;
            }
            this.mSamplesLoggedDuringSecond++;
            return true;
        }
    }
}
