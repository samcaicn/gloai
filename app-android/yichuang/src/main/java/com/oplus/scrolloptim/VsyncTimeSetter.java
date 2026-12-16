package com.oplus.scrolloptim;

import com.oplus.dynamicframerate.util.FramerateUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class VsyncTimeSetter {
    public static final int FRAME_INTERVAL_COMPARE_GAP_NANOS = 500000;
    private boolean mIsScrollOptDebugEnable = OplusDebugUtil.DEBUG_SWITCH;

    public long getFrameGapCount(long greaterNanos, long smallerNanos, boolean roundUp) {
        long more = roundUp ? 500000L : -500000L;
        return ((greaterNanos - smallerNanos) + more) / FramerateUtil.getFrameIntervalNanos();
    }

    public long syncWithVsync(long timeNanos, long referVsyncTimeNanos) {
        long ret;
        long frameIntervalNanos = FramerateUtil.getFrameIntervalNanos();
        long offset = (timeNanos - referVsyncTimeNanos) % frameIntervalNanos;
        long threshold = (frameIntervalNanos >> 1) + (frameIntervalNanos >> 2);
        if (offset < 0) {
            long offset2 = -offset;
            ret = offset2 > threshold ? timeNanos - (frameIntervalNanos - offset2) : timeNanos + offset2;
        } else if (offset > threshold) {
            ret = timeNanos + (frameIntervalNanos - offset);
        } else {
            ret = timeNanos - offset;
            if (ret + threshold < timeNanos) {
                ret = timeNanos;
            }
        }
        if (this.mIsScrollOptDebugEnable) {
            OplusDebugUtil.trace("syncWithVsync-timeNanos" + timeNanos + "-ret " + ret + "-referVsyncTimeNanos " + referVsyncTimeNanos);
        }
        return ret;
    }

    public long getNextFrameTimeNanos(long frameTimeNanos, long now, long lastFrameTimeNanos) {
        long ret;
        long frameIntervalNanos = FramerateUtil.getFrameIntervalNanos();
        long intendedNextFrameTimeNanos = lastFrameTimeNanos + frameIntervalNanos;
        long gap = intendedNextFrameTimeNanos - now;
        if (gap < 0) {
            int gapFrameCount = (int) ((-gap) / frameIntervalNanos);
            ret = (gapFrameCount * frameIntervalNanos) + intendedNextFrameTimeNanos;
        } else {
            ret = intendedNextFrameTimeNanos;
        }
        if (this.mIsScrollOptDebugEnable) {
            OplusDebugUtil.trace("adjustFrameTimeNanos-mLastFrameTimeNanos " + lastFrameTimeNanos + "-now " + now + "-ret " + ret);
        }
        return syncWithVsync(ret, frameTimeNanos);
    }
}
