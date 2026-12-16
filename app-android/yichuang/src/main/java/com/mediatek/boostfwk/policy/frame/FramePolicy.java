package com.mediatek.boostfwk.policy.frame;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Trace;
import android.util.Slog;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.info.ScrollState;
import com.mediatek.boostfwk.policy.frame.BaseFramePolicy;
import com.mediatek.boostfwk.policy.scroll.ScrollPolicy;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.powerhalmgr.PowerHalMgr;
import com.mediatek.powerhalmgr.PowerHalMgrFactory;
import com.mediatek.powerhalwrapper.PowerHalWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class FramePolicy extends BaseFramePolicy {
    private static final double CHECK_POINT = 0.5d;
    private static final int FRAME_STEP_BASIC = -1000;
    private static final int NON_FRAME_STEP = -1000;
    private static final int NON_RENDER_THREAD_TID = -1;
    private static final double NO_DRAW_FRAME_VSYNC_RATIO = 0.1d;
    private static final int PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE = 33802752;
    private static final int PERF_RES_FPS_FPSGO_STOP_BOOST = 33571328;
    private static final int RECEIVE_VSYNC_TO_INPUT = -999;
    private static final long RECUME_FRAME_ID = -10000;
    private static final String sTHREAD_NAME = "FramePolicy";
    private PowerHalMgr mPowerHalService;
    private PowerHalWrapper mPowerHalWrap;
    private static FramePolicy sInstance = null;
    private static Object sLock = new Object();
    private static float mFrameIntervalTime = 0.0f;
    private static float mLimitVsyncTime = 0.0f;
    private static float mRefreshrate = 0.0f;
    private static int mFrameStep = BaseFramePolicy.WorkerHandler.MSG_INIT_CORE_SERVICE;
    private static boolean isNoDraw = true;
    private static boolean mIsDoframeCheck = false;
    private static boolean mAnimAcquiredLock = false;
    private static boolean mTranversalAcquiredLock = false;
    private static boolean isTranversalDraw = false;
    private static boolean isAnimationStepEnd = false;
    private static boolean isBoosting = false;
    private HandlerThread mWorkerThread = null;
    private WorkerHandler mWorkerHandler = null;
    private final int SBE_RESUCE_MODE_END = 0;
    private final int SBE_RESUCE_MODE_START = 1;
    private final int SBE_RESUCE_MODE_TO_QUEUE_END = 2;
    private int curFrameRescueMode = 2;
    private long mFrameId = -1;
    private int mRenderThreadTid = -1;
    private int mPowerHandle = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public class WorkerHandler extends Handler {
        public static final int MSG_FRAME_BEGIN = 1;
        public static final int MSG_FRAME_END = 2;
        public static final int MSG_NO_DRAW = 4;
        public static final int MSG_STEP_CHECK = 3;

        WorkerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                default:
                    return;
                case 2:
                    FramePolicy.this.onFrameEndInternal(((Long) msg.obj).longValue());
                    return;
                case 3:
                    FramePolicy.this.doFrameStepHintInternel(FramePolicy.mFrameStep);
                    return;
                case 4:
                    FramePolicy.this.frameDraw(false);
                    return;
            }
        }
    }

    public static FramePolicy getInstance() {
        if (sInstance == null) {
            synchronized (sLock) {
                if (sInstance == null) {
                    sInstance = new FramePolicy();
                }
            }
        }
        return sInstance;
    }

    public FramePolicy() {
        this.mPowerHalService = null;
        this.mPowerHalWrap = null;
        initThread();
        this.mPowerHalService = PowerHalMgrFactory.getInstance().makePowerHalMgr();
        this.mPowerHalWrap = PowerHalWrapper.getInstance();
    }

    private void initThread() {
        if (this.mWorkerThread != null && this.mWorkerThread.isAlive() && this.mWorkerHandler != null) {
            if (Config.isBoostFwkLogEnable()) {
                Slog.i(sTHREAD_NAME, "re-init");
                return;
            }
            return;
        }
        this.mWorkerThread = new HandlerThread(sTHREAD_NAME, -4);
        this.mWorkerThread.start();
        Looper looper = this.mWorkerThread.getLooper();
        if (looper == null) {
            if (Config.isBoostFwkLogEnable()) {
                Slog.i(sTHREAD_NAME, "Thread looper is null");
                return;
            }
            return;
        }
        this.mWorkerHandler = new WorkerHandler(looper);
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public boolean initLimitTime(float frameIntervalTime) {
        if (frameIntervalTime > 0.0f && (frameIntervalTime != mFrameIntervalTime || mCheckPointUpdate)) {
            mFrameIntervalTime = frameIntervalTime;
            mLimitVsyncTime = (float) ((this.mCheckPoint * frameIntervalTime) - CHECK_POINT);
        }
        return mListenFrameHint && mFrameIntervalTime != 0.0f;
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public void doFrameHint(boolean isBegin, long frameId, long vsyncWakeUpTime) {
        if (!this.mCoreServiceReady) {
            return;
        }
        if (Config.isBoostFwkLogEnable()) {
            Slog.d(sTHREAD_NAME, "vsync is begin=" + isBegin + " frameId=" + frameId);
        }
        mIsDoframeCheck = isBegin;
        if (isBegin) {
            onFrameBegin(frameId);
            return;
        }
        if (!isNoDraw && isTranversalDraw) {
            this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(4, null), (long) drawFrameDelayTime());
        }
        resetFrameState();
        if (mDisableFrameRescue) {
            mListenFrameHint = false;
        }
    }

    @Override // com.mediatek.boostfwk.policy.frame.BaseFramePolicy
    public void doFrameStepHint(boolean isBegin, int step) {
        if (isBegin) {
            setFrameStep(step);
            if (step == 3) {
                mTranversalAcquiredLock = true;
                this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(3, null));
                return;
            }
            return;
        }
        if (step == 1) {
            isAnimationStepEnd = true;
        }
    }

    private void onFrameBegin(long frameId) {
        this.mFrameId = frameId;
        setFrameStep(RECEIVE_VSYNC_TO_INPUT);
        if (mLimitVsyncTime != 0.0f) {
            this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(3), mLimitVsyncTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFrameEndInternal(long frameId) {
        if (Config.isBoostFwkLogEnable()) {
            Trace.traceBegin(8L, "onFrameEnd frameId=" + frameId);
        }
        this.curFrameRescueMode = 0;
        powerHintForRender(PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE, "frame end");
        if (Config.isBoostFwkLogEnable()) {
            Trace.traceEnd(8L);
        }
    }

    private void resetFrameState() {
        this.mWorkerHandler.removeMessages(3, null);
        if (isBoosting) {
            isBoosting = false;
            this.mWorkerHandler.sendMessageAtFrontOfQueue(this.mWorkerHandler.obtainMessage(2, Long.valueOf(this.mFrameId)));
        }
        mAnimAcquiredLock = false;
        mTranversalAcquiredLock = false;
        isTranversalDraw = false;
        isAnimationStepEnd = false;
        mFrameStep = BaseFramePolicy.WorkerHandler.MSG_INIT_CORE_SERVICE;
        this.mFrameId = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doFrameStepHintInternel(int step) {
        if (!mIsDoframeCheck && step == -1000) {
            return;
        }
        switch (step) {
            case RECEIVE_VSYNC_TO_INPUT /* -999 */:
            case 0:
            case 1:
                if (!isAnimationStepEnd) {
                    isBoosting = true;
                    this.curFrameRescueMode = 1;
                    powerHintForRender(PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE, "animation end, curStep=" + step);
                }
                if (!mAnimAcquiredLock && step != RECEIVE_VSYNC_TO_INPUT) {
                    if (Config.isBoostFwkLogEnable()) {
                        Slog.d(sTHREAD_NAME, "input/anim hint drop, enable rescue!");
                    }
                    frameDraw(true);
                    mAnimAcquiredLock = true;
                    return;
                }
                break;
            case 3:
                break;
            default:
                return;
        }
        if (mTranversalAcquiredLock && !mAnimAcquiredLock) {
            if (Config.isBoostFwkLogEnable()) {
                Slog.d(sTHREAD_NAME, "traversal step, enable rescue!");
            }
            frameDraw(true);
            mTranversalAcquiredLock = false;
            mAnimAcquiredLock = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void frameDraw(boolean isDraw) {
        if (isDraw && this.mFrameId == -1) {
            if (Config.isBoostFwkLogEnable()) {
                Slog.d(sTHREAD_NAME, "frame clear when rescue. mFrameId = " + this.mFrameId);
            }
        } else {
            if (isDraw) {
                if (isNoDraw && LogUtil.DEBUG) {
                    LogUtil.trace("Draw, notify FPSGO draw" + this.mFrameId);
                }
                this.mWorkerHandler.removeMessages(4, null);
                isNoDraw = false;
                isTranversalDraw = true;
                return;
            }
            powerHintForRender(PERF_RES_FPS_FPSGO_STOP_BOOST, "STOP: No draw");
            isNoDraw = true;
        }
    }

    private int getRescueStrength(float refreshRate) {
        if (refreshRate <= 65.0f) {
            return 20;
        }
        if (refreshRate >= 95.0f) {
            return 40;
        }
        return 30;
    }

    private void powerHintForRender(int cmd, String tagMsg) {
        int renderThreadTid = getRenderThreadTid();
        if (LogUtil.DEBUG) {
            Trace.traceBegin(8L, "hint for [" + tagMsg + "] render id = " + renderThreadTid);
            Slog.d(sTHREAD_NAME, "hint for [" + tagMsg + "] renderId= " + renderThreadTid + " frameId=" + this.mFrameId);
        }
        switch (cmd) {
            case PERF_RES_FPS_FPSGO_STOP_BOOST /* 33571328 */:
                int[] perf_lock_rsc = {cmd, renderThreadTid};
                perfLockAcquire(perf_lock_rsc);
                ScrollPolicy.getInstance().disableMTKScrollingPolicy(true);
                break;
            case PERF_RES_FPS_FBT_RESCUE_SBE_RESCUE /* 33802752 */:
                this.mPowerHalWrap.mtkNotifySbeRescue(renderThreadTid, this.curFrameRescueMode, getRescueStrength(mRefreshrate), RECUME_FRAME_ID);
                break;
            default:
                if (Config.isBoostFwkLogEnable()) {
                    Slog.d(sTHREAD_NAME, "not surpport for cmd = " + cmd);
                    break;
                }
                break;
        }
        if (Config.isBoostFwkLogEnable()) {
            Trace.traceEnd(8L);
        }
    }

    private void setFrameStep(int step) {
        if (step > mFrameStep) {
            mFrameStep = step;
            if (Config.isBoostFwkLogEnable()) {
                Slog.d(sTHREAD_NAME, "set new frame step = " + step + " frameId=" + this.mFrameId);
            }
        }
    }

    private double drawFrameDelayTime() {
        if (mFrameIntervalTime == 0.0f) {
            return -1.0d;
        }
        float refreshRate = ScrollState.getRefreshRate();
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
}
