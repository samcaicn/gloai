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
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class FramePolicyV3 extends BaseFramePolicy implements ScrollState.RefreshRateChangedListener {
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
    public static final int MSG_RESCUE_ONE_VSYNC_CHECK = 5;
    public static final int MSG_RESCUE_PRE_ANIMATION_CHECK = 12;
    public static final int MSG_RESCUE_SECOND_CHECK = 13;
    public static final int MSG_RESCUE_TIME_OUT = 6;
    public static final int MSG_SCROLL_END = 11;
    public static final int MSG_SCROLL_START = 10;
    public static final int MSG_START_RESCUE_CHECK = 14;
    public static final int MSG_UPDATE_RESCUE_FRAME_ID = 7;
    private static final long NANOS_PER_MS = 1000000;
    private static final float NANOS_PER_MS_F = 1000000.0f;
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
    private static FramePolicyV3 mInstance = null;
    private static float mFrameIntervalTime = 0.0f;
    private static long mFrameIntervalTimeNS = Long.MAX_VALUE;
    private static float mLimitVsyncTime = 0.0f;
    private static long mDelayStopHWUIHintTime = 0;
    private static int mFrameStep = -1;
    private static boolean mIsAnimationStepEnd = false;
    private static boolean mIsTraversalStepEnd = false;
    private static boolean mIsScrolling = false;
    private static boolean mIsPreAnimation = false;
    private static boolean mNewPageStarted = false;
    private static int mRunningCheckMsgStatus = 1;
    private static final Runnable mRunningCheck = new Runnable() { // from class: com.mediatek.boostfwk.policy.frame.FramePolicyV3.1
        @Override // java.lang.Runnable
        public void run() {
            if (LogUtil.DEBUG) {
                LogUtil.trace("msg run--");
            }
            FramePolicyV3.mRunningCheckMsgStatus = 3;
        }
    };
    private final int SBE_RESUCE_MODE_END = 0;
    private final int SBE_RESUCE_MODE_START = 1;
    private final int SBE_RESUCE_MODE_TO_QUEUE_END = 2;
    private int mCurFrameRescueMode = 1;
    private final int SBE_RESCUE_TYPE_WAITING_ANIMATION_END = 1;
    private final int SBE_RESCUE_TYPE_TRAVERSAL_OVER_VSYNC = 2;
    private final int SBE_RESCUE_TYPE_RUNNING = 4;
    private final int SBE_RESCUE_TYPE_COUNTINUE_RESCUE = 8;
    private final int SBE_RESCUE_TYPE_WAITING_VSYNC = 16;
    private final int SBE_RESCUE_TYPE_TRAVERSAL_DYNAMIC = 32;
    private final int SBE_RESCUE_TYPE_OI = 64;
    private final int SBE_RESCUE_TYPE_MAX_ENHANCE = ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY;
    private final int SBE_RESCUE_TYPE_SECOND_RESCUE = ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_MAP;
    private final int SBE_RESCUE_TYPE_BUFFER_COUNT_FILTER = 512;
    private final int SBE_RESCUE_TYPE_PRE_ANIMATION = 1024;
    private final int SBE_RESCUE_TYPE_ENABLE_MARGIN = ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_RO;
    private int mCurFrameRescueType = 0;
    private int mRescueStrength = 50;
    private boolean mUpdateStrength = false;
    private int mRescueStrengthWhenHint = -1;
    private int mUnlockPowerHandle = 0;
    private int mRenderThreadTid = -1;
    private DisplayEventReceiver mDisplayEventReceiver = null;
    private ScrollingFramePrefetcher mScrollingFramePrefetcher = null;
    private final long RESCUE_DOFRAME_TIMEOUT_OUT_MS = 70;
    private final long RESCUE_WAIT_VSYNC_TIMEOUT_OUT_MS = 50;
    private final int RESCUE_BUFFER_COUNT_THREASHOLD = 2;
    private final int SECOND_RESCUE_THREASHOLD = 1;
    private final int OBTIANVIEW_INFLATE_THREASHOLD = 5;
    private final int TRAVERSAL_THREASHOLD = 3;
    private final float TRAVERSAL_OVERTIME_THREASHOLD = 1.5f;
    private int mBLASTBufferCount = 0;
    private boolean mEnableTraversalDynamicRescue = false;
    private boolean mEnableOIDynamicRescue = false;
    private boolean mRescueDoFrame = false;
    private boolean mRescueNextFrame = false;
    private boolean mRescueWhenWaitNextVsync = false;
    private boolean mRescuePreAnimation = false;
    private boolean mRescueCheckByBufferCount = false;
    private boolean mRescueCheckByThridParty = false;
    private volatile boolean mRescueRunning = false;
    private volatile boolean mUpdateFrameId = false;
    private volatile boolean mWaitNextVsync = false;
    private boolean mRescueCheckAgain = false;
    private boolean mHasNextFrame = false;
    private long mCurFrameStartTimeNanos = -1;
    private long mCurFrameTraversalStartTimeNanos = -1;
    private volatile long mCurFrameId = DEFAULT_FRAME_ID;
    private long mLastFrameEndFrameId = DEFAULT_FRAME_ID;
    private long mLastValidFrameId = DEFAULT_FRAME_ID;
    private long mLastFrameEndVsyncWakeupTimeNanos = -1;
    private long mLastFrameEndVsyncDeadLineNanos = -1;
    private long mLastFrameBeginVsyncDeadLineNanos = -1;
    private long mLastFrameDurMS = -1;
    private long mRescuingFrameId = DEFAULT_FRAME_ID;
    private long mMsgCheckTime = Long.MAX_VALUE;
    private long mVsyncFrameId = DEFAULT_FRAME_ID;
    private long mVsyncTimeNanos = -1;
    private long mLastVsyncDeadLineTimeNanos = -1;
    private float mCheckTimeOffset = 0.0f;
    private long mThraversalOvertimeNS = Long.MAX_VALUE;
    private long mRescueTargetTimeNS = 0;
    private long mBufferCountFilterBufferTimeNS = 0;
    private long mSecondRescueTimeMS = 0;
    private boolean mDisableBufferCountFilterDy = false;
    private float mTouchRescueCheckPointOffset = 0.05f;
    private final int RESCUE_SCROLLING_INFO_MAX = 6;
    private final int RESCUE_SCROLLING_INFO_MIN = 3;
    private volatile int mCurScrollingRescueCount = 0;
    private volatile int mCurScrollingOIHintCount = 0;
    private volatile int mCurScrollingOIRescueCount = 0;
    private volatile int mCurScrollingOIRescueMoreCount = 0;
    private volatile int mCurScrollingBufferFilterDropCount = 0;
    private volatile int mCurScrollingTraversalDropCount = 0;
    private RescueInfoOfScroll mCurRescueInfoOfScrolling = null;
    private LinkedList<RescueInfoOfScroll> mRescueInfoOfScrollList = new LinkedList<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static class RescueInfoOfScroll {
        private long endTime;
        private int mBufferFilterFrameDropCount;
        private int mFrameCount;
        private int mOIHintCount;
        private int mOIRescueCount;
        private int mOIRescueMoreCount;
        private int mRescueCount;
        private int mTraversalDropCount;
        private long statrtTime;

        private RescueInfoOfScroll() {
            this.mFrameCount = 0;
            this.mRescueCount = 0;
            this.mOIRescueCount = 0;
            this.mOIRescueMoreCount = 0;
            this.mOIHintCount = 0;
            this.mTraversalDropCount = 0;
            this.mBufferFilterFrameDropCount = 0;
        }
    }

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
                checkWhenRescueTimeOut();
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
            case 10:
                onScrollStateChangeInternal(RESCUE_TO_NEXT_FRAME);
                return;
            case 11:
                onScrollStateChangeInternal(false);
                return;
            case 12:
                preAnimationCheck();
                return;
            case 13:
                secondRescueCheck();
                return;
            case 14:
                startRescueCheckInternal();
                return;
        }
    }

    public static FramePolicyV3 getInstance() {
        if (mInstance == null) {
            synchronized (LOCK) {
                if (mInstance == null) {
                    mInstance = new FramePolicyV3();
                }
            }
        }
        return mInstance;
    }

    private FramePolicyV3() {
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
            this.mTouchEventListener = new ScrollIdentify.TouchEventListener() { // from class: com.mediatek.boostfwk.policy.frame.FramePolicyV3.2
                @Override // com.mediatek.boostfwk.identify.scroll.ScrollIdentify.TouchEventListener
                public void onTouchEvent(MotionEvent event) {
                    FramePolicyV3.this.onTouchEventInternal(event);
                }
            };
            ScrollIdentify.getInstance().registerTouchEventListener(this.mTouchEventListener);
        }
        if (Config.isBufferCountFilterFpsgo) {
            this.mFrameHintMask |= 16;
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
        this.mDisplayEventReceiver = new DisplayEventReceiverImpl(this.mWorkerHandler.getLooper(), 0);
        super.initCoreServiceInternal();
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public boolean initLimitTime(float frameIntervalTime) {
        if (frameIntervalTime > 0.0f && frameIntervalTime != mFrameIntervalTime) {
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
        LogUtil.traceEnd();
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
        removeStartRescueCheck();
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
        mIsAnimationStepEnd = false;
        LogUtil.traceEnd();
    }

    private void onDoFrameEnd(long vsyncWakeUpTime, long vsyncDeadlineNanos) {
        boolean z;
        if (LogUtil.DEBUG) {
            LogUtil.traceBegin("onDoFrameEnd=" + this.mCurFrameId);
        }
        mFrameStep = -1;
        this.mLastFrameEndFrameId = this.mCurFrameId;
        if (this.mCurFrameId > 0) {
            this.mLastValidFrameId = this.mCurFrameId;
        }
        if (vsyncWakeUpTime > 0) {
            this.mLastFrameEndVsyncWakeupTimeNanos = vsyncWakeUpTime;
            this.mLastFrameEndVsyncDeadLineNanos = vsyncDeadlineNanos;
        }
        long curFrameStartTimeNanos = this.mCurFrameStartTimeNanos;
        updateBasicFrameInfo(DEFAULT_FRAME_ID, -1L);
        this.mRescueCheckByBufferCount = false;
        long curTimeNanos = SystemClock.uptimeNanos();
        long frameTimeNS = curTimeNanos - curFrameStartTimeNanos;
        this.mLastFrameDurMS = frameTimeNS > 0 ? frameTimeNS / NANOS_PER_MS : 0L;
        if (this.mCurFrameRescueType != 0) {
            LogUtil.traceAndMLogd("FramePolicy", generateRescueDebugStrFromType(this.mCurFrameRescueType));
            if (Config.isBufferCountFilterSBE && this.mBufferCountFilterBufferTimeNS > 0 && frameTimeNS >= this.mBufferCountFilterBufferTimeNS && (this.mCurFrameRescueType & 2) == 0) {
                this.mCurScrollingBufferFilterDropCount++;
                if (LogUtil.DEBUG) {
                    LogUtil.traceAndMLogd("FramePolicy", "buffer count lead to drop " + frameTimeNS + " " + this.mBufferCountFilterBufferTimeNS);
                }
            }
            if ((this.mCurFrameRescueType & 2) != 0) {
                long traversal2FrameEndTime = curTimeNanos - this.mCurFrameTraversalStartTimeNanos;
                if (traversal2FrameEndTime > this.mThraversalOvertimeNS) {
                    this.mCurScrollingTraversalDropCount++;
                }
            }
            if (this.mEnableTraversalDynamicRescue && (this.mCurFrameRescueType & 32) != 0) {
                long traversal2FrameEndTime2 = curTimeNanos - this.mCurFrameTraversalStartTimeNanos;
                if (traversal2FrameEndTime2 < mFrameIntervalTimeNS) {
                    this.mEnableTraversalDynamicRescue = false;
                }
            }
            if (this.mEnableOIDynamicRescue && (this.mCurFrameRescueType & 64) != 0) {
                if (this.mLastFrameDurMS > 0 && ((float) this.mLastFrameDurMS) < mFrameIntervalTime / 2.0f) {
                    this.mCurScrollingOIRescueMoreCount++;
                }
                if (this.mCurScrollingOIRescueMoreCount >= 5) {
                    this.mEnableOIDynamicRescue = false;
                    this.mCurScrollingOIHintCount = 0;
                }
            }
        }
        this.mCurFrameTraversalStartTimeNanos = 0L;
        this.mBufferCountFilterBufferTimeNS = 0L;
        if (this.mLastFrameEndFrameId > 0 && FrameDecision.getInstance().isObtianViewOrFlutter(this.mLastFrameEndFrameId)) {
            this.mCurScrollingOIHintCount++;
        }
        this.mCurFrameRescueType = 0;
        if (this.mLastFrameEndFrameId != -1) {
            clearAllCheckMsg();
        }
        if (Config.isSecondRescue) {
            this.mWorkerHandler.removeMessages(13);
        }
        if (Config.preRunningRescue && this.mMainHandler != null) {
            if (LogUtil.DEBUG) {
                LogUtil.trace("Check should post check " + frameTimeNS + " " + mFrameIntervalTime);
            }
            if (frameTimeNS > 0 && ((float) frameTimeNS) < mFrameIntervalTime * NANOS_PER_MS_F) {
                postRunningCheck();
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
            if (mDisableFrameRescue) {
                z = false;
            } else {
                mListenFrameHint = RESCUE_TO_NEXT_FRAME;
                z = false;
            }
        } else {
            this.mWorkerHandler.sendMessageAtFrontOfQueue(this.mWorkerHandler.obtainMessage(2));
            this.mWaitNextVsync = false;
            if (this.mHasNextFrame && !mDisableFrameRescue) {
                requestVsync();
                mListenFrameHint = RESCUE_TO_NEXT_FRAME;
            }
            z = false;
            this.mHasNextFrame = false;
        }
        if (mDisableFrameRescue) {
            mListenFrameHint = z;
            this.mWorkerHandler.sendEmptyMessageDelayed(9, mDelayStopHWUIHintTime);
        }
        LogUtil.traceEnd();
    }

    private void postRunningCheck() {
        this.mMainHandler.removeCallbacks(mRunningCheck);
        boolean added = this.mMainHandler.post(mRunningCheck);
        mRunningCheckMsgStatus = 2;
        this.mMsgCheckTime = System.currentTimeMillis();
        if (LogUtil.DEBUG && added) {
            LogUtil.trace("post check ");
        }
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
    public boolean enableRescue(boolean enable, float checkPoint) {
        if (!super.enableRescue(enable, checkPoint)) {
            return false;
        }
        if (mListenFrameHint) {
            this.mWorkerHandler.removeMessages(9);
            updateFrameTask(this.mFrameHintMask, RESCUE_TO_NEXT_FRAME);
            if (this.mCurFrameId != DEFAULT_FRAME_ID && !this.mWorkerHandler.hasMessages(3)) {
                this.mWorkerHandler.sendEmptyMessage(14);
            } else if (mFrameIntervalTime > 0.0f) {
                postRunningCheck();
                this.mWorkerHandler.sendEmptyMessageDelayed(14, mFrameIntervalTime);
            }
            LogUtil.traceEnd();
        }
        return RESCUE_TO_NEXT_FRAME;
    }

    private void removeStartRescueCheck() {
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("FramePolicy", "removeStartRescueCheck");
        }
        this.mRescueCheckByThridParty = false;
        this.mWorkerHandler.removeMessages(14);
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public void doFrameStepHint(boolean isBegin, int step) {
        if (!this.mCoreServiceReady) {
            return;
        }
        if (this.mEnableOIDynamicRescue && step == 7 && this.mCurFrameId > 0 && !this.mRescueDoFrame) {
            onObtainViewOrInflate();
            return;
        }
        if (isBegin) {
            if (step == 1 && this.mCurFrameId == DEFAULT_FRAME_ID) {
                mIsPreAnimation = RESCUE_TO_NEXT_FRAME;
                long delay = mFrameIntervalTime - this.mLastFrameDurMS;
                if (delay > 0) {
                    this.mWorkerHandler.removeMessages(12);
                    this.mWorkerHandler.sendEmptyMessageDelayed(12, delay);
                    if (LogUtil.DEBUG) {
                        LogUtil.traceAndMLogd("FramePolicy", "send msg to check pre-animation " + delay);
                        return;
                    }
                    return;
                }
                return;
            }
            setFrameStep(mappingStepForDoFrame(step));
            if (step == 3) {
                this.mCurFrameTraversalStartTimeNanos = SystemClock.uptimeNanos();
                return;
            }
            return;
        }
        if (step == 1) {
            mIsAnimationStepEnd = RESCUE_TO_NEXT_FRAME;
            mIsPreAnimation = false;
            this.mWorkerHandler.removeMessages(12);
        } else if (step == 3) {
            mIsTraversalStepEnd = RESCUE_TO_NEXT_FRAME;
            FrameDecision.getInstance().updateFrameStatus(this.mCurFrameRescueType, RESCUE_TO_NEXT_FRAME);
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
        if (this.mWorkerHandler.hasMessages(12)) {
            this.mWorkerHandler.removeMessages(12);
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
        this.mWorkerHandler.sendEmptyMessage(scrolling ? 10 : 11);
    }

    private void onScrollStateChangeInternal(boolean scrolling) {
        if (scrolling) {
            if (mNewPageStarted) {
                this.mRescueInfoOfScrollList.clear();
            }
            this.mCurRescueInfoOfScrolling = new RescueInfoOfScroll();
            return;
        }
        mNewPageStarted = false;
        if (this.mCurRescueInfoOfScrolling != null) {
            if (this.mRescueInfoOfScrollList.size() >= 6) {
                this.mRescueInfoOfScrollList.removeFirst();
            }
            this.mCurRescueInfoOfScrolling.mRescueCount = this.mCurScrollingRescueCount;
            this.mCurRescueInfoOfScrolling.mOIRescueCount = this.mCurScrollingOIRescueCount;
            this.mCurRescueInfoOfScrolling.mOIRescueMoreCount = this.mCurScrollingOIRescueMoreCount;
            this.mCurRescueInfoOfScrolling.mOIHintCount = this.mCurScrollingOIHintCount;
            this.mCurRescueInfoOfScrolling.mBufferFilterFrameDropCount = this.mCurScrollingBufferFilterDropCount;
            this.mCurRescueInfoOfScrolling.mTraversalDropCount = this.mCurScrollingTraversalDropCount;
            this.mCurScrollingRescueCount = 0;
            this.mCurScrollingOIRescueCount = 0;
            this.mCurScrollingOIHintCount = 0;
            this.mCurScrollingBufferFilterDropCount = 0;
            this.mCurScrollingTraversalDropCount = 0;
            this.mCurScrollingOIRescueMoreCount = 0;
            this.mRescueInfoOfScrollList.addLast(this.mCurRescueInfoOfScrolling);
            if (this.mRescueInfoOfScrollList.size() >= 3) {
                tryUpdateDyRescue();
                if (Config.isBufferCountFilterSBE && !this.mDisableBufferCountFilterDy) {
                    updateBufferCountFilter();
                }
            }
        }
        this.mCurRescueInfoOfScrolling = null;
    }

    private void updateBufferCountFilter() {
        int bufferCountDrop = 0;
        Iterator<RescueInfoOfScroll> it = this.mRescueInfoOfScrollList.iterator();
        while (it.hasNext()) {
            RescueInfoOfScroll scroll = it.next();
            bufferCountDrop += scroll.mBufferFilterFrameDropCount;
        }
        this.mDisableBufferCountFilterDy = bufferCountDrop > 0 ? RESCUE_TO_NEXT_FRAME : false;
    }

    private void onObtainViewOrInflate() {
        LogUtil.trace("onObtainViewOrInflate");
        clearAllCheckMsg();
        this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
        doSBERescue(192);
    }

    private void tryUpdateDyRescue() {
        int rescueCount = 0;
        int oiRescueCount = 0;
        int oiRescueMoreCount = 0;
        int oiHintCount = 0;
        int tDropCount = 0;
        Iterator<RescueInfoOfScroll> it = this.mRescueInfoOfScrollList.iterator();
        while (it.hasNext()) {
            RescueInfoOfScroll scrolling = it.next();
            rescueCount += scrolling.mRescueCount;
            oiRescueCount += scrolling.mOIRescueCount;
            oiRescueMoreCount += scrolling.mOIRescueMoreCount;
            oiHintCount += scrolling.mOIHintCount;
            tDropCount += scrolling.mTraversalDropCount;
        }
        this.mEnableOIDynamicRescue = false;
        if (Config.isOICheckpoint && oiHintCount > 0 && oiRescueMoreCount < 5 && oiHintCount - oiRescueCount <= 5) {
            this.mEnableOIDynamicRescue = RESCUE_TO_NEXT_FRAME;
        }
        if (Config.isTraversalDynamicCheckpoint && !this.mEnableTraversalDynamicRescue && tDropCount > 3) {
            this.mEnableTraversalDynamicRescue = RESCUE_TO_NEXT_FRAME;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("FramePolicy", "tryUpdateRescueCheckPoint rescueCount:" + rescueCount + " oiRescueCount:" + oiRescueCount + " tRescueCount:" + tDropCount + " oiHintCount:" + oiHintCount + " OIDy:" + this.mEnableOIDynamicRescue + " trversalDy:" + this.mEnableTraversalDynamicRescue);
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

    private void startRescueCheckInternal() {
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("FramePolicy", "startRescueCheckInternal " + mFrameStep + " " + this.mRescueCheckByBufferCount);
        }
        if (this.mCurFrameId == DEFAULT_FRAME_ID) {
            mFrameStep = -1;
        }
        this.mRescueCheckByThridParty = RESCUE_TO_NEXT_FRAME;
        startRescueCheck(System.nanoTime());
    }

    private void requestVsyncInternal() {
        if (LogUtil.DEBUG) {
            LogUtil.traceBegin("requestVsyncInternal frameId= " + this.mCurFrameId);
        }
        removeStartRescueCheck();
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
            LogUtil.traceBegin("onVsyncInternal frameId= " + frameId + " " + mFrameStep + " mRescueCheckByBufferCount=" + this.mRescueCheckByBufferCount);
        }
        this.mVsyncFrameId = frameId;
        this.mVsyncTimeNanos = SystemClock.uptimeNanos();
        startRescueCheck(vsyncDeadlineNanos);
        this.mWaitNextVsync = false;
        LogUtil.traceEnd();
    }

    private synchronized void startRescueCheck(long vsyncDeadlineNanos) {
        if (mFrameStep != 0) {
            setFrameStep(0);
            if (!this.mRescueCheckByBufferCount) {
                rescueCheck(vsyncDeadlineNanos);
            }
        }
    }

    private void clearAllCheckMsg() {
        if (this.mWorkerHandler != null) {
            LogUtil.trace("clearAllCheckMsg");
            this.mWorkerHandler.removeMessages(3);
            this.mWorkerHandler.removeMessages(5);
            this.mWorkerHandler.removeMessages(13);
        }
    }

    private boolean invalidVsync(long vsyncDeadlineNanos) {
        if (vsyncDeadlineNanos <= 0 || vsyncDeadlineNanos <= this.mLastFrameEndVsyncDeadLineNanos) {
            return RESCUE_TO_NEXT_FRAME;
        }
        return false;
    }

    private synchronized void rescueCheck(long vsyncDeadlineNanos) {
        if (!mDisableFrameRescue && (Config.getBoostFwkVersion() <= 2 || (!invalidVsync(vsyncDeadlineNanos) && !this.mRescueDoFrame && !this.mRescueWhenWaitNextVsync))) {
            if (LogUtil.DEBUG) {
                LogUtil.traceBegin("rescueCheck frameId= " + this.mCurFrameId + " vsyncTime=" + this.mVsyncTimeNanos + " frameStartTime=" + this.mCurFrameStartTimeNanos + " runningCheck=" + mRunningCheckMsgStatus + " " + this.mRescueRunning + " " + this.mCheckTimeOffset);
            }
            this.mLastVsyncDeadLineTimeNanos = vsyncDeadlineNanos;
            long vsyncTimeNanos = this.mVsyncTimeNanos;
            long curFrameStartTimeNanos = this.mCurFrameStartTimeNanos;
            float halfCheckTime = mLimitVsyncTime + this.mCheckTimeOffset;
            float oneVsyncCheckTime = mFrameIntervalTime + this.mCheckTimeOffset;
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
            if (LogUtil.DEBUG) {
                LogUtil.trace("send msg with half:" + halfCheckTime + " one:" + oneVsyncCheckTime);
            }
            if (!this.mWaitNextVsync && !this.mRescueCheckAgain && !this.mRescueCheckByThridParty) {
                if (LogUtil.DEBUG) {
                    LogUtil.traceAndMLogd("FramePolicy", "rescue check when mWaitNextVsync=" + this.mWaitNextVsync);
                }
                LogUtil.traceEnd();
                return;
            }
            if (Config.getBoostFwkVersion() > 2) {
                clearAllCheckMsg();
            }
            if (this.mRescueRunning) {
                halfVsyncRescueCheck();
            } else {
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(3), halfCheckTime);
            }
            this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(5), oneVsyncCheckTime);
            LogUtil.traceEnd();
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("FramePolicy", "rescue check when mDisableFrameRescue=" + mDisableFrameRescue + " mRescueDoFrame=" + this.mRescueDoFrame + " mRescueWhenWaitNextVsync=" + this.mRescueWhenWaitNextVsync + " mLastVsyncWakeupTimeNanos=" + this.mLastFrameEndVsyncDeadLineNanos + " vsyncWakeupTimeNanos=" + vsyncDeadlineNanos);
        }
        if (invalidVsync(vsyncDeadlineNanos)) {
            mFrameStep = -1;
        }
    }

    private float adjustCheckTime(float defaultCheckTime, float offset) {
        float checkTime = ((defaultCheckTime * NANOS_PER_MS_F) - offset) / NANOS_PER_MS_F;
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
                        int rescueType = 4;
                        if (mIsPreAnimation) {
                            rescueType = 4 | 1024;
                        }
                        doSBERescue(rescueType);
                    } else {
                        rescueCheckAgain();
                        this.mRescueWhenWaitNextVsync = false;
                    }
                    this.mRescueRunning = false;
                } else {
                    doSBERescue(16);
                }
                this.mRescueStrengthWhenHint = -1;
                break;
            case 1:
            case 2:
            case 3:
                if (!mIsAnimationStepEnd) {
                    this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
                    doSBERescue(1);
                    break;
                }
                break;
            case 4:
                if (this.mEnableTraversalDynamicRescue && !mIsTraversalStepEnd) {
                    this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
                    doSBERescue(32);
                    break;
                }
                break;
        }
        LogUtil.traceEnd();
    }

    private void oneVsyncRescueCheck() {
        if (!this.mRescueDoFrame && mFrameStep == 4 && !mIsTraversalStepEnd) {
            this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
            doSBERescue(2);
            this.mRescueNextFrame = RESCUE_TO_NEXT_FRAME;
        } else if (this.mRescueDoFrame && mFrameStep <= 4 && mFrameStep > -1) {
            this.mRescueNextFrame = RESCUE_TO_NEXT_FRAME;
        }
        if (LogUtil.DEBUG) {
            LogUtil.mLogd("FramePolicy", "oneVsyncRescueCheck mFrameStep=" + mFrameStep + " mRescueNextFrame=" + this.mRescueNextFrame + " mRescueDoFrame=" + this.mRescueDoFrame + " frameId=" + this.mCurFrameId);
        }
    }

    private void preAnimationCheck() {
        if (mIsPreAnimation && this.mCurFrameId == DEFAULT_FRAME_ID && !this.mRescueWhenWaitNextVsync && !this.mWorkerHandler.hasMessages(5)) {
            LogUtil.traceBegin("preAnimationCheck");
            this.mRescuePreAnimation = RESCUE_TO_NEXT_FRAME;
            this.mRescueWhenWaitNextVsync = RESCUE_TO_NEXT_FRAME;
            this.mRescueStrengthWhenHint = this.mActivityInfo.getLastFrameCapacity();
            doSBERescue(1028);
            this.mRescueStrengthWhenHint = -1;
            this.mRescuePreAnimation = false;
            LogUtil.traceEnd();
        }
    }

    private void secondRescueCheck() {
        if (this.mCurFrameId != DEFAULT_FRAME_ID) {
            LogUtil.traceBegin("secondRescueCheck");
            doSBERescue(ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_MAP);
            LogUtil.traceEnd();
        }
    }

    private void updateRescueFrameId() {
        if (this.mRescueWhenWaitNextVsync) {
            this.mRescueWhenWaitNextVsync = false;
            if (Config.getBoostFwkVersion() > 2) {
                this.mRescueStrengthWhenHint = 0;
            }
            this.mUpdateFrameId = RESCUE_TO_NEXT_FRAME;
            doSBERescue(8);
            this.mUpdateFrameId = false;
            this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
            this.mRescueStrengthWhenHint = -1;
            return;
        }
        if (this.mRescueNextFrame) {
            this.mRescueNextFrame = false;
            doSBERescue(8);
            this.mRescueDoFrame = RESCUE_TO_NEXT_FRAME;
        }
    }

    private void doSBERescue(int type) {
        long frameId = this.mCurFrameId;
        if (frameId == DEFAULT_FRAME_ID && mFrameStep != 0 && !this.mRescuePreAnimation) {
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
        String msg = "";
        if (LogUtil.DEBUG) {
            msg = generateRescueDebugStrFromType(type) + " curStep=" + mFrameStep + " mode=" + this.mCurFrameRescueMode;
        }
        this.mCurFrameRescueType |= type;
        if (this.mCurRescueInfoOfScrolling != null) {
            this.mCurScrollingRescueCount++;
            if (FrameDecision.getInstance().isObtianViewOrFlutter(this.mRescuingFrameId)) {
                this.mCurScrollingOIRescueCount++;
            }
        }
        powerHintForRender(PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE, msg);
        this.mWorkerHandler.removeMessages(6);
        this.mWorkerHandler.sendEmptyMessageDelayed(6, this.mRescueWhenWaitNextVsync ? 50L : 70L);
    }

    private void checkWhenRescueTimeOut() {
        if (this.mCurFrameId > 0 && this.mRescueDoFrame && this.mCurFrameId == this.mRescuingFrameId) {
            LogUtil.traceAndMLogd("FramePolicy", "checkWhenRescueTimeOut() rescue to frame end for frame->" + this.mCurFrameId);
        } else {
            shutdownSBERescue("time out");
        }
    }

    private void shutdownSBERescue(String tagMsg) {
        this.mCurFrameRescueMode = 0;
        powerHintForRender(PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE, "shutdown " + tagMsg + " curStep=" + mFrameStep + " mode=" + this.mCurFrameRescueMode);
        clearRescueInfo();
    }

    private void clearRescueInfo() {
        this.mCurFrameRescueType = 0;
        this.mRescuingFrameId = DEFAULT_FRAME_ID;
        this.mRescueWhenWaitNextVsync = false;
        this.mRescueDoFrame = false;
        this.mRescueNextFrame = false;
        this.mWorkerHandler.removeMessages(6);
    }

    private String generateRescueDebugStrFromType(int type) {
        if (!LogUtil.DEBUG || type == 0) {
            return "";
        }
        String result = (type & 1) != 0 ? "Rescue for: waiting animation end |" : "Rescue for:";
        if ((type & 8) != 0) {
            result = result + " update frame id |";
        }
        if ((type & 4) != 0) {
            result = result + " running |";
        }
        if ((type & 2) != 0) {
            result = result + " traversal over vsync |";
        }
        if ((type & 16) != 0) {
            result = result + " waiting vsync |";
        }
        if ((type & 32) != 0) {
            result = result + " traversal dynamic |";
        }
        if ((type & 64) != 0) {
            result = result + " obtainview |";
        }
        if ((type & ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY) != 0) {
            result = result + " max enhance |";
        }
        if ((type & ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_MAP) != 0) {
            result = result + " second rescue |";
        }
        if ((type & 512) != 0) {
            result = result + " buffer count filter |";
        }
        if ((type & 1024) != 0) {
            return result + " pre-animation |";
        }
        return result;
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
        long frameId;
        int bufferCount;
        int renderThreadTid = getRenderThreadTid();
        if (renderThreadTid == Integer.MIN_VALUE) {
            clearRescueInfo();
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd("FramePolicy", this.mCurFrameId + "cancel rescue: " + renderThreadTid);
                return;
            }
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd("FramePolicy", "hint for [" + tagMsg + "] renderId=" + renderThreadTid + " cur_frameId=" + this.mCurFrameId + " re_frameId=" + this.mRescuingFrameId + " strength=" + this.mRescueStrengthWhenHint);
        }
        switch (cmd) {
            case PERF_RES_FPS_FPSGO_STOP_BOOST /* 33571328 */:
                int[] perf_lock_rsc = {cmd, renderThreadTid};
                perfLockAcquire(perf_lock_rsc);
                ScrollPolicy.getInstance().disableMTKScrollingPolicy(RESCUE_TO_NEXT_FRAME);
                break;
            case PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE /* 33802752 */:
                long rescueFrameId = this.mRescuingFrameId;
                if (rescueFrameId == DEFAULT_FRAME_ID || rescueFrameId != -1 || this.mCurFrameId == -1 || rescueFrameId > this.mLastFrameEndFrameId || this.mCurFrameRescueMode != 1) {
                    if (this.mCurFrameId != DEFAULT_FRAME_ID && this.mRescueRunning && !this.mUpdateFrameId) {
                        clearRescueInfo();
                        if (LogUtil.DEBUG) {
                            LogUtil.trace("do not rescue running mCurFrameId=" + this.mCurFrameId);
                        }
                        this.mRescueRunning = false;
                        rescueCheckAgain();
                        break;
                    } else if (!Config.isBufferCountFilterSBE || this.mDisableBufferCountFilterDy || this.mCurFrameId == DEFAULT_FRAME_ID || this.mCurFrameRescueMode == 0 || (this.mCurFrameRescueType & 64) != 0 || (this.mCurFrameRescueType & 4) != 0 || (bufferCount = this.mActivityInfo.getBufferCountFromProducer()) <= 2) {
                        this.mCurFrameRescueType = updateRescueTypeWithPageType(this.mCurFrameRescueType);
                        int strength = Config.getBoostFwkVersion() > 2 ? this.mRescueStrengthWhenHint : 50;
                        long frameId2 = rescueFrameId <= 0 ? 1L : rescueFrameId;
                        if (this.mCurFrameRescueMode != 0) {
                            if (this.mCurFrameRescueMode == 1 && (this.mCurFrameRescueType & 4) != 0 && this.mLastValidFrameId > 0) {
                                long frameId3 = this.mLastValidFrameId + 2;
                                frameId = frameId3;
                            } else {
                                frameId = frameId2;
                            }
                        } else {
                            frameId = Long.MAX_VALUE;
                        }
                        this.mPowerHalWrap.mtkNotifySbeRescue(renderThreadTid, this.mCurFrameRescueMode, strength, this.mCurFrameRescueType, this.mRescueTargetTimeNS, frameId);
                        if (Config.isSecondRescue && this.mSecondRescueTimeMS > 0 && this.mCurFrameId != DEFAULT_FRAME_ID && this.mCurFrameRescueMode != 0 && (this.mCurFrameRescueType & 64) == 0 && (this.mCurFrameRescueType & 4) == 0 && (this.mCurFrameRescueType & ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_MAP) == 0) {
                            this.mWorkerHandler.removeMessages(13);
                            this.mWorkerHandler.sendEmptyMessageDelayed(13, this.mSecondRescueTimeMS);
                            break;
                        }
                    } else {
                        rescueCheckAgainForBufferCountFilter(bufferCount);
                        break;
                    }
                } else {
                    clearRescueInfo();
                    if (LogUtil.DEBUG) {
                        LogUtil.trace("do not rescue frameEndFrameId=" + this.mLastFrameEndFrameId);
                        break;
                    }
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

    private boolean rescueCheckAgainForBufferCountFilter(int bufferCount) {
        this.mCheckTimeOffset = ((bufferCount - 2) * mFrameIntervalTime) - mLimitVsyncTime;
        this.mBufferCountFilterBufferTimeNS = (((bufferCount - 1) * mFrameIntervalTime) - mLimitVsyncTime) * NANOS_PER_MS_F;
        if (LogUtil.DEBUG) {
            LogUtil.trace("do not rescue buffer count->" + bufferCount + " mCurFrameId=" + this.mCurFrameId + " " + this.mCheckTimeOffset);
        }
        clearRescueInfo();
        rescueCheckAgain();
        this.mRescueCheckByBufferCount = RESCUE_TO_NEXT_FRAME;
        this.mCheckTimeOffset = 0.0f;
        return false;
    }

    private int updateRescueTypeWithPageType(int rescueType) {
        if (this.mActivityInfo == null || !this.mActivityInfo.isAOSPPageDesign()) {
            return rescueType;
        }
        int mode = Config.getScrollCommonHwuiMode();
        float refreshRate = ScrollState.getRefreshRate();
        if ((refreshRate <= 61.0f && (mode & 1) == 0) || ((refreshRate > 61.0f && refreshRate <= 91.0f && (mode & 2) == 0) || (refreshRate > 91.0f && (mode & 4) == 0))) {
            return rescueType | ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_RO;
        }
        return rescueType;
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
            if (FramePolicyV3.mInstance != null) {
                if (2 < Config.getBoostFwkVersion()) {
                    this.info.frameId = vsyncEventData.preferredFrameTimeline().vsyncId;
                    this.info.vsyncWakeUpTime = timestampNanos;
                    this.info.vsyncDeadlineTime = vsyncEventData.preferredFrameTimeline().deadline;
                    FramePolicyV3.mInstance.mWorkerHandler.sendMessageAtFrontOfQueue(FramePolicyV3.mInstance.mWorkerHandler.obtainMessage(4, this.info));
                    return;
                }
                FramePolicyV3.mInstance.onVsyncInternal(vsyncEventData.preferredFrameTimeline().vsyncId, vsyncEventData.preferredFrameTimeline().deadline);
            }
        }
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy, com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
    public void onChange(Context c) {
        super.onChange(c);
        if (2 < Config.getBoostFwkVersion()) {
            updateLimitVsyncTime(this.mCheckPoint);
        }
        mNewPageStarted = RESCUE_TO_NEXT_FRAME;
        resetDynamicRescue();
        if (this.mRescueDoFrame || this.mRescueWhenWaitNextVsync) {
            shutdownSBERescue("page change");
        }
        this.mWorkerHandler.removeMessages(10);
        this.mWorkerHandler.removeMessages(11);
    }

    private void resetDynamicRescue() {
        this.mEnableTraversalDynamicRescue = false;
        this.mEnableOIDynamicRescue = false;
        this.mDisableBufferCountFilterDy = false;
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
        clearAllCheckMsg();
        mDisableFrameRescue = RESCUE_TO_NEXT_FRAME;
    }

    private void updateLimitVsyncTime(float checkPoint) {
        mLimitVsyncTime = (float) ((mFrameIntervalTime * checkPoint) - 0.5d);
        this.mRescueTargetTimeNS = (mFrameIntervalTime - mLimitVsyncTime) * NANOS_PER_MS_F;
        this.mThraversalOvertimeNS = mFrameIntervalTime * 1.5f * NANOS_PER_MS_F;
        mFrameIntervalTimeNS = mFrameIntervalTime * NANOS_PER_MS_F;
        this.mSecondRescueTimeMS = mFrameIntervalTime * 1.0f;
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("FramePolicy", "update 1/2 checkpoint:" + checkPoint + " limit vsync time:" + mLimitVsyncTime + " " + this.mRescueTargetTimeNS + " " + this.mThraversalOvertimeNS);
        }
    }
}
