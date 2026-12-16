package com.mediatek.boostfwk.policy.frame;

import android.content.Context;
import android.graphics.BLASTBufferQueue;
import android.view.Choreographer;
import android.view.ThreadedRenderer;
import com.mediatek.boostfwk.identify.scroll.ScrollIdentify;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.info.ScrollState;
import com.mediatek.boostfwk.policy.refreshrate.RefreshRatePolicy;
import com.mediatek.boostfwk.scenario.frame.FrameScenario;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class ScrollingFramePrefetcher {
    private static final double ANIM_THRESHOLD = 1.0d;
    private static final int BUFFER_COUNT = 1;
    private static final float DISPLAY_RATE_90 = 90.0f;
    private static final int ERROR_CODE = -22;
    private static final long ESTIMATION_BUFFER_COUNT_LIMIT = 4;
    public static final long ESTIMATION_FRAME_ID = -1;
    public static final int ESTIMATION_FRAME_LIMIT = 1;
    public static final boolean FEATURE_ENABLE = false;
    private static final double FRAME_THRESHOLD = 1.4d;
    private static final int MAX_BUFFER_SIZE = 5;
    private static final int NO_CHANGED = -1;
    public static final boolean PRE_ANIM_ENABLE = false;
    private static final String TAG = "ScrollingFramePrefetcher";
    private ActivityInfo.ActivityChangeListener mActivityChangeListener;
    private ActivityInfo mActivityInfo;
    public static boolean mFeatureLocked = false;
    private static final Object lock = new Object();
    private static ScrollingFramePrefetcher sInstance = null;
    private WeakReference<Choreographer> mChoreographer = null;
    private long mFirstFlingFrameTimeNano = -1;
    private long mLastFrameTimeNano = -1;
    private long mLastOrigFrameTimeNano = -1;
    private long mLastAnimFrameTimeNano = -1;
    private long mFrameEndTimeNano = -1;
    private long mPreAnimEndTimeNano = -1;
    private boolean mIsEstimationFrame = false;
    private boolean mIsFling = false;
    private boolean mIsPreAnim = false;
    private boolean mIsAnimDrop = false;
    private boolean mAppRequestVsync = false;
    private boolean mIsPreAnimationRunning = false;
    private boolean mPreAnimationWorkingWhenFling = false;
    private boolean mNeedScheduleNextFrame = false;
    private boolean mLowRefreshRateComputeTime = false;
    private boolean mWaitForMarkFlingEnd = false;
    private boolean mAlreadyIncreaseBuffer = false;
    private int mEstimationFrameCount = 0;
    private long mFrameIntervalNanos = -1;
    private int mVariableRefreshRate = -1;
    private boolean mDisableForMultiOnVsync = false;
    private long mLastTimeStampNanos = -1;
    private boolean mUserTouchDownWhenFling = false;
    private final int FIRST_FRAME = 0;
    private final int DROP_FRAME = 1;
    private final int RESET_FRAME = 2;
    private int mDefaultBufferSize = -1;
    private int mLastBufferSize = -1;
    private String mCurrentAc = null;
    private boolean mForceDisbaleSFP = false;
    private boolean mAlreadyUpdateDebug = false;
    private boolean mDisbleSFPForMutiBuffer = false;
    private ScrollState.ScrollStateListener mScrollStateListener = null;
    private RefreshRatePolicy.VariableRefreshRateListener mVariableRefreshRateListener = null;
    private ScrollIdentify.TouchEventListener mTouchEventListener = null;
    private final ArrayList<String> mNameList = new ArrayList<String>() { // from class: com.mediatek.boostfwk.policy.frame.ScrollingFramePrefetcher.1
        {
            add("NextGenHomeActivity");
            add("NextGenMenuActivity");
        }
    };

    public static ScrollingFramePrefetcher getInstance() {
        if (sInstance == null) {
            synchronized (lock) {
                if (sInstance == null) {
                    sInstance = new ScrollingFramePrefetcher();
                }
            }
        }
        return sInstance;
    }

    private ScrollingFramePrefetcher() {
        this.mActivityInfo = null;
        this.mActivityChangeListener = null;
        this.mActivityInfo = ActivityInfo.getInstance();
        this.mActivityChangeListener = new ActivityInfo.ActivityChangeListener() { // from class: com.mediatek.boostfwk.policy.frame.ScrollingFramePrefetcher.2
            @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
            public void onChange(Context c) {
                ScrollingFramePrefetcher.this.mForceDisbaleSFP = false;
                ScrollingFramePrefetcher.this.resetStatusWhenScroll();
                ScrollingFramePrefetcher.this.mCurrentAc = c == null ? "" : c.toString();
                if (Config.getBoostFwkVersion() > 2) {
                    Iterator it = ScrollingFramePrefetcher.this.mNameList.iterator();
                    while (it.hasNext()) {
                        String s = (String) it.next();
                        if (ScrollingFramePrefetcher.this.mCurrentAc.contains(s)) {
                            ScrollingFramePrefetcher.this.mForceDisbaleSFP = true;
                            return;
                        }
                    }
                }
            }
        };
        this.mActivityInfo.registerActivityListener(this.mActivityChangeListener);
    }

    private void onUserTouchDown() {
        LogUtil.traceBeginAndMLogd(TAG, "onUserTouchDown ");
        this.mActivityInfo.clearMutilDrawPage();
        disableAndLockSFP(true);
        LogUtil.traceEnd();
    }

    private void notifySFPresentBuffer() {
        Choreographer choreographer;
        BLASTBufferQueue queue = this.mActivityInfo.getBLASTBufferQueue();
        if (queue == null || !Config.SFPCouldDropBuffer()) {
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd(TAG, "notify touch down presentLatestFrame -> " + queue);
        }
        queue.presentLastFrame();
        if (this.mChoreographer != null && (choreographer = this.mChoreographer.get()) != null) {
            choreographer.resetLastFrameTimeForSFP();
        }
    }

    public void doScrollingFramePrefetcher(FrameScenario scenario) {
        checkMultiOnVsync(scenario);
        estimationFrameTime(scenario.getOrigFrameTime(), scenario.getFrameData(), scenario);
    }

    private void checkMultiOnVsync(FrameScenario scenario) {
        if (this.mDisableForMultiOnVsync) {
            return;
        }
        if (this.mActivityInfo != null && this.mActivityInfo.isPage(ActivityInfo.PAGE_TYPE_AOSP_DESIGN_MULTI_FRAME)) {
            this.mDisableForMultiOnVsync = true;
        }
        if (LogUtil.DEBUG) {
            LogUtil.trace("ScrollingFramePrefetcher#doScrollingFramePrefetcher, mDisableForMultiOnVsync = " + this.mDisableForMultiOnVsync);
        }
    }

    private boolean disableSFP() {
        return true;
    }

    private void estimationFrameTime(long origFrameTimeNano, Choreographer.FrameData frameData, FrameScenario scenario) {
        Choreographer choreographer = scenario.getChoreographer();
        if (disableSFP() || choreographer == null) {
            this.mIsPreAnim = false;
            scenario.setFrameTimeResult(origFrameTimeNano);
            if (LogUtil.DEBUG) {
                LogUtil.trace("ScrollingFramePrefetcher#disableSFP-because, feature:falseisFling= " + this.mIsFling + "featureLocked= " + mFeatureLocked + "refreshRate: " + ScrollState.getRefreshRate());
                return;
            }
            return;
        }
        if (!this.mAlreadyUpdateDebug) {
            this.mAlreadyUpdateDebug = true;
            scenario.setIsDebug(LogUtil.DEBUG);
        }
        this.mChoreographer = new WeakReference<>(choreographer);
        updateFrameIntervalNanos();
        long result = estimationFrameTimeInternel(origFrameTimeNano, frameData);
        scenario.setFrameTimeResult(result);
    }

    private long estimationFrameTimeInternel(long origFrameTimeNano, Choreographer.FrameData frameData) {
        long result;
        if (this.mFirstFlingFrameTimeNano == -1) {
            updateDynaFrameStatus(0, origFrameTimeNano);
            result = origFrameTimeNano;
            if (Config.mIncreaseBuffer) {
                setBufferSize(this.mActivityInfo.getThreadedRenderer(true), true);
            }
        } else {
            if (LogUtil.DEBUG) {
                LogUtil.trace("ScrollingFramePrefetcher#estimationFrameTimeInternel-before, orig frame time = " + origFrameTimeNano + ", last orig frame time = " + this.mLastOrigFrameTimeNano + ", last frame time = " + this.mLastFrameTimeNano);
            }
            if (!isPreAnimation()) {
                this.mLastFrameTimeNano = correctionFrameTime(origFrameTimeNano, this.mLastFrameTimeNano);
            } else {
                this.mLastFrameTimeNano = this.mLastAnimFrameTimeNano;
            }
            result = this.mLastFrameTimeNano;
        }
        this.mLastOrigFrameTimeNano = origFrameTimeNano;
        if (LogUtil.DEBUG) {
            LogUtil.trace("ScrollingFramePrefetcher#estimationFrameTimeInternel, orig frame time = " + (origFrameTimeNano / 1000000) + ", frame time = " + (origFrameTimeNano / 1000000) + ", last frame time = " + (this.mLastFrameTimeNano / 1000000) + ", last anim frame time = " + (this.mLastAnimFrameTimeNano / 1000000) + ", result = " + (result / 1000000));
        }
        return result;
    }

    private long predictPreAnimTime(long frameTimeNano, long frameIntervalNanos) {
        long result = frameTimeNano + frameIntervalNanos;
        if (LogUtil.DEBUG) {
            LogUtil.trace("ScrollingFramePrefetcher#predictPreAnimTime, orig frame Time = " + (frameTimeNano / 1000000) + ", frameIntervalNanos = " + (frameIntervalNanos / 1000000) + ", next frame time = " + (result / 1000000));
        }
        return result;
    }

    public void onFrameEnd(boolean isFrameBegin, FrameScenario scenario) {
        String dropReason;
        if (this.mWaitForMarkFlingEnd) {
            updateFlingStatus(false, 0L);
        }
        if (disableSFP() || isFrameBegin || this.mChoreographer == null) {
            if (LogUtil.DEBUG) {
                LogUtil.trace("ScrollingFramePrefetcher#onFrameEnd, isFrameBegin = " + isFrameBegin + ", mIsFling = " + this.mIsFling + ", mChoreographer = " + this.mChoreographer);
                return;
            }
            return;
        }
        long nowTimeNano = System.nanoTime();
        boolean isDropFrame = isDropFrame(this.mLastFrameTimeNano, nowTimeNano, FRAME_THRESHOLD);
        if (!isDropFrame || !LogUtil.DEBUG) {
            dropReason = "";
        } else {
            dropReason = "drop frame because this frame too long, will insert new frame when this frame end.";
        }
        if (!isDropFrame && this.mFrameEndTimeNano != -1 && (isDropFrame = isDropFrame(this.mFrameEndTimeNano, nowTimeNano, FRAME_THRESHOLD)) && LogUtil.DEBUG) {
            dropReason = "drop frame because time too long between last frame end with this,will insert new frame when this frame end.";
        }
        if (isDropFrame && !this.mIsAnimDrop) {
            long tmpLastTime = this.mLastFrameTimeNano;
            updateDynaFrameStatus(1, tmpLastTime);
        }
        if (LogUtil.DEBUG) {
            LogUtil.trace("ScrollingFramePrefetcher#onFrameEnd, is drop frame = " + isDropFrame + ", mIsEstimationFrame = " + this.mIsEstimationFrame + ", drop reason = " + dropReason);
        }
        this.mFrameEndTimeNano = nowTimeNano;
        long frameId = scenario.getFrameId();
        if (frameId == -1) {
            this.mEstimationFrameCount++;
        } else {
            this.mEstimationFrameCount = 0;
        }
        if (this.mIsEstimationFrame) {
            this.mIsEstimationFrame = false;
            if (LogUtil.DEBUG) {
                LogUtil.trace("ScrollingFramePrefetcher#onFrameEnd, estimation frame time = " + (this.mLastFrameTimeNano / 1000000));
            }
            if (this.mEstimationFrameCount < 1 && !this.mIsAnimDrop) {
                this.mIsPreAnim = false;
                doEstimationFrameHook(this.mLastFrameTimeNano);
                if (this.mIsFling) {
                    doPreAnimation(this.mLastFrameTimeNano);
                    this.mIsPreAnim = true;
                    return;
                }
                return;
            }
        }
        if (this.mIsPreAnim && !this.mIsAnimDrop) {
            doPreAnimation(this.mLastAnimFrameTimeNano);
        }
    }

    private void doPreAnimation(long frameTimeNano) {
        this.mIsPreAnim = false;
    }

    private boolean isDropFrame(long start, long end, double threshold) {
        if (start == -1) {
            return false;
        }
        long dropTimeNanos = (long) (this.mFrameIntervalNanos * threshold);
        if (end - start > dropTimeNanos) {
            return true;
        }
        return false;
    }

    public boolean isPreAnimation() {
        return false;
    }

    public void setPreAnimation(boolean isPreAnim) {
        this.mIsPreAnim = false;
        this.mIsPreAnim = isPreAnim;
    }

    private void updateFlingStatus(boolean isFling, long frameTimeNano) {
        if (isFling && this.mActivityInfo.isMutilDrawPage()) {
            this.mDisbleSFPForMutiBuffer = true;
        } else {
            this.mDisbleSFPForMutiBuffer = false;
        }
        if (this.mIsFling != isFling) {
            if (LogUtil.DEBUG) {
                LogUtil.trace("ScrollingFramePrefetcher#updateFlingStatus, mIsFling = " + this.mIsFling + ", isFling = " + isFling + " mUserTouchDownWhenFling=" + this.mUserTouchDownWhenFling);
            }
            if (this.mIsPreAnimationRunning && !isFling) {
                this.mWaitForMarkFlingEnd = true;
                return;
            }
            this.mIsFling = isFling;
            updateDynaFrameStatus(2, 0L);
            if (!this.mIsFling) {
                if (this.mUserTouchDownWhenFling) {
                    notifySFPresentBuffer();
                }
                this.mUserTouchDownWhenFling = false;
                this.mChoreographer = null;
            }
            this.mWaitForMarkFlingEnd = false;
            this.mPreAnimationWorkingWhenFling = false;
        }
    }

    public boolean getFling() {
        return this.mIsFling;
    }

    public void setFling(boolean isFling) {
        updateFlingStatus(isFling, 0L);
    }

    private void updateDynaFrameStatus(int status, long frameTimeNanos) {
        switch (status) {
            case 0:
                firstFrameStatus(frameTimeNanos);
                return;
            case 1:
                dropFrameStatus(frameTimeNanos);
                return;
            case 2:
                resetStatus();
                return;
            default:
                return;
        }
    }

    private void firstFrameStatus(long frameTimeNanos) {
        this.mFirstFlingFrameTimeNano = frameTimeNanos;
        this.mIsEstimationFrame = true;
        this.mLastFrameTimeNano = frameTimeNanos;
        this.mLastAnimFrameTimeNano = frameTimeNanos;
        this.mIsPreAnim = false;
        this.mIsAnimDrop = false;
        if (LogUtil.DEBUG) {
            LogUtil.trace("ScrollingFramePrefetcher#firstFrameStatus, mIsEstimationFrame = " + this.mIsEstimationFrame);
        }
    }

    private void dropFrameStatus(long frameTimeNanos) {
        this.mLastFrameTimeNano = frameTimeNanos;
        this.mLastAnimFrameTimeNano = frameTimeNanos;
        this.mIsEstimationFrame = true;
        this.mIsPreAnim = false;
        this.mIsAnimDrop = false;
        if (LogUtil.DEBUG) {
            LogUtil.trace("ScrollingFramePrefetcher#dropFrameStatus, mFirstFlingFrameTimeNano = " + this.mFirstFlingFrameTimeNano + ", mIsEstimationFrame = " + this.mIsEstimationFrame);
        }
    }

    private void resetStatus() {
        this.mFirstFlingFrameTimeNano = -1L;
        this.mLastFrameTimeNano = -1L;
        this.mLastOrigFrameTimeNano = -1L;
        this.mLastAnimFrameTimeNano = -1L;
        this.mFrameEndTimeNano = -1L;
        this.mPreAnimEndTimeNano = -1L;
        this.mIsEstimationFrame = false;
        this.mIsPreAnim = false;
        this.mIsAnimDrop = false;
        this.mLastTimeStampNanos = -1L;
        this.mDisableForMultiOnVsync = false;
        if (LogUtil.DEBUG) {
            LogUtil.trace("ScrollingFramePrefetcher#resetStatus, mFirstFlingFrameTimeNano = " + this.mFirstFlingFrameTimeNano);
        }
    }

    private void updateFrameIntervalNanos() {
        long temp = 1.0E9f / ScrollState.getRefreshRate();
        if (Config.isVariableRefreshRateSupported()) {
            if (this.mVariableRefreshRate != -1) {
                temp = 1000000000 / this.mVariableRefreshRate;
            }
            LogUtil.trace("ScrollingFramePrefetcher#updateFrameIntervalNanos, newTimeNano = " + temp);
        }
        if (this.mFrameIntervalNanos != temp) {
            this.mFrameIntervalNanos = temp;
        }
    }

    private long correctionFrameTime(long frameTimeNano, long lastFrameTimeNano) {
        long targetFrameTime = this.mFrameIntervalNanos + lastFrameTimeNano;
        long diff = frameTimeNano - targetFrameTime;
        if (LogUtil.DEBUG) {
            LogUtil.trace("ScrollingFramePrefetcher#correctionFrameTime, frameTimeNano = " + frameTimeNano + ", lastFrameTimeNano = " + lastFrameTimeNano + ", targetFrameTime = " + targetFrameTime + ", diff = " + diff);
        }
        return diff > 0 ? frameTimeNano : targetFrameTime;
    }

    private void doEstimationFrameHook(long frameTimeNano) {
        Choreographer choreographer;
        if (this.mChoreographer == null || (choreographer = this.mChoreographer.get()) == null) {
            return;
        }
        if (choreographer.isEmptyCallback()) {
            LogUtil.trace("ScrollingFramePrefetcher#no draw at this time, skip.");
            return;
        }
        int buffercount = 0;
        if (Config.getBoostFwkVersion() >= 4) {
            buffercount = this.mActivityInfo.getBufferCountFromProducer();
        }
        if (LogUtil.DEBUG) {
            LogUtil.trace("ScrollingFramePrefetcher#doEstimationFrameHook, buffer count = " + buffercount);
        }
        if (this.mIsAnimDrop || buffercount <= ESTIMATION_BUFFER_COUNT_LIMIT) {
            if (LogUtil.DEBUG) {
                LogUtil.trace("ScrollingFramePrefetcher#doEstimationFrameHook, do new frame");
            }
            choreographer.doEstimationFrame(frameTimeNano);
        }
    }

    private void doPreAnimationHook(long frameTimeNano) {
        Choreographer choreographer;
        if (this.mChoreographer == null || (choreographer = this.mChoreographer.get()) == null) {
            return;
        }
        choreographer.doPreAnimation(frameTimeNano, this.mFrameIntervalNanos);
    }

    public void disableAndLockSFP(boolean locked) {
        LogUtil.traceBegin("resetAndLockSFP");
        mFeatureLocked = locked;
        resetStatusWhenScroll();
        LogUtil.traceEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetStatusWhenScroll() {
        setFling(false);
        setPreAnimation(false);
        this.mPreAnimationWorkingWhenFling = false;
    }

    public void onRequestNextVsync() {
        this.mAppRequestVsync = true;
    }

    public boolean isPreAnimationRunning() {
        return this.mIsPreAnimationRunning;
    }

    private void setBufferSize(ThreadedRenderer render, boolean isScrolling) {
        if (!Config.mIncreaseBuffer || render == null) {
            LogUtil.mLogd(TAG, "render=null, set buffer size error");
            return;
        }
        if (isScrolling) {
            if (this.mDefaultBufferSize == -1) {
                if (ERROR_CODE != ERROR_CODE) {
                    if (ERROR_CODE < 5 && this.mDefaultBufferSize == -1) {
                        this.mDefaultBufferSize = ERROR_CODE;
                        if (this.mLastBufferSize != -1 && ERROR_CODE != this.mLastBufferSize) {
                            this.mDefaultBufferSize = this.mLastBufferSize;
                            LogUtil.mLogd(TAG, "reset buffer size to last " + this.mDefaultBufferSize);
                        }
                        if (LogUtil.DEBUG) {
                            LogUtil.mLogd(TAG, "set buffer size = " + (this.mDefaultBufferSize + 1) + ", isScrolling = " + isScrolling + ", render = " + render);
                        }
                        this.mAlreadyIncreaseBuffer = true;
                        return;
                    }
                    return;
                }
                LogUtil.mLoge(TAG, "get buffer size error.");
                return;
            }
            return;
        }
        if (this.mDefaultBufferSize != -1) {
            this.mLastBufferSize = this.mDefaultBufferSize;
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "reset buffer size = " + this.mDefaultBufferSize + ", isScrolling = " + isScrolling + ", render = " + render);
            }
            this.mDefaultBufferSize = -1;
            this.mAlreadyIncreaseBuffer = false;
        }
    }
}
