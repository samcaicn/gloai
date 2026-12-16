package com.mediatek.boostfwk.policy.scroll;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.view.ViewConfiguration;
import android.view.Window;
import com.mediatek.boostfwk.identify.ime.IMEIdentify;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.info.RenderInfo;
import com.mediatek.boostfwk.info.ScrollState;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.boostfwk.utils.TasksUtil;
import com.mediatek.powerhalmgr.PowerHalMgr;
import com.mediatek.powerhalmgr.PowerHalMgrFactory;
import com.mediatek.powerhalwrapper.PowerHalWrapper;
import com.mediatek.util.MtkPatterns;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class ScrollPolicy {
    private static float DECELERATION_RATE = 0.0f;
    private static final boolean ENABLE_SCROLL_COMMON_POLICY;
    public static final int FINGER_DOWN = 4;
    private static final int FPSGO_CLEAR_SCROLLING_INFO = 1024;
    private static final int FPSGO_CONTROL = 1;
    private static final int FPSGO_FLING = 4096;
    private static final int FPSGO_GCC_DISABLE = 16;
    private static final int FPSGO_HWUI = 512;
    private static final int FPSGO_MAX_TARGET_FPS = 2;
    private static final int FPSGO_MOVING = 2048;
    private static final int FPSGO_NON_HWUI = 256;
    private static final int FPSGO_QUOTA_DISABLE = 32;
    private static final int FPSGO_RESCUE_ENABLE = 4;
    private static final int FPSGO_RL_ENABLE = 8;
    private static final int FPSGO_RUNNING_CHECK = 64;
    private static final int FPSGO_RUNNING_QUERY = 128;
    private static final int FPSGO_SCROLLING_MAP = 8192;
    private static final float INFLEXION = 0.35f;
    private static int MTKPOWER_HINT_UX_MOVE_SCROLLING = 0;
    private static int MTKPOWER_HINT_UX_SCROLLING = 0;
    private static int MTKPOWER_HINT_UX_SCROLLING_COMMON = 0;
    private static int MTKPOWER_HINT_UX_SCROLLING_COMMON_MASK = 0;
    private static int MTKPOWER_HINT_UX_TOUCH_MOVE = 0;
    private static int NON_RENDER_THREAD_TID = 0;
    private static final long ONESECOND_MS = 1000;
    private static final int PERF_RES_FPS_FBT_RESCUE_ENABLE_PID = 33555968;
    private static final int PERF_RES_FPS_FPSGO_CTL = 33555200;
    private static final int PERF_RES_FPS_FPSGO_NOCTL = 33555456;
    private static final int PERF_RES_FPS_FPSGO_UBOOST = 33851136;
    private static final int PERF_RES_FPS_FSTB_TARGET_FPS_PID = 33554944;
    private static final int PERF_RES_POWERHAL_TOUCH_BOOST_ENABLE = 54560000;
    private static final int PERF_RES_SCHED_SBB_ACTIVE_RATIO = 21251584;
    private static final int PERF_RES_SCHED_SBB_TASK_SET = 21251072;
    private static final int PERF_RES_SCHED_SBB_TASK_UNSET = 21251328;
    private static int RENDER_TID_NON_CHECK = 0;
    private static int RUNNING_CHECK_DELAY_TIME = 0;
    private static int RUNNING_STATE_NO_CHECKED = 0;
    private static int RUNNING_STATE_NO_RUNNING = 0;
    private static int RUNNING_STATE_RUNNING = 0;
    private static final String TAG = "ScrollPolicy";
    private static int mBoostHandle = 0;
    private static long mCheckCommonPolicyTime = 0;
    private static long mCheckFPSTime = 0;
    private static long mDelayReleaseFpsTime = 0;
    private static int mFlingPolicyExeCount = 0;
    private static int mFlutterRenderTid = 0;
    private static long mGameModeCheckTime = 0;
    private static int mLastScrollCommonCMD = 0;
    private static int mMapHandle = 0;
    private static int mPolicyExeCount = 0;
    private static int mPowerHandle = 0;
    private static int mReleaseFPSDuration = 0;
    private static int mRenderThreadTid = 0;
    private static int mSpecialAppDesign = 0;
    private static int mWebviewRenderPid = 0;
    public static final int sFINGER_MOVE = 0;
    public static final int sFINGER_UP = 1;
    public static final int sFLING_HORIZONTAL = 3;
    public static final int sFLING_VERTICAL = 2;
    private static final String sTHREAD_NAME = "ScrollPolicy";
    public static boolean useFPSGo;
    private ActivityInfo mActivityInfo;
    private static ScrollPolicy sInstance = null;
    private static Object lock = new Object();
    private HandlerThread mWorkerThread = null;
    private WorkerHandler mWorkerHandler = null;
    private PowerHalMgr mPowerHalService = PowerHalMgrFactory.getInstance().makePowerHalMgr();
    private PowerHalWrapper mPowerHalWrap = null;
    private ArrayList<Integer> mPerfLockRscList = new ArrayList<>(10);
    private final int FPSGO_RUNNING_CHECK_RUNNING = 10001;
    private final int WEBVIEW_FLUTTER_FPSGO_CTRL_MASK = 311;
    private final int MAP_FPSGO_CTRL_MASK = 53;
    private boolean waitingForReleaseFpsgo = false;
    private int waitingForReleaseFpsgoStep = -1;
    private boolean fpsgoUnderCtrlWhenFling = false;
    private boolean uboostEnable = false;
    private boolean mDisableScrollPolicy = false;
    private boolean mCommonPolicyEnabled = false;
    private boolean mScollingPolicyEnabled = false;
    private int mCurrentScrollStep = -1;
    private int scrollingFingStep = -1;
    private long mLastScrollTimeMS = -1;
    private boolean mIsRealAOSPPage = false;
    private int mAOSPHintCount = 0;
    private final int MOVING_TIMES_THRESHOLD = 100;
    private int mIsAppMoving = 0;
    private long mLastUserDownTimeMS = -1;
    private float ppi = 0.0f;
    private float mPhysicalCoeff = 155670.6f;
    private float mFlingFriction = 0.015f;
    private int mScrollerDuration = 0;
    private int mWebViewRunningState = RUNNING_STATE_NO_CHECKED;
    private int mFlutterRunningState = RUNNING_STATE_NO_CHECKED;
    private boolean mIsWebViewRunningControl = false;
    private boolean mIsFlutterRunningControl = false;
    private ActivityInfo.ActivityChangeListener mActivityChangeListener = new ActivityInfo.ActivityChangeListener() { // from class: com.mediatek.boostfwk.policy.scroll.ScrollPolicy.1
        @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
        public void onChange(Context c) {
            ScrollPolicy.this.resetScrollPolicyStatus(c);
        }

        @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
        public void onAllActivityPaused(Context c) {
            ScrollPolicy.this.resetScrollPolicyStatus(c);
        }
    };
    private IMEIdentify.IMEStateListener mIMEStateListener = new IMEIdentify.IMEStateListener() { // from class: com.mediatek.boostfwk.policy.scroll.ScrollPolicy.2
        @Override // com.mediatek.boostfwk.identify.ime.IMEIdentify.IMEStateListener
        public void onInit(Window window) {
        }

        @Override // com.mediatek.boostfwk.identify.ime.IMEIdentify.IMEStateListener
        public void onVisibilityChange(boolean show) {
            ScrollPolicy.this.mDisableScrollPolicy = show;
            if (show && ScrollState.onScrolling()) {
                ScrollState.setScrolling(false, "ime show");
                if (ScrollPolicy.useFPSGo) {
                    ScrollPolicy.useFPSGo = false;
                }
                if (ScrollPolicy.mPolicyExeCount > 0) {
                    ScrollPolicy.this.mWorkerHandler.sendEmptyMessage(6);
                }
                if (ScrollPolicy.mFlingPolicyExeCount > 0) {
                    ScrollPolicy.this.mWorkerHandler.sendEmptyMessage(9);
                }
            }
        }
    };

    static {
        ENABLE_SCROLL_COMMON_POLICY = Config.getBoostFwkVersion() > 1 && Config.isEnableScrollCommonPolicy();
        mPowerHandle = 0;
        mBoostHandle = 0;
        mMapHandle = 0;
        mReleaseFPSDuration = Config.getVerticalScrollDuration();
        RENDER_TID_NON_CHECK = Integer.MIN_VALUE;
        NON_RENDER_THREAD_TID = -1;
        mRenderThreadTid = RENDER_TID_NON_CHECK;
        mWebviewRenderPid = RENDER_TID_NON_CHECK;
        mFlutterRenderTid = RENDER_TID_NON_CHECK;
        MTKPOWER_HINT_UX_SCROLLING = 43;
        MTKPOWER_HINT_UX_MOVE_SCROLLING = 45;
        MTKPOWER_HINT_UX_SCROLLING_COMMON = 49;
        MTKPOWER_HINT_UX_SCROLLING_COMMON_MASK = 61;
        MTKPOWER_HINT_UX_TOUCH_MOVE = 56;
        mCheckFPSTime = 100L;
        mGameModeCheckTime = 100L;
        mCheckCommonPolicyTime = 16L;
        mDelayReleaseFpsTime = Config.getFpsgoReleaseTime();
        mPolicyExeCount = 0;
        mFlingPolicyExeCount = 0;
        mSpecialAppDesign = -1;
        mLastScrollCommonCMD = MTKPOWER_HINT_UX_SCROLLING_COMMON;
        useFPSGo = false;
        DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        RUNNING_STATE_NO_CHECKED = -1;
        RUNNING_STATE_NO_RUNNING = 0;
        RUNNING_STATE_RUNNING = 1;
        RUNNING_CHECK_DELAY_TIME = 100;
    }

    private void resetFlingState(Context c) {
        this.mWebViewRunningState = RUNNING_STATE_NO_CHECKED;
        this.mFlutterRunningState = RUNNING_STATE_NO_CHECKED;
        this.mFlingFriction = ViewConfiguration.getScrollFriction();
        this.ppi = 0.0f;
        if (this.mWorkerHandler != null) {
            this.mWorkerHandler.removeMessages(17, null);
            this.mWorkerHandler.removeMessages(18, null);
        }
    }

    public static ScrollPolicy getInstance() {
        if (sInstance == null) {
            synchronized (lock) {
                if (sInstance == null) {
                    sInstance = new ScrollPolicy();
                }
            }
        }
        return sInstance;
    }

    public ScrollPolicy() {
        initThread();
        IMEIdentify.getInstance().registerIMEStateListener(this.mIMEStateListener);
        this.mActivityInfo = ActivityInfo.getInstance();
        this.mActivityInfo.registerActivityListener(this.mActivityChangeListener);
    }

    private void initThread() {
        if (this.mWorkerThread != null && this.mWorkerThread.isAlive() && this.mWorkerHandler != null) {
            if (Config.isBoostFwkLogEnable()) {
                LogUtil.mLogi("ScrollPolicy", "re-init");
                return;
            }
            return;
        }
        this.mWorkerThread = new HandlerThread("ScrollPolicy");
        this.mWorkerThread.start();
        Looper looper = this.mWorkerThread.getLooper();
        if (looper == null) {
            LogUtil.mLogd("ScrollPolicy", "Thread looper is null");
        } else {
            this.mWorkerHandler = new WorkerHandler(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public class WorkerHandler extends Handler {
        public static final int MSG_RELEASE_BEGIN = 1;
        public static final int MSG_RELEASE_END = 2;
        public static final int MSG_RELEASE_FPS_CHECK = 3;
        public static final int MSG_RELEASE_FPS_TIMEOUT = 4;
        public static final int MSG_SBE_DELAY_RELEASE_FPSGO = 11;
        public static final int MSG_SBE_DELAY_RELEASE_TARGET_FPS = 14;
        public static final int MSG_SBE_DISABLE_FPSGO_COUNT_DOWN = 12;
        public static final int MSG_SBE_DISABLE_TOUCH_BOOST = 19;
        public static final int MSG_SBE_FLING_POLICY_BEGIN = 8;
        public static final int MSG_SBE_FLING_POLICY_END = 9;
        public static final int MSG_SBE_FLING_POLICY_FLAG_END = 10;
        public static final int MSG_SBE_FLUTTER_CHECK = 18;
        public static final int MSG_SBE_GAME_MODE_ON_WEBVIEW_CHECK = 15;
        public static final int MSG_SBE_POLICY_BEGIN = 5;
        public static final int MSG_SBE_POLICY_END = 6;
        public static final int MSG_SBE_POLICY_FLAG_END = 7;
        public static final int MSG_SBE_SCROLL_COMMON_POLICY_COUNT_DOWN = 13;
        public static final int MSG_SBE_TOUCH_MOVE_BOOST = 16;
        public static final int MSG_SBE_WEBVIEW_CHECK = 17;

        WorkerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    ScrollPolicy.this.releaseTargetFPSInternel(true);
                    return;
                case 2:
                    ScrollPolicy.this.releaseTargetFPSInternel(false);
                    return;
                case 3:
                default:
                    return;
                case 4:
                    ScrollPolicy.this.releaseTargetFPSInternel(false);
                    return;
                case 5:
                    ScrollPolicy.this.mtkScrollingPolicy(true);
                    return;
                case 6:
                    ScrollPolicy.this.mtkScrollingPolicy(false);
                    return;
                case 7:
                    if (ScrollPolicy.mPolicyExeCount > 0) {
                        ScrollPolicy.mPolicyExeCount = 0;
                        ScrollPolicy.this.enableFPSGo(false, 0);
                        return;
                    }
                    return;
                case 8:
                    ScrollPolicy.this.mtkScrollingFlingPolicy(true, msg.arg1);
                    return;
                case 9:
                    ScrollPolicy.this.mtkScrollingFlingPolicy(false);
                    return;
                case 10:
                    if (ScrollPolicy.mFlingPolicyExeCount > 0) {
                        ScrollPolicy.mFlingPolicyExeCount = 0;
                        ScrollPolicy.this.enableFPSGo(false, ScrollPolicy.this.scrollingFingStep);
                        return;
                    }
                    return;
                case 11:
                    ScrollPolicy.this.waitingForReleaseFpsgo = false;
                    ScrollPolicy.this.enableFPSGo(false, ScrollPolicy.this.waitingForReleaseFpsgoStep);
                    ScrollPolicy.this.waitingForReleaseFpsgoStep = -1;
                    return;
                case 12:
                    ScrollPolicy.useFPSGo = false;
                    ScrollPolicy.this.enableFPSGo(false, ScrollPolicy.this.scrollingFingStep);
                    return;
                case 13:
                    ScrollPolicy.this.scrollCommonPolicyCheck();
                    return;
                case 14:
                    ScrollPolicy.this.delayReleaseTargetFPSInternal();
                    return;
                case 15:
                    ScrollPolicy.this.gameModeOnWebviewCheck(msg.arg1);
                    return;
                case 16:
                    ScrollPolicy.this.checkTouchMoveBoostIfNeeded();
                    return;
                case 17:
                    ScrollPolicy.this.updateSpecialPageType(4);
                    return;
                case 18:
                    ScrollPolicy.this.updateSpecialPageType(8);
                    return;
                case 19:
                    ScrollPolicy.this.disableTouchBoost();
                    return;
            }
        }
    }

    public void scrollHint(int step, int specialAppDesign) {
        if (this.mDisableScrollPolicy) {
            LogUtil.traceAndMLogd("ScrollPolicy", "scroll policy has been disable");
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd("ScrollPolicy", "scrollHint step=" + step + " pageType" + specialAppDesign + " mCurrentScrollStep" + this.mCurrentScrollStep);
        }
        this.mCurrentScrollStep = step;
        switch (step) {
            case 0:
                if (useFPSGo) {
                    useFPSGo = false;
                }
                if (mSpecialAppDesign == -1) {
                    mSpecialAppDesign = specialAppDesign;
                }
                if (this.mWorkerHandler.hasMessages(15)) {
                    this.mWorkerHandler.removeMessages(15);
                }
                if (mPolicyExeCount == 0) {
                    this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(5, null));
                }
                this.mIsAppMoving++;
                if (Config.isEnableMoveBoost() && this.mWorkerHandler.hasMessages(16)) {
                    this.mWorkerHandler.removeMessages(16);
                    break;
                }
                break;
            case 1:
                this.mIsAppMoving = 0;
                if (Config.getBoostFwkVersion() >= 3) {
                    this.mWorkerHandler.removeMessages(19, null);
                }
                this.mWorkerHandler.removeMessages(5, null);
                this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(6, null));
                if (Config.isEnableMoveBoost() && this.mWorkerHandler.hasMessages(16)) {
                    this.mWorkerHandler.removeMessages(16);
                    break;
                }
                break;
            case 2:
            case 3:
                this.scrollingFingStep = step;
                if (mFlingPolicyExeCount == 0) {
                    this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(8, null));
                    break;
                }
                break;
            case 4:
                this.mLastUserDownTimeMS = System.currentTimeMillis();
                this.mIsAppMoving = 0;
                this.mAOSPHintCount = 0;
                if (this.mWorkerHandler.hasMessages(15)) {
                    this.mWorkerHandler.removeMessages(15);
                }
                if (Config.isEnableMoveBoost()) {
                    if (this.mWorkerHandler.hasMessages(16)) {
                        this.mWorkerHandler.removeMessages(16);
                    }
                    this.mWorkerHandler.sendEmptyMessageDelayed(16, 110L);
                }
                resetScrollerState();
                break;
        }
        LogUtil.traceEnd();
    }

    public void scrollHint(int step, int specialAppDesign, int velocity) {
        if (this.mDisableScrollPolicy) {
            LogUtil.traceAndMLogd("ScrollPolicy", "scroll policy has been disable");
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd("ScrollPolicy", "scrollHintWithVelocity step=" + step + " pageType " + specialAppDesign + " mCurrentScrollStep " + this.mCurrentScrollStep + " velocity = " + velocity);
        }
        this.mCurrentScrollStep = step;
        switch (step) {
            case 2:
            case 3:
                this.scrollingFingStep = step;
                if (mFlingPolicyExeCount == 0) {
                    this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(8, velocity, 0, null));
                    break;
                }
                break;
        }
        LogUtil.traceEnd();
    }

    public void switchToFPSGo(boolean enableFPSGo) {
        if (this.mDisableScrollPolicy) {
            LogUtil.traceAndLog("ScrollPolicy", "switchToFPSGo scroll policy has been disable");
            return;
        }
        useFPSGo = enableFPSGo;
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd("ScrollPolicy", "switchToFPSGo " + (enableFPSGo ? MtkPatterns.KEY_URLDATA_START : "stop"));
        }
        if (!this.mIsRealAOSPPage && this.mActivityInfo.isAOSPPageDesign()) {
            this.mIsRealAOSPPage = true;
            this.mAOSPHintCount++;
        }
        if (enableFPSGo) {
            disableMTKScrollingPolicy(false);
        }
        LogUtil.traceEnd();
    }

    public void disableMTKScrollingPolicy(boolean needCheckBoostNow) {
        if (needCheckBoostNow && mPolicyExeCount == 0) {
            return;
        }
        this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(9, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mtkScrollingPolicy(boolean enable) {
        if (this.mPowerHalService == null) {
            LogUtil.mLogw("ScrollPolicy", "mPowerHalService is null");
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd("ScrollPolicy", "mtkScrollingPolicy " + (enable ? MtkPatterns.KEY_URLDATA_START : "stop"));
        }
        if (enable) {
            if (mPolicyExeCount == 0) {
                if (Config.getBoostFwkVersion() <= 2 && this.mActivityInfo.isPage(32)) {
                    mPolicyExeCount++;
                    ScrollState.setScrolling(false, "PAGE_TYPE_WEBVIEW_60FPS");
                    disableTouchBoost();
                    LogUtil.traceEnd();
                    return;
                }
                disableMTKScrollingFlingPolicyIfNeeded(false);
                if (this.mActivityInfo.isSpecialPageDesign()) {
                    powerHintUxScrollPolicy(MTKPOWER_HINT_UX_MOVE_SCROLLING, Config.getVerticalScrollDuration());
                }
                if (ScrollState.isScrolling()) {
                    ScrollState.setScrolling(false, "new touch down");
                    notifyHWUIScrollingType(false);
                }
                ScrollState.onScrollWhenMove(true);
                enableFPSGo(true, 0);
                mPolicyExeCount++;
                if (Config.getBoostFwkVersion() >= 3) {
                    delayDisableTouchBoost();
                } else {
                    disableTouchBoost();
                }
                this.mScollingPolicyEnabled = true;
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(7, null), Config.getVerticalScrollDuration() - mCheckFPSTime);
            }
        } else {
            ScrollState.onScrollWhenMove(false);
            mPolicyExeCount = 0;
            this.mWorkerHandler.removeMessages(7, null);
            powerHintUxScrollPolicy(MTKPOWER_HINT_UX_MOVE_SCROLLING, 0);
            this.mScollingPolicyEnabled = false;
            if (!useFPSGo) {
                delayControlFpsgo(0, true);
            }
        }
        LogUtil.traceEnd();
    }

    public void disableMTKScrollingFlingPolicyIfNeeded(boolean disableFpsgo) {
        if (mFlingPolicyExeCount != 0) {
            LogUtil.traceAndMLogd("ScrollPolicy", "disable Scrolling FlingPolicy");
            this.mWorkerHandler.removeMessages(10, null);
            powerHintUxScrollPolicy(MTKPOWER_HINT_UX_SCROLLING, 0);
            if (disableFpsgo) {
                this.mWorkerHandler.sendEmptyMessage(10);
            } else {
                mFlingPolicyExeCount = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mtkScrollingFlingPolicy(boolean enable) {
        mtkScrollingFlingPolicy(enable, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mtkScrollingFlingPolicy(boolean enable, int velocity) {
        int min;
        int duration;
        if (this.mPowerHalService == null) {
            LogUtil.mLogw("ScrollPolicy", "mPowerHalService is null");
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndLog("ScrollPolicy", "mtkScrollingFlingPolicyWithVelocity " + (enable ? MtkPatterns.KEY_URLDATA_START : "stop") + " " + mFlingPolicyExeCount + " " + useFPSGo + " velocity = " + velocity + " isFlutter " + this.mActivityInfo.isPage(8) + " isWebView " + this.mActivityInfo.isPage(4) + " pageType " + this.mActivityInfo.getPageType());
        }
        if (enable) {
            if (mFlingPolicyExeCount == 0 && !useFPSGo) {
                this.mIsRealAOSPPage = false;
                if ((velocity > 0 || this.mScrollerDuration > 0) && Config.getBoostFwkVersion() >= 4) {
                    if (this.scrollingFingStep == 3) {
                        min = Config.getHorizontalScrollDuration();
                    } else {
                        min = Math.min(getSplineFlingDuration(velocity), Config.getVerticalScrollDuration());
                    }
                    duration = min;
                } else {
                    duration = this.scrollingFingStep == 3 ? Config.getHorizontalScrollDuration() : Config.getVerticalScrollDuration();
                }
                if (LogUtil.DEBUG) {
                    LogUtil.traceAndLog("ScrollPolicy", "FlingPolicyWithVelocity  duration = " + duration);
                }
                powerHintUxScrollPolicy(MTKPOWER_HINT_UX_SCROLLING, duration);
                ScrollState.onGestureFling(true);
                enableFPSGo(true, this.scrollingFingStep);
                mFlingPolicyExeCount++;
                this.mWorkerHandler.removeMessages(10, null);
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(10, null), duration);
                if (velocity > 0 && Config.getBoostFwkVersion() >= 4) {
                    startSpecialPageRunningCheck(4);
                }
            }
        } else {
            if (this.mActivityInfo.isAOSPPageDesign() && !this.mActivityInfo.isPage(1024) && this.mAOSPHintCount == 0) {
                LogUtil.mLoge("SBE", "this page is abnormal implementation");
                if (LogUtil.DEBUG && this.mActivityInfo.getContext() != null) {
                    LogUtil.traceAndMLogd("ScrollPolicy", "this page is abnormal implementation ac=" + this.mActivityInfo.getContext());
                }
            }
            ScrollState.onGestureFling(false);
            mFlingPolicyExeCount = 0;
            this.mWorkerHandler.removeMessages(10, null);
            powerHintUxScrollPolicy(MTKPOWER_HINT_UX_SCROLLING, 0);
            if (useFPSGo) {
                enableFPSGo(true, this.scrollingFingStep);
            } else {
                delayControlFpsgo(this.scrollingFingStep, true);
            }
        }
        LogUtil.traceEnd();
    }

    private int getSplineFlingDuration(int velocity) {
        if (this.mScrollerDuration > 0) {
            return this.mScrollerDuration;
        }
        if (this.mWebViewRunningState == RUNNING_STATE_RUNNING && this.mActivityInfo.isPage(4) && !this.mActivityInfo.isPage(8)) {
            if (this.ppi == 0.0f) {
                Context context = this.mActivityInfo.getContext();
                if (context != null) {
                    this.ppi = context.getResources().getDisplayMetrics().density * 160.0f;
                    if (this.ppi <= 0.0f) {
                        this.ppi = 0.0f;
                        return Config.getVerticalScrollDuration();
                    }
                    this.mPhysicalCoeff = this.ppi * 386.0878f * 0.84f;
                } else {
                    return Config.getVerticalScrollDuration();
                }
            }
            double l = getSplineDeceleration(velocity);
            double decelMinusOne = DECELERATION_RATE - 1.0d;
            return (int) (Math.exp(l / decelMinusOne) * 1000.0d);
        }
        return Config.getVerticalScrollDuration();
    }

    private double getSplineDeceleration(int velocity) {
        return Math.log((Math.abs(velocity) * INFLEXION) / (this.mFlingFriction * this.mPhysicalCoeff));
    }

    public void setScrollerDuration(int duration) {
        this.mScrollerDuration = duration;
    }

    private void resetScrollerState() {
        this.mScrollerDuration = 0;
    }

    private void startSpecialPageRunningCheck(int pageType) {
        if (LogUtil.DEBUG) {
            LogUtil.traceAndLog("ScrollPolicy", "startSpecialPageRunningCheck  pageType = " + pageType);
        }
        switch (pageType) {
            case 4:
                getPowerHalWrapper().mtkSetSbePolicy(TasksUtil.WEB_RENDER_NAME, TasksUtil.WEBVIEW_TASKS, 5, Process.myPid(), 64, 1);
                this.mWorkerHandler.removeMessages(17, null);
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(17, null), RUNNING_CHECK_DELAY_TIME);
                return;
            case 8:
                getPowerHalWrapper().mtkSetSbePolicy(TasksUtil.FLUTTER_RENDER_TASKS, this.mActivityInfo.getFlutterRenderTask(), this.mActivityInfo.getFlutterRenderTaskNum(), Process.myPid(), 64, 1);
                this.mWorkerHandler.removeMessages(18, null);
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(18, null), RUNNING_CHECK_DELAY_TIME);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSpecialPageType(int pageType) {
        switch (pageType) {
            case 4:
                int running = getPowerHalWrapper().mtkSetSbePolicy(TasksUtil.WEB_RENDER_NAME, TasksUtil.WEBVIEW_TASKS, 5, Process.myPid(), 128, 1);
                getPowerHalWrapper().mtkSetSbePolicy(TasksUtil.WEB_RENDER_NAME, TasksUtil.WEBVIEW_TASKS, 5, Process.myPid(), 64, 0);
                if (LogUtil.DEBUG) {
                    LogUtil.traceAndMLogd("ScrollPolicy", "webview running->" + running);
                }
                if (running == 10001) {
                    if (this.mWebViewRunningState != RUNNING_STATE_RUNNING) {
                        this.mActivityInfo.tryUpdateWebViewRenderPid();
                    }
                    this.mWebViewRunningState = RUNNING_STATE_RUNNING;
                } else {
                    this.mWebViewRunningState = RUNNING_STATE_NO_RUNNING;
                }
                if (this.mWebViewRunningState == RUNNING_STATE_NO_RUNNING && this.mIsWebViewRunningControl) {
                    fpsgoReleaseCtrlPages(4);
                }
                mSpecialAppDesign = this.mActivityInfo.updateSpecialPageTypeIfNecessary(running == 10001, 4);
                startSpecialPageRunningCheck(8);
                return;
            case 8:
                int running2 = getPowerHalWrapper().mtkSetSbePolicy(TasksUtil.FLUTTER_RENDER_TASKS, this.mActivityInfo.getFlutterRenderTask(), this.mActivityInfo.getFlutterRenderTaskNum(), Process.myPid(), 128, 1);
                getPowerHalWrapper().mtkSetSbePolicy(TasksUtil.FLUTTER_RENDER_TASKS, this.mActivityInfo.getFlutterRenderTask(), this.mActivityInfo.getFlutterRenderTaskNum(), Process.myPid(), 64, 0);
                if (LogUtil.DEBUG) {
                    LogUtil.traceAndMLogd("ScrollPolicy", "flutter running->" + running2 + " task->" + this.mActivityInfo.getFlutterRenderTask());
                }
                if (running2 == 10001) {
                    if (this.mFlutterRunningState != RUNNING_STATE_RUNNING) {
                        this.mActivityInfo.updateFlutterRenderTaskInfo();
                    }
                    this.mFlutterRunningState = RUNNING_STATE_RUNNING;
                } else {
                    this.mFlutterRunningState = RUNNING_STATE_NO_RUNNING;
                }
                if (this.mFlutterRunningState == RUNNING_STATE_NO_RUNNING && this.mIsFlutterRunningControl) {
                    fpsgoReleaseCtrlPages(8);
                }
                mSpecialAppDesign = this.mActivityInfo.updateSpecialPageTypeIfNecessary(running2 == 10001, 8);
                return;
            default:
                return;
        }
    }

    private PowerHalWrapper getPowerHalWrapper() {
        if (this.mPowerHalWrap == null) {
            this.mPowerHalWrap = PowerHalWrapper.getInstance();
        }
        return this.mPowerHalWrap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableFPSGo(boolean enable, int step) {
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndLog("ScrollPolicy", "enableFPSGo " + (enable ? MtkPatterns.KEY_URLDATA_START : "stop"));
        }
        this.mWorkerHandler.removeMessages(12);
        this.mWorkerHandler.removeMessages(15);
        if (enable) {
            releaseFPSGOControl(true, step);
            if (useFPSGo) {
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(12, null), Config.getVerticalScrollDuration() - mCheckFPSTime);
            }
        } else {
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd("ScrollPolicy", "App Moving but no up, continue fpsgo " + this.mIsAppMoving + " " + this.mLastUserDownTimeMS);
            }
            if (Config.getBoostFwkVersion() > 2 && this.mIsAppMoving > 100 && this.mLastUserDownTimeMS > 0 && System.currentTimeMillis() - this.mLastUserDownTimeMS > (Config.getVerticalScrollDuration() - mCheckFPSTime) - 50 && this.mActivityInfo.isPage(4)) {
                if (LogUtil.DEBUG) {
                    LogUtil.traceAndMLogd("ScrollPolicy", "App Moving but no up, continue fpsgo, start check");
                }
                this.mPowerHalWrap.mtkSetSbePolicy(TasksUtil.WEB_RENDER_NAME, TasksUtil.WEBVIEW_TASKS, 5, Process.myPid(), 64, 1);
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(15, step, -1), mGameModeCheckTime);
            } else {
                releaseFPSGOControl(false, step);
            }
        }
        LogUtil.traceEnd();
    }

    public void gameModeOnWebviewCheck(int step) {
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("ScrollPolicy", "game mode checking on webview  " + this.mIsAppMoving);
        }
        if (this.mIsAppMoving == 0) {
            return;
        }
        int running = this.mPowerHalWrap.mtkSetSbePolicy(TasksUtil.WEB_RENDER_NAME, TasksUtil.WEBVIEW_TASKS, 5, Process.myPid(), 128, 1);
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("ScrollPolicy", "game mode checking on webview running->" + running);
        }
        if (running == 10001) {
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd("ScrollPolicy", "game mode webview is running continue fpsgo");
            }
            this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(12, null), Config.getVerticalScrollDuration() - mCheckFPSTime);
            return;
        }
        releaseFPSGOControl(false, step);
    }

    private void delayControlFpsgo(int step, boolean enable) {
        if (!enable) {
            this.mWorkerHandler.removeMessages(11, null);
            this.waitingForReleaseFpsgoStep = -1;
        } else if (!this.waitingForReleaseFpsgo) {
            this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(11, null), mDelayReleaseFpsTime);
            this.waitingForReleaseFpsgoStep = step;
        }
        this.waitingForReleaseFpsgo = enable;
    }

    private void releaseFPSGOControl(boolean isBegin, int step) {
        releaseFPSGOControl(isBegin, step, null);
    }

    private void releaseFPSGOControl(boolean isBegin, int step, int[] commands) {
        String log;
        int renderThreadTid = getRenderThreadTid();
        boolean isDisableFrameTracking = Config.isDisableFrameDecision();
        Integer valueOf = Integer.valueOf(PERF_RES_FPS_FPSGO_NOCTL);
        Integer valueOf2 = Integer.valueOf(PERF_RES_FPS_FPSGO_CTL);
        if (isBegin) {
            delayControlFpsgo(2, false);
            if (isDisableFrameTracking) {
                this.mPerfLockRscList.add(valueOf2);
                this.mPerfLockRscList.add(Integer.valueOf(renderThreadTid));
            }
            if (step == 2 || step == 3) {
                if (!this.fpsgoUnderCtrlWhenFling && Config.getBoostFwkVersion() <= 2) {
                    this.mPerfLockRscList.add(valueOf);
                    this.mPerfLockRscList.add(Integer.valueOf(-renderThreadTid));
                } else if (isDisableFrameTracking) {
                    this.mPerfLockRscList.set(0, 0);
                    this.mPerfLockRscList.set(1, 0);
                }
                this.fpsgoUnderCtrlWhenFling = true;
                uBoostAcquire();
            }
            this.mLastScrollTimeMS = System.currentTimeMillis();
            if (!this.mCommonPolicyEnabled || Config.getBoostFwkVersion() > 2) {
                enableScrollingCommonCMD(true);
            }
            log = "start " + step;
        } else {
            if (isDisableFrameTracking) {
                this.mPerfLockRscList.add(valueOf2);
                this.mPerfLockRscList.add(Integer.valueOf(-renderThreadTid));
            }
            if (step == 2 || step == 3) {
                if (Config.getBoostFwkVersion() <= 2) {
                    this.mPerfLockRscList.add(valueOf);
                    this.mPerfLockRscList.add(Integer.valueOf(renderThreadTid));
                }
                this.fpsgoUnderCtrlWhenFling = false;
                uBoostRelease();
            }
            enableScrollingCommonCMD(false);
            mSpecialAppDesign = -1;
            log = "end " + step;
        }
        fpsgoCtrlPagesIfNeed(isBegin);
        if (commands != null) {
            for (int i : commands) {
                this.mPerfLockRscList.add(Integer.valueOf(i));
            }
        }
        int size = this.mPerfLockRscList.size();
        int[] perf_lock_rsc = new int[size];
        boolean hasCMD = false;
        for (int i2 = 0; i2 < size; i2++) {
            perf_lock_rsc[i2] = this.mPerfLockRscList.get(i2).intValue();
            if (perf_lock_rsc[i2] != 0) {
                hasCMD = true;
            }
        }
        int i3 = Config.getBoostFwkVersion();
        if (i3 <= 2) {
            controlFpsgoInternal(perf_lock_rsc, log);
        } else if (hasCMD) {
            controlFpsgoInternal(perf_lock_rsc, log);
        }
        boolean scrollStateUpdated = ScrollState.setScrolling(isBegin, log);
        if (scrollStateUpdated) {
            notifyHWUIScrollingType(isBegin);
        }
        this.mPerfLockRscList.clear();
    }

    private void notifyHWUIScrollingType(boolean z) {
        if (Config.getBoostFwkVersion() <= 3 || this.mActivityInfo == null || this.mActivityInfo.isPage(128)) {
            return;
        }
        if (this.mPowerHalWrap == null) {
            this.mPowerHalWrap = PowerHalWrapper.getInstance();
        }
        if (this.mActivityInfo.isPage(1) && !ScrollState.isStatus(32) && getRenderThreadTid() > 0) {
            if (LogUtil.DEBUG) {
                LogUtil.traceBeginAndMLogd("ScrollPolicy", " HWUI for render" + getRenderThreadTid() + " " + z);
            }
            this.mPowerHalWrap.mtkSetSbePolicy("RenderThread", "", 0, Process.myPid(), (ScrollState.isScrollingWhenInput() ? 2048 : 4096) | 512, z ? 1 : 0);
            LogUtil.traceEnd();
        }
    }

    private void fpsgoCtrlPagesIfNeed(boolean z) {
        List<RenderInfo> rendersByPageType;
        int[] iArr;
        if (Config.enableScrollFloor) {
            return;
        }
        if (this.mPowerHalWrap == null) {
            this.mPowerHalWrap = PowerHalWrapper.getInstance();
        }
        if (Config.getBoostFwkVersion() >= 4) {
            if (this.mActivityInfo.isPage(4)) {
                if (LogUtil.DEBUG) {
                    LogUtil.traceBeginAndMLogd("ScrollPolicy", " PAGE_TYPE_WEBVIEW for renderCrGpuMain Chrome_InProcGp " + z);
                }
                List<RenderInfo> rendersByPageType2 = this.mActivityInfo.getRendersByPageType(4);
                if (rendersByPageType2 != null && rendersByPageType2.size() > 0) {
                    for (RenderInfo renderInfo : rendersByPageType2) {
                        if (LogUtil.DEBUG) {
                            LogUtil.traceAndMLogd("ScrollPolicy", " try ctrl render->" + renderInfo);
                        }
                        this.mPowerHalWrap.mtkSetSbePolicy(renderInfo.getRenderName(), "", 0, renderInfo.getRenderPid(), 311, z ? 1 : 0);
                    }
                }
                this.mPowerHalWrap.mtkSetSbePolicy(TasksUtil.WEB_RENDER_NAME, "", 0, Process.myPid(), 311, z ? 1 : 0);
                LogUtil.traceEnd();
            }
        } else if (this.mActivityInfo.isPage(4)) {
            if (LogUtil.DEBUG) {
                LogUtil.traceBeginAndMLogd("ScrollPolicy", " PAGE_TYPE_WEBVIEW for renderCrGpuMain Chrome_InProcGp" + mWebviewRenderPid + " " + z);
            }
            if (getWebViewRenderPid() > 0) {
                this.mPowerHalWrap.mtkSetSbePolicy(TasksUtil.BLINK_WEBVIEW_RENDER_NAME, "", 0, mWebviewRenderPid, 311, z ? 1 : 0);
            }
            this.mPowerHalWrap.mtkSetSbePolicy(TasksUtil.WEB_RENDER_NAME, "", 0, Process.myPid(), 311, z ? 1 : 0);
            LogUtil.traceEnd();
        }
        if (this.mActivityInfo.isPage(8)) {
            List<RenderInfo> rendersByPageType3 = this.mActivityInfo.getRendersByPageType(8);
            if (LogUtil.DEBUG) {
                LogUtil.traceBeginAndMLogd("ScrollPolicy", " PAGE_TYPE_FLUTTER " + Process.myPid() + " " + z);
            }
            for (int i = 0; i < TasksUtil.FLUTTER_RENDER_TASK.length; i++) {
                this.mPowerHalWrap.mtkSetSbePolicy(TasksUtil.FLUTTER_RENDER_TASK[i], TasksUtil.FLUTTER_TASKS, 1, Process.myPid(), 311, z ? 1 : 0);
            }
            if (rendersByPageType3 != null && rendersByPageType3.size() > 0) {
                for (RenderInfo renderInfo2 : rendersByPageType3) {
                    if (LogUtil.DEBUG) {
                        LogUtil.traceAndMLogd("ScrollPolicy", " try ctrl render->" + renderInfo2);
                    }
                    this.mPowerHalWrap.mtkSetSbePolicy(renderInfo2.getRenderName(), renderInfo2.getKnownDepNameStr(), renderInfo2.getKnownDepSize(), Process.myPid(), 311, z ? 1 : 0);
                }
            }
            LogUtil.traceEnd();
        }
        if (this.mActivityInfo.isPage(256) && this.mActivityInfo.mGLTaskName != null) {
            if (LogUtil.DEBUG) {
                LogUtil.traceBeginAndMLogd("ScrollPolicy", " PAGE_TYPE_SPECIAL_DESIGN_MAP " + this.mActivityInfo.mGLTaskName + " " + z);
            }
            this.mPowerHalWrap.mtkSetSbePolicy(this.mActivityInfo.mGLTaskName, "", 0, Process.myPid(), 53, z ? 1 : 0);
            if (this.mActivityInfo.mGLTaskName.contains(TasksUtil.GL_MAP_TASKS[0])) {
                List<RenderInfo> rendersByPageType4 = this.mActivityInfo.getRendersByPageType(256);
                int i2 = 0;
                if (rendersByPageType4 != null && rendersByPageType4.size() > 0 && rendersByPageType4.get(0).getKnownDepSize() > 0) {
                    i2 = rendersByPageType4.get(0).getKnownDepTidList().get(0).intValue();
                }
                if (i2 > 0) {
                    if (LogUtil.DEBUG && rendersByPageType4 != null && rendersByPageType4.size() > 0) {
                        LogUtil.traceAndMLogd("ScrollPolicy", " try ctrl render->" + rendersByPageType4.get(0));
                    }
                    if (z) {
                        iArr = new int[]{PERF_RES_SCHED_SBB_TASK_SET, i2, PERF_RES_SCHED_SBB_ACTIVE_RATIO, 70};
                    } else {
                        iArr = new int[]{PERF_RES_SCHED_SBB_TASK_UNSET, i2};
                        if (mMapHandle > 0 && this.mPowerHalService != null) {
                            this.mPowerHalService.perfLockRelease(mMapHandle);
                        }
                    }
                    acquirePowerhal(iArr, Config.getVerticalScrollDuration());
                }
            }
            LogUtil.traceEnd();
        }
        if (this.mActivityInfo.isPage(2048) && (rendersByPageType = this.mActivityInfo.getRendersByPageType(2048)) != null && rendersByPageType.size() > 0) {
            for (RenderInfo renderInfo3 : rendersByPageType) {
                if (LogUtil.DEBUG) {
                    LogUtil.traceAndMLogd("ScrollPolicy", " try ctrl render->" + renderInfo3);
                }
                this.mPowerHalWrap.mtkSetSbePolicy(renderInfo3.getRenderName(), renderInfo3.getKnownDepNameStr(), renderInfo3.getKnownDepSize(), Process.myPid(), 311, z ? 1 : 0);
            }
        }
    }

    private void fpsgoReleaseCtrlPages(int pageType) {
        switch (pageType) {
            case 4:
                if (LogUtil.DEBUG) {
                    LogUtil.traceBeginAndMLogd("ScrollPolicy", " fpsgoReleaseCtrlPages - PAGE_TYPE_WEBVIEW");
                }
                List<RenderInfo> webviewRenders = this.mActivityInfo.getRendersByPageType(4);
                if (webviewRenders != null && webviewRenders.size() > 0) {
                    for (RenderInfo render : webviewRenders) {
                        this.mPowerHalWrap.mtkSetSbePolicy(render.getRenderName(), "", 0, render.getRenderPid(), 311, 0);
                    }
                }
                this.mPowerHalWrap.mtkSetSbePolicy(TasksUtil.WEB_RENDER_NAME, "", 0, Process.myPid(), 311, 0);
                this.mIsWebViewRunningControl = false;
                LogUtil.traceEnd();
                return;
            case 8:
                if (this.mActivityInfo != null) {
                    List<RenderInfo> renders = this.mActivityInfo.getRendersByPageType(8);
                    if (LogUtil.DEBUG) {
                        LogUtil.traceBeginAndMLogd("ScrollPolicy", "fpsgoReleaseCtrlPages-PAGE_TYPE_FLUTTER");
                    }
                    for (int i = 0; i < TasksUtil.FLUTTER_RENDER_TASK.length; i++) {
                        this.mPowerHalWrap.mtkSetSbePolicy(TasksUtil.FLUTTER_RENDER_TASK[i], TasksUtil.FLUTTER_TASKS, 1, Process.myPid(), 311, 0);
                    }
                    if (renders != null && renders.size() > 0) {
                        for (RenderInfo render2 : renders) {
                            this.mPowerHalWrap.mtkSetSbePolicy(render2.getRenderName(), render2.getKnownDepNameStr(), render2.getKnownDepSize(), Process.myPid(), 311, 0);
                        }
                    }
                    this.mIsFlutterRunningControl = false;
                    LogUtil.traceEnd();
                    return;
                }
                return;
            default:
                return;
        }
    }

    private void controlFpsgoInternal(int[] perf_lock_rsc, String logStr) {
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd("ScrollPolicy", logStr + " control Fpsgo " + commands2String(perf_lock_rsc));
        }
        if (this.mActivityInfo.isSpecialPageDesign() || (this.mActivityInfo.isAOSPPageDesign() && Config.isDisableFrameDecision())) {
            perfLockAcquire(perf_lock_rsc);
        }
        LogUtil.traceEnd();
    }

    private String commands2String(int[] commands) {
        if (commands == null || commands.length == 0 || !LogUtil.DEBUG) {
            return "";
        }
        String cStr = "";
        int l = commands.length;
        for (int i = 0; i < l; i++) {
            switch (commands[i]) {
                case PERF_RES_FPS_FSTB_TARGET_FPS_PID /* 33554944 */:
                    cStr = cStr + " PERF_RES_FPS_FSTB_TARGET_FPS_PID ";
                    break;
                case PERF_RES_FPS_FPSGO_CTL /* 33555200 */:
                    cStr = cStr + " PERF_RES_FPS_FPSGO_CTL ";
                    break;
                case PERF_RES_FPS_FPSGO_NOCTL /* 33555456 */:
                    cStr = cStr + " PERF_RES_FPS_FPSGO_NOCTL ";
                    break;
                case PERF_RES_FPS_FBT_RESCUE_ENABLE_PID /* 33555968 */:
                    cStr = cStr + " PERF_RES_FPS_FBT_RESCUE_ENABLE_PID ";
                    break;
                default:
                    cStr = cStr + String.valueOf(commands[i]) + " ";
                    break;
            }
        }
        return cStr;
    }

    public void releaseTargetFPS(boolean release) {
        if (this.mDisableScrollPolicy) {
            LogUtil.traceAndMLogd("ScrollPolicy", "releaseTargetFPS scroll policy has been disable");
            return;
        }
        int renderThreadTid = getRenderThreadTid();
        if (renderThreadTid == -1) {
            LogUtil.mLogw("ScrollPolicy", "cannot found render thread");
        } else if (release) {
            this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(1, null));
        } else {
            this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(2, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delayReleaseTargetFPSInternal() {
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd("ScrollPolicy", "delay release Target FPS");
        }
        int renderThreadTid = getRenderThreadTid();
        int[] perf_lock_rsc = new int[2];
        if (Config.isDisableFrameDecision()) {
            perf_lock_rsc[0] = PERF_RES_FPS_FSTB_TARGET_FPS_PID;
            perf_lock_rsc[1] = -renderThreadTid;
        } else {
            perf_lock_rsc[1] = 0;
            perf_lock_rsc[0] = 0;
        }
        releaseFPSGOControl(false, 2, perf_lock_rsc);
        LogUtil.traceEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseTargetFPSInternel(boolean isBegin) {
        int renderThreadTid = getRenderThreadTid();
        int[] perf_lock_rsc = new int[2];
        if (Config.isDisableFrameDecision()) {
            perf_lock_rsc[0] = PERF_RES_FPS_FSTB_TARGET_FPS_PID;
            perf_lock_rsc[1] = isBegin ? renderThreadTid : -renderThreadTid;
        } else {
            perf_lock_rsc[1] = 0;
            perf_lock_rsc[0] = 0;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd("ScrollPolicy", "release Target FPS" + (isBegin ? MtkPatterns.KEY_URLDATA_START : "stop"));
        }
        this.mWorkerHandler.removeMessages(12);
        this.mWorkerHandler.removeMessages(14);
        if (Config.dealyReleaseFPSGO && !isBegin && this.mCurrentScrollStep == 0 && this.mScollingPolicyEnabled) {
            LogUtil.trace("ignore release target fps when moving");
            LogUtil.traceEnd();
        } else {
            releaseFPSGOControl(isBegin, 2, perf_lock_rsc);
            LogUtil.traceEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollCommonPolicyCheck() {
        if (this.mLastScrollTimeMS > 0 && Config.getVerticalScrollDuration() > System.currentTimeMillis() - this.mLastScrollTimeMS) {
            enableScrollingCommonCMD(true);
        } else if (this.mCommonPolicyEnabled) {
            enableScrollingCommonCMD(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetScrollPolicyStatus(Context c) {
        resetFlingState(c);
        if (Config.getBoostFwkVersion() > 3 && getRenderThreadTid() > 0 && this.mPowerHalWrap != null) {
            if (LogUtil.DEBUG) {
                LogUtil.traceBeginAndMLogd("ScrollPolicy", " notify fpsgo reset status");
            }
            this.mPowerHalWrap.mtkSetSbePolicy("RenderThread", "", 0, Process.myPid(), 1024, 1);
            LogUtil.traceEnd();
        }
    }

    private int getRenderThreadTid() {
        return this.mActivityInfo.getRenderThreadTid();
    }

    private int getWebViewRenderPid() {
        int tmpTid = this.mActivityInfo.getWebViewRenderPid();
        if (tmpTid > 0) {
            mWebviewRenderPid = tmpTid;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("ScrollPolicy", "getWebViewRenderTid webviewPid= " + mWebviewRenderPid);
        }
        return mWebviewRenderPid;
    }

    private void perfLockAcquire(int[] resList) {
        if (this.mPowerHalService != null) {
            mPowerHandle = this.mPowerHalService.perfLockAcquire(mPowerHandle, Config.getVerticalScrollDuration(), resList);
            this.mPowerHalService.perfLockRelease(mPowerHandle);
        }
    }

    private void powerHintUxScrollPolicy(int cmd, int duration) {
        if (Config.enableScrollFloor) {
            this.mPowerHalService.mtkPowerHint(cmd, duration);
        }
    }

    private void uBoostAcquire() {
        if (Config.getBoostFwkVersion() == 1 && this.mPowerHalService != null && !this.uboostEnable) {
            this.uboostEnable = true;
            int[] perf_lock_rsc = {PERF_RES_FPS_FPSGO_UBOOST, 1};
            mBoostHandle = this.mPowerHalService.perfLockAcquire(mBoostHandle, Config.getVerticalScrollDuration(), perf_lock_rsc);
        }
    }

    private void uBoostRelease() {
        if (Config.getBoostFwkVersion() == 1 && this.mPowerHalService != null && this.uboostEnable) {
            this.uboostEnable = false;
            this.mPowerHalService.perfLockRelease(mBoostHandle);
        }
    }

    private void delayDisableTouchBoost() {
        if (this.mWorkerHandler != null) {
            long disableTouchDelayTime = (1000.0f / ScrollState.getRefreshRate()) * Config.getDisableTouchDelay();
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd("ScrollPolicy", "delayDisableTouchBoost: " + disableTouchDelayTime);
            }
            this.mWorkerHandler.sendEmptyMessageDelayed(19, disableTouchDelayTime);
        }
    }

    private void acquirePowerhal(int[] perf_lock_rsc, int duration) {
        if (this.mPowerHalService != null) {
            mMapHandle = this.mPowerHalService.perfLockAcquire(mMapHandle, duration, perf_lock_rsc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disableTouchBoost() {
        if (Config.isInterruptTouchBoost() == 0) {
            return;
        }
        int[] perf_lock_rsc = {PERF_RES_POWERHAL_TOUCH_BOOST_ENABLE, 0};
        perfLockAcquire(perf_lock_rsc);
        if (Config.getBoostFwkVersion() >= 3 && this.mPowerHalService != null) {
            this.mPowerHalService.mtkPowerHint(MTKPOWER_HINT_UX_TOUCH_MOVE, 0);
        }
    }

    private void enableScrollingCommonCMD(boolean enable) {
        if (!ENABLE_SCROLL_COMMON_POLICY || Config.getScollPolicyType() == 2) {
            return;
        }
        this.mCommonPolicyEnabled = enable;
        this.mWorkerHandler.removeMessages(13);
        if (enable) {
            if (Config.getBoostFwkVersion() >= 4) {
                mLastScrollCommonCMD = getScrollCommonCMD();
            }
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd("ScrollPolicy", "Enable MTKPOWER_HINT_UX_SCROLLING_COMMON cmd=" + mLastScrollCommonCMD);
            }
            this.mPowerHalService.mtkPowerHint(mLastScrollCommonCMD, Config.getVerticalScrollDuration());
            if (this.mActivityInfo.isSpecialPageDesign() || !this.mIsRealAOSPPage || Config.checkCommonPolicyForALL) {
                this.mWorkerHandler.sendEmptyMessageDelayed(13, Config.getVerticalScrollDuration() + mCheckCommonPolicyTime);
                return;
            }
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("ScrollPolicy", "Disable MTKPOWER_HINT_UX_SCROLLING_COMMON cmd=" + mLastScrollCommonCMD);
        }
        this.mPowerHalService.mtkPowerHint(mLastScrollCommonCMD, 0);
    }

    private int getScrollCommonCMD() {
        int mode;
        int cmd = MTKPOWER_HINT_UX_SCROLLING_COMMON;
        if (this.mActivityInfo == null) {
            return cmd;
        }
        if (this.mActivityInfo.isAOSPPageDesign()) {
            mode = Config.getScrollCommonHwuiMode();
        } else {
            mode = Config.getScrollCommonNonHwuiMode();
        }
        float refreshRate = ScrollState.getRefreshRate();
        if (refreshRate < 61.0f && (mode & 1) != 0) {
            cmd = MTKPOWER_HINT_UX_SCROLLING_COMMON_MASK;
        } else if (refreshRate >= 61.0f && refreshRate < 91.0f && (mode & 2) != 0) {
            cmd = MTKPOWER_HINT_UX_SCROLLING_COMMON_MASK;
        } else if (refreshRate >= 91.0f && (mode & 4) != 0) {
            cmd = MTKPOWER_HINT_UX_SCROLLING_COMMON_MASK;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("ScrollPolicy", "final scroll cmd=" + cmd + " refreshRate=" + refreshRate + " mode=" + mode);
        }
        return cmd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTouchMoveBoostIfNeeded() {
        if (this.mPowerHalService != null) {
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd("ScrollPolicy", "Touch Move Boost : 90");
            }
            this.mPowerHalService.mtkPowerHint(MTKPOWER_HINT_UX_TOUCH_MOVE, 90);
        }
    }
}
