package com.faceunity.fulivedemo.utils;

import com.faceunity.param.MakeupParamHelper;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class FPSUtil {
    private static final int NANO_IN_ONE_MILLI_SECOND = 1000000;
    private static final String TAG = "FPSUtil";
    private static int mFPSFrameRate;
    private static long mLastFrameTimeStamp;
    private static long mStartTime;
    private int mLimitFrameRate;
    private long mLimitMinTime = 33333333;
    private long mLimitStartTime;

    public static double fps() {
        long nanoTime = System.nanoTime();
        double d2 = 1.0E9f / ((float) (nanoTime - mLastFrameTimeStamp));
        mLastFrameTimeStamp = nanoTime;
        return d2;
    }

    public static double fpsAVG(int i) {
        if (mStartTime == 0) {
            mFPSFrameRate = 0;
            mStartTime = System.nanoTime();
            return MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW;
        }
        mFPSFrameRate = mFPSFrameRate + i;
        return (r0 * 1.0E9f) / ((float) (System.nanoTime() - mStartTime));
    }

    public static void resetAVG() {
        mFPSFrameRate = 0;
        mStartTime = 0L;
    }

    public void limit() {
        try {
            int i = this.mLimitFrameRate;
            if (i == 0 || i > 600000) {
                this.mLimitStartTime = System.nanoTime();
                this.mLimitFrameRate = 0;
            }
            long j = this.mLimitMinTime;
            int i2 = this.mLimitFrameRate;
            this.mLimitFrameRate = i2 + 1;
            long nanoTime = (j * i2) - (System.nanoTime() - this.mLimitStartTime);
            if (nanoTime > 0) {
                Thread.sleep(nanoTime / 1000000, (int) (nanoTime % 1000000));
            }
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
    }

    public void resetLimit() {
        this.mLimitStartTime = 0L;
        this.mLimitFrameRate = 0;
    }

    public void setLimitMinTime(long j) {
        this.mLimitMinTime = j;
    }
}
