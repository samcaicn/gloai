package com.ss.texturerender.overlay;

import android.os.SystemClock;
import com.ss.texturerender.TextureRenderLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NormalClock {
    private static final String TAG = "NormalClock";
    private long mPts = 0;
    private long mUpdateTime = 0;
    private int mStatus = 3;
    private boolean mIsUpdated = false;

    public synchronized void start() {
        this.mStatus = 1;
    }

    public synchronized void pause() {
        this.mStatus = 2;
        this.mUpdateTime = 0L;
    }

    public synchronized void stop() {
        this.mStatus = 3;
        this.mUpdateTime = 0L;
        this.mIsUpdated = false;
        this.mPts = 0L;
    }

    public synchronized void updateClock(long j) {
        TextureRenderLog.d(TAG, "updateClock masetr:" + j + " mIsUpdated:" + this.mIsUpdated + " mStatus:" + this.mStatus);
        if (!this.mIsUpdated) {
            this.mIsUpdated = true;
            this.mStatus = 1;
        }
        if (this.mStatus == 1) {
            this.mPts = j;
            this.mUpdateTime = SystemClock.elapsedRealtime();
        }
    }

    public synchronized long getClock() {
        long j;
        long j2;
        j = this.mPts;
        j2 = 0;
        if (this.mUpdateTime > 0 && this.mStatus == 1) {
            j2 = SystemClock.elapsedRealtime() - this.mUpdateTime;
        }
        return j + j2;
    }
}
