package com.mediatek.boostfwk.policy.frame;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.DisplayEventReceiver;
import android.view.MotionEvent;
import android.view.ThreadedRenderer;
import com.mediatek.boostfwk.identify.scroll.ScrollIdentify;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.info.ScrollState;
import com.mediatek.boostfwk.policy.scroll.ScrollPolicy;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.boostfwk.utils.Util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class FramePolicyV2 extends BaseFramePolicy implements ScrollState.RefreshRateChangedListener {
    private static final long CHECK_TIME_OFFSET_THRESHOLD_NS = 500000;
    private static final long DEFAULT_FRAME_ID = -2147483648L;
    private static final long DEFAULT_FRAME_TIME = -1;
    private static final int FRAME_STEP_BASIC = -1;
    private static final int FRAME_STEP_DEFAULT = -1;
    private static final int FRAME_STEP_DO_FRAME_ANIMATION = 3;
    private static final int FRAME_STEP_DO_FRAME_INPUT = 2;
    private static final int FRAME_STEP_DO_FRAME_TRAVERSAL = 4;
    private static final int FRAME_STEP_VSYNC_FOR_APP_TO_INPUT = 1;
    private static final int FRAME_STEP_VSYNC_FOR_SBE_TO_APP_VSYNC = 0;
    private static final int MAX_WAITING_FRAME_COUNT = 5;
    public static final int MSG_DELAY_STOP_HWUI_HINT = 9;
    public static final int MSG_FRAME_BEGIN = 1;
    public static final int MSG_FRAME_END = 2;
    public static final int MSG_ON_VSYNC = 4;
    public static final int MSG_REQUEST_VSYNC = 8;
    public static final int MSG_RESCUE_HALF_VSYNC_CHECK = 3;
    public static final int MSG_RESCUE_TIME_OUT = 6;
    public static final int MSG_RESUCE_ONE_VSYNC_CHECK = 5;
    public static final int MSG_UPDATE_RESCUE_FRAME_ID = 7;
    private static final long NANOS_PER_MS = 1000000;
    private static final int NON_RENDER_THREAD_TID = -1;
    private static final double NO_DRAW_FRAME_VSYNC_RATIO = 0.1d;
    private static final int PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE = 33802752;
    private static final int PERF_RES_FPS_FPSGO_STOP_BOOST = 33571328;
    private static final int PERF_RES_UX_SBE_RESCUE_ENHANS = 50348800;
    private static final long PREFETCHER_FRAME_ID = -1;
    private static final int RESCUE_COUNT_DOWN_THRESHOLD = 1;
    private static final boolean RESCUE_TO_NEXT_FRAME = true;
    private static final int RUNING_CHECK_STATUS_DEFAULT = 1;
    private static final int RUNING_CHECK_STATUS_EXCUTED = 3;
    private static final int RUNING_CHECK_STATUS_WAITING = 2;
    private int mFrameHintMask;
    private Handler mMainHandler;
    private ScrollIdentify.TouchEventListener mTouchEventListener;
    private static final boolean ENBALE_FRAME_RESCUE = Config.isEnableFrameRescue();
    private static final Object LOCK = new Object();
    private static FramePolicyV2 mInstance = null;
    private static float mFrameIntervalTime = 0.0f;
    private static float mLimitVsyncTime = 0.0f;
    private static long mDelayStopHWUIHintTime = 0;
    private static int mFrameStep = -1;
    private static boolean mIsAnimationStepEnd = false;
    private static boolean mIsTraversalStepEnd = false;
    private static boolean mIsScrolling = false;
    private static int mRunningCheckMsgStatus = 1;
    private static final Runnable mRunningCheck = new Runnable() { // from class: com.mediatek.boostfwk.policy.frame.FramePolicyV2.1
        @Override // java.lang.Runnable
        public void run() {
            if (LogUtil.DEBUG) {
                LogUtil.trace("msg run--");
            }
            FramePolicyV2.mRunningCheckMsgStatus = 3;
        }
    };
    private final int SBE_RESUCE_MODE_END = 0;
    private final int SBE_RESUCE_MODE_START = 1;
    private final int SBE_RESUCE_MODE_TO_QUEUE_END = 2;
    private int mCurFrameRescueMode = 1;
    private int mRescueStrength = 50;
    private boolean mUpdateStrength = false;
    private int mRescueStrengthWhenHint = -1;
    private int mUnlockPowerHandle = 0;
    private int mRenderThreadTid = -1;
    private DisplayEventReceiver mDisplayEventReceiver = null;
    private ScrollingFramePrefetcher mScrollingFramePrefetcher = null;
    private final long RESCUE_DOFRAME_TIMEOUT_OUT_MS = 70;
    private final long RESCUE_WAIT_VSYNC_TIMEOUT_OUT_MS = 50;
    private boolean mRescueDoFrame = false;
    private boolean mRescueNextFrame = false;
    private boolean mRescueWhenWaitNextVsync = false;
    private volatile boolean mRescueRunning = false;
    private volatile boolean mUpdateFrameId = false;
    private volatile boolean mWaitNextVsync = false;
    private boolean mRescueCheckAgain = false;
    private boolean mHasNextFrame = false;
    private long mCurFrameStartTimeNanos = -1;
    private long mCurFrameId = DEFAULT_FRAME_ID;
    private long mLastFrameEndFrameId = DEFAULT_FRAME_ID;
    private long mLastFrameEndVsyncWakeupTimeNanos = -1;
    private long mLastFrameBeginVsyncDeadLineNanos = -1;
    private long mRescuingFrameId = DEFAULT_FRAME_ID;
    private long mMsgCheckTime = Long.MAX_VALUE;
    private long mVsyncFrameId = DEFAULT_FRAME_ID;
    private long mVsyncTimeNanos = -1;
    private long mLastVsyncDeadLineTimeNanos = -1;
    private float mTouchRescueCheckPointOffset = 0.05f;

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    protected void handleMessageInternal(Message msg) {
        switch (msg.what) {
            case 1:
            default:
                return;
            case 2:
                onDoFrameEndInternal(this.mLastFrameEndFrameId);
                return;
            case 3:
                halfVsyncRescueCheck();
                return;
            case 4:
                if (msg.obj != null) {
                    VsyncInfo info = (VsyncInfo) msg.obj;
                    onVsyncInternal(info.frameId, info.vsyncDeadlineTime);
                    return;
                }
                return;
            case 5:
                oneVsyncRescueCheck();
                return;
            case 6:
                shutdownSBERescue("time out");
                return;
            case 7:
                updateRescueFrameId();
                return;
            case 8:
                requestVsyncInternal();
                return;
            case 9:
                dleayStopHwuiHint();
                return;
        }
    }

    public static FramePolicyV2 getInstance() {
        if (mInstance == null) {
            synchronized (LOCK) {
                if (mInstance == null) {
                    mInstance = new FramePolicyV2();
                }
            }
        }
        return mInstance;
    }

    private FramePolicyV2() {
        this.mFrameHintMask = 3;
        this.mMainHandler = null;
        this.mTouchEventListener = null;
        if (Config.getBoostFwkVersion() <= 2) {
            this.mFrameHintMask = 1;
            return;
        }
        if (Config.preRunningRescue) {
            this.mMainHandler = Handler.createAsync(Looper.getMainLooper());
        }
        if (ENBALE_FRAME_RESCUE) {
            this.mTouchEventListener = new ScrollIdentify.TouchEventListener() { // from class: com.mediatek.boostfwk.policy.frame.FramePolicyV2.2
                @Override // com.mediatek.boostfwk.identify.scroll.ScrollIdentify.TouchEventListener
                public void onTouchEvent(MotionEvent event) {
                    FramePolicyV2.this.onTouchEventInternal(event);
                }
            };
            ScrollIdentify.getInstance().registerTouchEventListener(this.mTouchEventListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTouchEventInternal(MotionEvent event) {
        if (!this.mCoreServiceReady || event == null || this.mCheckPoint != 0.5f || ScrollState.getRefreshRate() >= 90.0f) {
            return;
        }
        switch (event.getAction()) {
            case 0:
                if (mFrameIntervalTime != 0.0f) {
                    updateLimitVsyncTime(this.mCheckPoint - this.mTouchRescueCheckPointOffset);
                    return;
                }
                return;
            case 1:
            case 3:
                if (mFrameIntervalTime != 0.0f) {
                    updateLimitVsyncTime(this.mCheckPoint);
                    return;
                }
                return;
            case 2:
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public void initCoreServiceInternal() {
        ActivityInfo.getInstance().getPackageName();
        try {
            this.mDisplayEventReceiver = new DisplayEventReceiverImpl(this.mWorkerHandler.getLooper(), 0);
        } catch (Exception e) {
            if (LogUtil.DEBUG) {
                LogUtil.mLogd("FramePolicy", "initCoreServiceInternal failed " + e.getMessage());
            }
        }
        super.initCoreServiceInternal();
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public boolean initLimitTime(float frameIntervalTime) {
        if (frameIntervalTime > 0.0f && (frameIntervalTime != mFrameIntervalTime || mCheckPointUpdate)) {
            mFrameIntervalTime = frameIntervalTime;
            updateLimitVsyncTime(this.mCheckPoint);
            mDelayStopHWUIHintTime = 5.0f * frameIntervalTime;
            initialRescueStrengthOnce(ScrollState.getRefreshRate());
        }
        if (ENBALE_FRAME_RESCUE && mListenFrameHint && mFrameIntervalTime != 0.0f) {
            return RESCUE_TO_NEXT_FRAME;
        }
        return false;
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public void doFrameHint(boolean isBegin, long frameId, long vsyncWakeUpTime, long vsyncDeadlineNanos) {
        if (!this.mCoreServiceReady) {
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.mLogd("FramePolicy", "vsync is begin = " + isBegin + " frame=" + frameId);
        }
        if (isBegin) {
            onDoFrameBegin(frameId, vsyncDeadlineNanos);
        } else {
            onDoFrameEnd(vsyncWakeUpTime, vsyncDeadlineNanos);
        }
    }

    private void onDoFrameBegin(long frameId, long vsyncDeadlineNanos) {
        if (LogUtil.DEBUG) {
            LogUtil.traceBegin("onDoFrameBegin=" + frameId);
        }
        updateBasicFrameInfo(frameId, SystemClock.uptimeNanos());
        setFrameStep(1);
        this.mRescuingFrameId = DEFAULT_FRAME_ID;
        if (Config.preRunningRescue && this.mMainHandler != null) {
            if (mRunningCheckMsgStatus == 2) {
                LogUtil.trace("remove check ");
                this.mMainHandler.removeCallbacks(mRunningCheck);
            }
            mRunningCheckMsgStatus = 1;
            this.mMsgCheckTime = Long.MAX_VALUE;
        }
        if (2 >= Config.getBoostFwkVersion()) {
            this.mRescueDoFrame = false;
        }
        if (this.mRescueWhenWaitNextVsync || (this.mRescueNextFrame && !mDisableFrameRescue)) {
            if (2 < Config.getBoostFwkVersion()) {
                updateRescueFrameId();
            } else {
                this.mWorkerHandler.sendMessageAtFrontOfQueue(this.mWorkerHandler.obtainMessage(7));
            }
        }
        if (this.mLastFrameBeginVsyncDeadLineNanos > 0 && frameId > 0 && this.mLastFrameBeginVsyncDeadLineNanos == vsyncDeadlineNanos && this.mActivityInfo != null && !this.mActivityInfo.isPage(ActivityInfo.PAGE_TYPE_AOSP_DESIGN_MULTI_FRAME)) {
            this.mActivityInfo.mutilFramePage(RESCUE_TO_NEXT_FRAME);
        }
        if (frameId > 0 && vsyncDeadlineNanos > 0) {
            this.mLastFrameBeginVsyncDeadLineNanos = vsyncDeadlineNanos;
        }
        LogUtil.traceEnd();
    }

    private void onDoFrameEnd(long vsyncWakeUpTime, long vsyncDeadlineNanos) {
        if (LogUtil.DEBUG) {
            LogUtil.traceBegin("onDoFrameEnd=" + this.mCurFrameId);
        }
        mFrameStep = -1;
        this.mLastFrameEndFrameId = this.mCurFrameId;
        if (vsyncWakeUpTime > 0) {
            this.mLastFrameEndVsyncWakeupTimeNanos = vsyncWakeUpTime;
        }
        long curFrameStartTimeNanos = this.mCurFrameStartTimeNanos;
        updateBasicFrameInfo(DEFAULT_FRAME_ID, -1L);
        if (2 >= Config.getBoostFwkVersion() && this.mLastFrameEndFrameId != -1) {
            this.mWorkerHandler.removeMessages(3);
            this.mWorkerHandler.removeMessages(5);
        }
        if (Config.preRunningRescue && this.mMainHandler != null) {
            long frameTime = SystemClock.uptimeNanos() - curFrameStartTimeNanos;
            if (LogUtil.DEBUG) {
                LogUtil.trace("Check should post check " + frameTime + " " + mFrameIntervalTime);
            }
            if (frameTime > 0 && ((float) frameTime) < mFrameIntervalTime * 1000000.0f) {
                this.mMainHandler.removeCallbacks(mRunningCheck);
                boolean added = this.mMainHandler.post(mRunningCheck);
                mRunningCheckMsgStatus = 2;
                this.mMsgCheckTime = System.currentTimeMillis();
                if (LogUtil.DEBUG && added) {
                    LogUtil.trace("post check ");
                }
            } else {
                mRunningCheckMsgStatus = 1;
                this.mMsgCheckTime = Long.MAX_VALUE;
            }
        }
        if (2 < Config.getBoostFwkVersion()) {
            mIsAnimationStepEnd = false;
            if (!mIsTraversalStepEnd && (this.mRescueDoFrame || this.mRescueWhenWaitNextVsync)) {
                shutdownSBERescue("frame end-no draw");
            } else if (this.mRescueWhenWaitNextVsync) {
                shutdownSBERescue("do not update frame id");
            }
            this.mRescueWhenWaitNextVsync = false;
            this.mRescueDoFrame = false;
            mIsTraversalStepEnd = false;
            if (!mDisableFrameRescue) {
                mListenFrameHint = RESCUE_TO_NEXT_FRAME;
            }
        } else {
            this.mWorkerHandler.sendMessageAtFrontOfQueue(this.mWorkerHandler.obtainMessage(2));
            this.mWaitNextVsync = false;
            if (this.mHasNextFrame && !mDisableFrameRescue) {
                requestVsync();
                mListenFrameHint = RESCUE_TO_NEXT_FRAME;
            }
            this.mHasNextFrame = false;
        }
        if (mDisableFrameRescue) {
            mListenFrameHint = false;
            this.mWorkerHandler.sendEmptyMessageDelayed(9, mDelayStopHWUIHintTime);
        }
        LogUtil.traceEnd();
    }

    private void dleayStopHwuiHint() {
        if (!mListenFrameHint) {
            updateFrameTask(this.mFrameHintMask, false);
        }
    }

    private void updateFrameTask(int mask, boolean add) {
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("FramePolicy", "updateFrameTask mask=" + mask);
        }
        ThreadedRenderer.needFrameCompleteHint(ActivityInfo.updateSBEMask(mask, add));
    }

    private void updateBasicFrameInfo(long curFrameId, long frameTimeNanos) {
        this.mCurFrameId = curFrameId;
        this.mCurFrameStartTimeNanos = frameTimeNanos;
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public void doFrameStepHint(boolean isBegin, int step) {
        if (!this.mCoreServiceReady) {
            return;
        }
        if (isBegin) {
            setFrameStep(mappingStepForDoFrame(step));
        } else if (step == 1) {
            mIsAnimationStepEnd = RESCUE_TO_NEXT_FRAME;
        } else if (step == 3) {
            mIsTraversalStepEnd = RESCUE_TO_NEXT_FRAME;
        }
    }

    private int mappingStepForDoFrame(int step) {
        switch (step) {
            case 0:
                return 2;
            case 1:
                return 3;
            case 2:
            default:
                return -1;
            case 3:
                return 4;
        }
    }

    private void setFrameStep(int step) {
        if (step > mFrameStep) {
            mFrameStep = step;
            if (LogUtil.DEBUG) {
                LogUtil.trace("new step=" + step + " frameId=" + this.mCurFrameId);
            }
        }
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public void onRequestNextVsync() {
        if (!mListenFrameHint || !this.mCoreServiceReady) {
            return;
        }
        if (this.mScrollingFramePrefetcher == null) {
            this.mScrollingFramePrefetcher = ScrollingFramePrefetcher.getInstance();
        }
        if (Config.getBoostFwkVersion() > 2) {
            requestVsync();
        } else if (mFrameStep < 1 && !this.mScrollingFramePrefetcher.isPreAnimationRunning()) {
            requestVsync();
        } else {
            this.mHasNextFrame = RESCUE_TO_NEXT_FRAME;
        }
    }

    public void requestVsync() {
        if (!this.mCoreServiceReady) {
            return;
        }
        this.mWorkerHandler.removeMessages(8);
        this.mWorkerHandler.sendEmptyMessage(8);
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public void onScrollStateChange(boolean scrolling) {
        super.onScrollStateChange(scrolling);
        if (LogUtil.DEBUG) {
            LogUtil.mLogd("FramePolicy", "onScrollStateChange scroll=" + scrolling);
        }
        if (mListenFrameHint) {
            this.mWorkerHandler.removeMessages(9);
            updateFrameTask(this.mFrameHintMask, RESCUE_TO_NEXT_FRAME);
        }
    }

    private void onDoFrameEndInternal(long frameId) {
        if (LogUtil.DEBUG) {
            LogUtil.traceBegin("onDoFrameEndInternal frameId= " + frameId);
        }
        mIsAnimationStepEnd = false;
        if (!mIsTraversalStepEnd && (this.mRescueDoFrame || this.mRescueWhenWaitNextVsync)) {
            shutdownSBERescue("frame end-no draw");
        }
        this.mRescueWhenWaitNextVsync = false;
        mIsTraversalStepEnd = false;
        LogUtil.traceEnd();
    }

    private void requestVsyncInternal() {
        if (LogUtil.DEBUG) {
            LogUtil.traceBegin("requestVsyncInternal frameId= " + this.mCurFrameId);
        }
        if (this.mDisplayEventReceiver != null) {
            this.mDisplayEventReceiver.scheduleVsync();
            this.mWaitNextVsync = RESCUE_TO_NEXT_FRAME;
        }
        LogUtil.traceEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVsyncInternal(long frameId, long vsyncDeadlineNanos) {
        if (!this.mWaitNextVsync) {
            if (LogUtil.DEBUG) {
                LogUtil.trace("this vsync is later than doframe, the doframe is end");
                return;
            }
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBegin("onVsyncInternal frameId= " + frameId + " " + mFrameStep);
        }
        this.mVsyncFrameId = frameId;
        this.mVsyncTimeNanos = SystemClock.uptimeNanos();
        if (mFrameStep != 0) {
            setFrameStep(0);
            rescueCheck(vsyncDeadlineNanos);
        }
        this.mWaitNextVsync = false;
        LogUtil.traceEnd();
    }

    private boolean invalidVsync(long vsyncWakeupTimeNanos) {
        if (vsyncWakeupTimeNanos <= 0 || vsyncWakeupTimeNanos > this.mLastVsyncDeadLineTimeNanos) {
            return false;
        }
        return RESCUE_TO_NEXT_FRAME;
    }

    private void rescueCheck(long vsyncDeadlineNanos) {
        if (mDisableFrameRescue || (Config.getBoostFwkVersion() > 2 && (invalidVsync(vsyncDeadlineNanos) || this.mRescueDoFrame || this.mRescueWhenWaitNextVsync))) {
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd("FramePolicy", "rescue check when mDisableFrameRescue=" + mDisableFrameRescue + " mRescueDoFrame=" + this.mRescueDoFrame + " mRescueWhenWaitNextVsync=" + this.mRescueWhenWaitNextVsync + " mLastVsyncWakeupTimeNanos=" + this.mLastVsyncDeadLineTimeNanos + " vsyncWakeupTimeNanos=" + vsyncDeadlineNanos);
                return;
            }
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBegin("rescueCheck frameId= " + this.mCurFrameId + " vsyncTime=" + this.mVsyncTimeNanos + " frameStartTime=" + this.mCurFrameStartTimeNanos + " runningCheck=" + mRunningCheckMsgStatus + " " + this.mRescueRunning);
        }
        this.mLastVsyncDeadLineTimeNanos = vsyncDeadlineNanos;
        long vsyncTimeNanos = this.mVsyncTimeNanos;
        long curFrameStartTimeNanos = this.mCurFrameStartTimeNanos;
        float halfCheckTime = mLimitVsyncTime;
        float oneVsyncCheckTime = mFrameIntervalTime;
        if (curFrameStartTimeNanos > 0) {
            long frameOffset = vsyncTimeNanos - curFrameStartTimeNanos;
            if (frameOffset > CHECK_TIME_OFFSET_THRESHOLD_NS) {
                halfCheckTime = adjustCheckTime(halfCheckTime, (float) frameOffset);
                oneVsyncCheckTime = adjustCheckTime(oneVsyncCheckTime, (float) frameOffset);
            }
        }
        this.mRescueRunning = false;
        if (Config.preRunningRescue && ((this.mCurFrameId == DEFAULT_FRAME_ID || (this.mCurFrameId < 0 && this.mCurFrameId != DEFAULT_FRAME_ID)) && mRunningCheckMsgStatus == 2 && System.currentTimeMillis() - this.mMsgCheckTime >= 1)) {
            this.mRescueRunning = RESCUE_TO_NEXT_FRAME;
            this.mMsgCheckTime = Long.MAX_VALUE;
        }
        this.mWorkerHandler.removeMessages(6);
        if (this.mWaitNextVsync || this.mRescueCheckAgain) {
            if (Config.getBoostFwkVersion() > 2) {
                this.mWorkerHandler.removeMessages(3);
                this.mWorkerHandler.removeMessages(5);
            }
            if (this.mRescueRunning) {
                halfVsyncRescueCheck();
            } else {
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(3), halfCheckTime);
            }
            this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(5), oneVsyncCheckTime);
        } else if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("FramePolicy", "rescue check when mWaitNextVsync=" + this.mWaitNextVsync);
        }
        LogUtil.traceEnd();
    }

    private float adjustCheckTime(float defaultCheckTime, float offset) {
        float checkTime = ((defaultCheckTime * 1000000.0f) - offset) / 1000000.0f;
        if (checkTime > 0.0f) {
            return checkTime;
        }
        return 0.0f;
    }

    private void rescueCheckAgain() {
        this.mRescueCheckAgain = RESCUE_TO_NEXT_FRAME;
        rescueCheck(this.mLastVsyncDeadLineTimeNanos < 0 ? System.nanoTime() : this.mLastVsyncDeadLineTimeNanos);
        this.mRescueCheckAgain = false;
    }

    private void halfVsyncRescueCheck() {
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndLog("FramePolicy", "halfVsyncRescueCheck=" + mFrameStep + " frame=" + this.mCurFrameId + " " + this.mRescueRunning);
        }
        switch (mFrameStep) {
            case 0:
                this.mRescueWhenWaitNextVsync = RESCUE_TO_NEXT_FRAME;
                if (Config.getBoostFwkVersion() > 2) {
                    this.mRescueStrengthWhenHint = this.mActivityInfo.getLastFrameCapacity();
                }
                if (this.mRescueRunning) {
                    if (this.mCurFrameId == DEFAULT_FRAME_ID) {
                        doSBERescue("rescue running");
                    } else {
                        rescueCheckAgain();
                        this.mRescueWhenWaitNextVsync = false;
                    }
                    this.mRescueRunning = false;
                } else {
                    doSBERescue("waiting vsync");
                }
                this.mRescueStrengthWhenHint = -1;
                break;
            case 1:
            case 2:
            case 3:
                if (!mIsAnimationStepEnd) {
                    this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
                    doSBERescue("animation end");
                    break;
                }
                break;
        }
        LogUtil.traceEnd();
    }

    private void oneVsyncRescueCheck() {
        if (!this.mRescueDoFrame && mFrameStep == 4 && !mIsTraversalStepEnd) {
            this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
            doSBERescue("traversal over vsync");
            this.mRescueNextFrame = RESCUE_TO_NEXT_FRAME;
        } else if (this.mRescueDoFrame && mFrameStep <= 4 && mFrameStep > -1) {
            this.mRescueNextFrame = RESCUE_TO_NEXT_FRAME;
        }
        if (LogUtil.DEBUG) {
            LogUtil.mLogd("FramePolicy", "oneVsyncRescueCheck mFrameStep=" + mFrameStep + " mRescueNextFrame=" + this.mRescueNextFrame + " mRescueDoFrame=" + this.mRescueDoFrame + " frameId=" + this.mCurFrameId);
        }
    }

    private void updateRescueFrameId() {
        if (this.mRescueWhenWaitNextVsync) {
            this.mRescueWhenWaitNextVsync = false;
            if (Config.getBoostFwkVersion() > 2) {
                this.mRescueStrengthWhenHint = 0;
            }
            this.mUpdateFrameId = RESCUE_TO_NEXT_FRAME;
            doSBERescue("update frame id");
            this.mUpdateFrameId = false;
            this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
            this.mRescueStrengthWhenHint = -1;
            return;
        }
        if (this.mRescueNextFrame) {
            this.mRescueNextFrame = false;
            doSBERescue("update frame id");
            this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
        }
    }

    private void doSBERescue(String tagMsg) {
        long frameId = this.mCurFrameId;
        if (frameId == DEFAULT_FRAME_ID && mFrameStep != 0) {
            LogUtil.traceAndLog("FramePolicy", "do not rescue beacause frameID=DEFAULT_FRAME_ID");
            return;
        }
        this.mRescuingFrameId = frameId;
        if (this.mUpdateStrength) {
            this.mUpdateStrength = false;
            powerHintForRender(PERF_RES_UX_SBE_RESCUE_ENHANS, "change to " + this.mRescueStrength);
        }
        this.mCurFrameRescueMode = 1;
        if (2 < Config.getBoostFwkVersion() && this.mRescuingFrameId == -1) {
            this.mRescueNextFrame = RESCUE_TO_NEXT_FRAME;
        }
        powerHintForRender(PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE, tagMsg + " curStep=" + mFrameStep + " mode=" + this.mCurFrameRescueMode);
        this.mWorkerHandler.removeMessages(6);
        this.mWorkerHandler.sendEmptyMessageDelayed(6, this.mRescueWhenWaitNextVsync ? 50L : 70L);
    }

    private void shutdownSBERescue(String tagMsg) {
        this.mCurFrameRescueMode = 0;
        powerHintForRender(PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE, "shutdown " + tagMsg + " curStep=" + mFrameStep + " mode=" + this.mCurFrameRescueMode);
        clearRescueInfo();
    }

    private void clearRescueInfo() {
        this.mRescuingFrameId = DEFAULT_FRAME_ID;
        this.mRescueWhenWaitNextVsync = false;
        this.mRescueDoFrame = false;
        this.mRescueNextFrame = false;
        this.mWorkerHandler.removeMessages(6);
    }

    private void initialRescueStrengthOnce(float refreshRate) {
        int old = this.mRescueStrength;
        int result = this.mRescueStrength;
        if (refreshRate <= 65.0f) {
            result = 50;
        } else if (refreshRate < 95.0f) {
            result = 50;
        }
        if (result != old) {
            this.mRescueStrength = result;
            this.mUpdateStrength = RESCUE_TO_NEXT_FRAME;
        }
    }

    @Override // com.mediatek.boostfwk.info.ScrollState.RefreshRateChangedListener
    public void onDisplayRefreshRateChanged(int displayId, float refreshRate, float frameIntervalNanos) {
        initialRescueStrengthOnce(refreshRate);
    }

    private void powerHintForRender(int cmd, String tagMsg) {
        int renderThreadTid = getRenderThreadTid();
        if (renderThreadTid == Integer.MIN_VALUE) {
            clearRescueInfo();
            if (LogUtil.DEBUG) {
                LogUtil.traceAndLog("FramePolicy", this.mCurFrameId + "cancel rescue: " + renderThreadTid);
                return;
            }
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd("FramePolicy", "hint for [" + tagMsg + "] renderId=" + renderThreadTid + " frameId=" + this.mRescuingFrameId + " strength=" + this.mRescueStrengthWhenHint);
        }
        switch (cmd) {
            case PERF_RES_FPS_FPSGO_STOP_BOOST /* 33571328 */:
                int[] perf_lock_rsc = {cmd, renderThreadTid};
                perfLockAcquire(perf_lock_rsc);
                ScrollPolicy.getInstance().disableMTKScrollingPolicy(RESCUE_TO_NEXT_FRAME);
                break;
            case PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE /* 33802752 */:
                long rescueFrameId = this.mRescuingFrameId;
                if (rescueFrameId != DEFAULT_FRAME_ID && rescueFrameId == -1 && this.mCurFrameId != -1 && rescueFrameId <= this.mLastFrameEndFrameId && this.mCurFrameRescueMode == 1) {
                    clearRescueInfo();
                    if (LogUtil.DEBUG) {
                        LogUtil.trace("do not rescue frameEndFrameId=" + this.mLastFrameEndFrameId);
                        break;
                    }
                } else if (this.mCurFrameId != DEFAULT_FRAME_ID && this.mRescueRunning && !this.mUpdateFrameId) {
                    clearRescueInfo();
                    if (LogUtil.DEBUG) {
                        LogUtil.trace("do not rescue running mCurFrameId=" + this.mCurFrameId);
                    }
                    this.mRescueRunning = false;
                    rescueCheckAgain();
                    break;
                } else {
                    int strength = Config.getBoostFwkVersion() > 2 ? this.mRescueStrengthWhenHint : 50;
                    this.mPowerHalWrap.mtkNotifySbeRescue(renderThreadTid, this.mCurFrameRescueMode, strength, rescueFrameId < 0 ? 1L : rescueFrameId);
                    break;
                }
                break;
            case PERF_RES_UX_SBE_RESCUE_ENHANS /* 50348800 */:
                int[] enhance = {PERF_RES_UX_SBE_RESCUE_ENHANS, this.mRescueStrength};
                perfLockAcquireUnlock(enhance);
                break;
            default:
                if (LogUtil.DEBUG) {
                    LogUtil.mLogd("FramePolicy", "not surpport for cmd = " + cmd);
                    break;
                }
                break;
        }
        LogUtil.traceEnd();
    }

    private double drawFrameDelayTime() {
        if (mFrameIntervalTime == 0.0f) {
            return -1.0d;
        }
        float refreshRate = Util.getRefreshRate();
        double delayCheckTime = mFrameIntervalTime * refreshRate * NO_DRAW_FRAME_VSYNC_RATIO;
        return delayCheckTime;
    }

    private int getRenderThreadTid() {
        if (this.mRenderThreadTid == -1) {
            this.mRenderThreadTid = ActivityInfo.getInstance().getRenderThreadTid();
        }
        return this.mRenderThreadTid;
    }

    private void perfLockAcquire(int[] resList) {
        if (this.mPowerHalService != null) {
            this.mPowerHandle = this.mPowerHalService.perfLockAcquire(this.mPowerHandle, 0, resList);
            this.mPowerHalService.perfLockRelease(this.mPowerHandle);
        }
    }

    private void perfLockAcquireUnlock(int[] resList) {
        if (this.mPowerHalService != null) {
            this.mUnlockPowerHandle = this.mPowerHalService.perfLockAcquire(this.mUnlockPowerHandle, 0, resList);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    private static class VsyncInfo {
        long frameId;
        long vsyncDeadlineTime;
        long vsyncWakeUpTime;

        private VsyncInfo() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    private static class DisplayEventReceiverImpl extends DisplayEventReceiver {
        VsyncInfo info;

        public DisplayEventReceiverImpl(Looper looper, int vsyncSource) {
            super(looper, vsyncSource, 0);
            this.info = new VsyncInfo();
        }

        public void onVsync(long timestampNanos, long physicalDisplayId, int frame, DisplayEventReceiver.VsyncEventData vsyncEventData) {
            if (FramePolicyV2.mInstance != null) {
                if (2 < Config.getBoostFwkVersion()) {
                    this.info.frameId = vsyncEventData.preferredFrameTimeline().vsyncId;
                    this.info.vsyncWakeUpTime = timestampNanos;
                    this.info.vsyncDeadlineTime = vsyncEventData.preferredFrameTimeline().deadline;
                    FramePolicyV2.mInstance.mWorkerHandler.sendMessageAtFrontOfQueue(FramePolicyV2.mInstance.mWorkerHandler.obtainMessage(4, this.info));
                    return;
                }
                FramePolicyV2.mInstance.onVsyncInternal(vsyncEventData.preferredFrameTimeline().vsyncId, vsyncEventData.preferredFrameTimeline().deadline);
            }
        }
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy, com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
    public void onChange(Context c) {
        super.onChange(c);
        if (2 < Config.getBoostFwkVersion()) {
            updateLimitVsyncTime(this.mCheckPoint);
        }
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy, com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
    public void onAllActivityPaused(Context c) {
        if (this.mPowerHalService != null) {
            this.mPowerHalService.perfLockRelease(this.mUnlockPowerHandle);
        }
        if (mListenFrameHint) {
            updateFrameTask(this.mFrameHintMask, false);
            mListenFrameHint = false;
        }
    }

    private void updateLimitVsyncTime(float checkPoint) {
        mLimitVsyncTime = (float) ((mFrameIntervalTime * checkPoint) - 0.5d);
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("FramePolicy", "update 1/2 checkpoint:" + checkPoint + " limit vsync time:" + mLimitVsyncTime);
        }
    }
}
