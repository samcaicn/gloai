package com.mediatek.boostfwk.policy.scroll;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Slog;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.info.ScrollState;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.powerhalmgr.PowerHalMgr;
import com.mediatek.powerhalmgr.PowerHalMgrFactory;
import com.mediatek.util.MtkPatterns;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class ScrollPolicyFlip {
    private static final int PERF_RES_FPS_FPSGO_CTL = 33555200;
    private static final int PERF_RES_FPS_FPSGO_NOCTL = 33555456;
    private static final int PERF_RES_FPS_FPSGO_UBOOST = 33851136;
    private static final int PERF_RES_FPS_FSTB_TARGET_FPS_PID = 33554944;
    private static final String TAG = "ScrollPolicyFlip";
    public static final int sFINGER_MOVE = 0;
    public static final int sFINGER_UP = 1;
    public static final int sFLING = 2;
    private static final String sTHREAD_NAME = "ScrollPolicyFlip";
    private static ScrollPolicyFlip sInstance = null;
    private static Object lock = new Object();
    private static PowerHalMgr mPowerHalService = PowerHalMgrFactory.getInstance().makePowerHalMgr();
    private static int mPowerHandle = 0;
    private static int mBoostHandle = 0;
    private static int mReleaseFPSDuration = Config.sSCROLLING_HINT_DURATION;
    private static int NON_RENDER_THREAD_TID = -1;
    private static int mRenderThreadTid = NON_RENDER_THREAD_TID;
    private static int MTKPOWER_HINT_UX_SCROLLING = 43;
    private static int MTKPOWER_HINT_UX_MOVE_SCROLLING = 45;
    private static long mCheckFPSTime = 100;
    private static boolean isCorrectFPS = false;
    private static int mPolicyExeCount = 0;
    private static int mFlingPolicyExeCount = 0;
    private static int mSpecialAppDesign = -1;
    public static boolean useFPSGo = false;
    private HandlerThread mWorkerThread = null;
    private WorkerHandler mWorkerHandler = null;
    private boolean waitingForReleaseFpsgo = false;
    private int waitingForReleaseFpsgoStep = -1;
    private boolean fpsgoUnderCtrlWhenFling = false;
    private boolean uboostEnable = false;

    public static ScrollPolicyFlip getInstance() {
        if (sInstance == null) {
            synchronized (lock) {
                if (sInstance == null) {
                    sInstance = new ScrollPolicyFlip();
                }
            }
        }
        return sInstance;
    }

    public ScrollPolicyFlip() {
        initThread();
    }

    private void initThread() {
        if (this.mWorkerThread != null && this.mWorkerThread.isAlive() && this.mWorkerHandler != null) {
            if (Config.isBoostFwkLogEnable()) {
                Slog.i("ScrollPolicyFlip", "re-init");
                return;
            }
            return;
        }
        this.mWorkerThread = new HandlerThread("ScrollPolicyFlip");
        this.mWorkerThread.start();
        Looper looper = this.mWorkerThread.getLooper();
        if (looper == null) {
            LogUtil.slogd("ScrollPolicyFlip", "Thread looper is null");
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
        public static final int MSG_SBE_FLING_POLICY_BEGIN = 8;
        public static final int MSG_SBE_FLING_POLICY_END = 9;
        public static final int MSG_SBE_FLING_POLICY_FLAG_END = 10;
        public static final int MSG_SBE_POLICY_BEGIN = 5;
        public static final int MSG_SBE_POLICY_END = 6;
        public static final int MSG_SBE_POLICY_FLAG_END = 7;

        WorkerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    ScrollPolicyFlip.this.releaseTargetFPSInternel(true);
                    return;
                case 2:
                    ScrollPolicyFlip.this.releaseTargetFPSInternel(false);
                    return;
                case 3:
                    ScrollPolicyFlip.isCorrectFPS = true;
                    return;
                case 4:
                    ScrollPolicyFlip.this.releaseTargetFPSInternel(false);
                    return;
                case 5:
                    ScrollState.setScrolling(true, "MSG_SBE_POLICY_BEGIN");
                    ScrollPolicyFlip.this.mtkScrollingPolicy(true);
                    return;
                case 6:
                    ScrollPolicyFlip.this.mtkScrollingPolicy(false);
                    return;
                case 7:
                    if (ScrollPolicyFlip.mPolicyExeCount > 0) {
                        ScrollPolicyFlip.mPolicyExeCount = 0;
                        ScrollPolicyFlip.this.releaseFPSGOControl(false, 0);
                        ScrollState.setScrolling(false, "MSG_SBE_POLICY_FLAG_END");
                        return;
                    }
                    return;
                case 8:
                    ScrollState.setScrolling(true, "MSG_SBE_FLING_POLICY_BEGIN");
                    ScrollPolicyFlip.this.mtkScrollingFlingPolicy(true);
                    return;
                case 9:
                    ScrollPolicyFlip.this.mtkScrollingFlingPolicy(false);
                    return;
                case 10:
                    if (ScrollPolicyFlip.mFlingPolicyExeCount > 0) {
                        ScrollPolicyFlip.mFlingPolicyExeCount = 0;
                        ScrollPolicyFlip.this.releaseFPSGOControl(false, 2);
                        ScrollState.setScrolling(false, "MSG_SBE_FLING_POLICY_FLAG_END");
                        return;
                    }
                    return;
                case 11:
                    ScrollPolicyFlip.this.waitingForReleaseFpsgo = false;
                    ScrollPolicyFlip.this.releaseFPSGOControl(false, ScrollPolicyFlip.this.waitingForReleaseFpsgoStep);
                    ScrollPolicyFlip.this.waitingForReleaseFpsgoStep = -1;
                    return;
                default:
                    return;
            }
        }
    }

    public void scrollHint(int step, int specialAppDesign) {
        switch (step) {
            case 0:
                if (mSpecialAppDesign == -1) {
                    mSpecialAppDesign = specialAppDesign;
                }
                if (mPolicyExeCount == 0) {
                    this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(5, null));
                    return;
                }
                return;
            case 1:
                this.mWorkerHandler.removeMessages(5, null);
                this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(6, null));
                return;
            case 2:
                if (mFlingPolicyExeCount == 0) {
                    this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(8, null));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void switchToFPSGo(boolean enableFPSGo) {
        useFPSGo = enableFPSGo;
        if (enableFPSGo) {
            disableMTKScrollingPolicy(false);
        }
    }

    public void disableMTKScrollingPolicy(boolean needCheckBoostNow) {
        if (needCheckBoostNow && mPolicyExeCount == 0) {
            return;
        }
        this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(9, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mtkScrollingPolicy(boolean enable) {
        if (mPowerHalService == null) {
            LogUtil.slogw("ScrollPolicyFlip", "mPowerHalService is null");
            return;
        }
        LogUtil.traceBeginAndLog("ScrollPolicyFlip", "mtkScrollingPolicy " + (enable ? MtkPatterns.KEY_URLDATA_START : "stop"));
        if (enable) {
            if (mPolicyExeCount == 0) {
                if (mFlingPolicyExeCount != 0) {
                    this.mWorkerHandler.removeMessages(10, null);
                    mPowerHalService.mtkPowerHint(MTKPOWER_HINT_UX_SCROLLING, 0);
                    mFlingPolicyExeCount = 0;
                }
                if (mSpecialAppDesign != -1 && mSpecialAppDesign != 0) {
                    mPowerHalService.mtkPowerHint(MTKPOWER_HINT_UX_MOVE_SCROLLING, mReleaseFPSDuration);
                }
                releaseFPSGOControl(true, 0);
                mPolicyExeCount++;
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(7, null), mReleaseFPSDuration - mCheckFPSTime);
            }
        } else {
            mPolicyExeCount = 0;
            this.mWorkerHandler.removeMessages(7, null);
            mPowerHalService.mtkPowerHint(MTKPOWER_HINT_UX_MOVE_SCROLLING, 0);
            delayControlFpsgo(0, true);
        }
        LogUtil.traceEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mtkScrollingFlingPolicy(boolean enable) {
        if (mPowerHalService == null) {
            LogUtil.slogw("ScrollPolicyFlip", "mPowerHalService is null");
            return;
        }
        LogUtil.traceBeginAndLog("ScrollPolicyFlip", "mtkScrollingFlingPolicy " + (enable ? MtkPatterns.KEY_URLDATA_START : "stop"));
        if (enable) {
            if (mFlingPolicyExeCount == 0) {
                mPowerHalService.mtkPowerHint(MTKPOWER_HINT_UX_SCROLLING, mReleaseFPSDuration);
                releaseFPSGOControl(true, 2);
                mFlingPolicyExeCount++;
                this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(10, null), mReleaseFPSDuration - mCheckFPSTime);
            }
        } else {
            mFlingPolicyExeCount = 0;
            this.mWorkerHandler.removeMessages(10, null);
            mPowerHalService.mtkPowerHint(MTKPOWER_HINT_UX_SCROLLING, 0);
            delayControlFpsgo(2, true);
        }
        LogUtil.traceEnd();
    }

    private void delayControlFpsgo(int step, boolean enable) {
        if (!enable) {
            this.mWorkerHandler.removeMessages(11, null);
            this.waitingForReleaseFpsgoStep = -1;
        } else if (!this.waitingForReleaseFpsgo) {
            this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(11, null), 30L);
            this.waitingForReleaseFpsgoStep = step;
        }
        this.waitingForReleaseFpsgo = enable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseFPSGOControl(boolean isBegin, int step) {
        releaseFPSGOControl(isBegin, step, null);
    }

    private void releaseFPSGOControl(boolean isBegin, int step, int[] commands) {
        int renderThreadTid = getRenderThreadTid();
        int[] perf_lock_rsc = (commands == null || commands.length <= 2) ? new int[4] : commands;
        if (isBegin) {
            delayControlFpsgo(2, false);
            perf_lock_rsc[0] = PERF_RES_FPS_FPSGO_CTL;
            perf_lock_rsc[1] = renderThreadTid;
            if (step == 2) {
                if (!this.fpsgoUnderCtrlWhenFling) {
                    perf_lock_rsc[2] = PERF_RES_FPS_FPSGO_NOCTL;
                    perf_lock_rsc[3] = -renderThreadTid;
                } else {
                    perf_lock_rsc[1] = 0;
                    perf_lock_rsc[0] = 0;
                }
                this.fpsgoUnderCtrlWhenFling = true;
                uBoostAcquire();
            }
            controlFpsgoInternal(perf_lock_rsc, "start " + step);
            return;
        }
        perf_lock_rsc[0] = PERF_RES_FPS_FPSGO_CTL;
        perf_lock_rsc[1] = -renderThreadTid;
        if (step == 2) {
            perf_lock_rsc[2] = PERF_RES_FPS_FPSGO_NOCTL;
            perf_lock_rsc[3] = renderThreadTid;
            this.fpsgoUnderCtrlWhenFling = false;
            uBoostRelease();
        }
        controlFpsgoInternal(perf_lock_rsc, "end " + step);
        mSpecialAppDesign = -1;
    }

    private void controlFpsgoInternal(int[] perf_lock_rsc, String logStr) {
        LogUtil.traceBeginAndLog("ScrollPolicyFlip", logStr + " control Fpsgo " + commands2String(perf_lock_rsc));
        perfLockAcquire(perf_lock_rsc);
        LogUtil.traceEnd();
    }

    private String commands2String(int[] commands) {
        if (commands == null || commands.length == 0) {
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
                default:
                    cStr = cStr + String.valueOf(commands[i]);
                    break;
            }
        }
        return cStr;
    }

    public void releaseTargetFPS(boolean release) {
        int renderThreadTid = getRenderThreadTid();
        if (renderThreadTid == NON_RENDER_THREAD_TID) {
            LogUtil.slogw("ScrollPolicyFlip", "cannot found render thread");
            return;
        }
        if (release) {
            isCorrectFPS = false;
            this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(1, null));
            this.mWorkerHandler.removeMessages(4, null);
            this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(3, null), mCheckFPSTime);
            return;
        }
        if (isCorrectFPS) {
            this.mWorkerHandler.sendMessage(this.mWorkerHandler.obtainMessage(2, null));
        } else {
            this.mWorkerHandler.sendMessageDelayed(this.mWorkerHandler.obtainMessage(4, null), mReleaseFPSDuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseTargetFPSInternel(boolean isBegin) {
        ScrollState.setScrolling(isBegin, "release Target FPS");
        int renderThreadTid = getRenderThreadTid();
        int[] perf_lock_rsc = new int[6];
        perf_lock_rsc[4] = PERF_RES_FPS_FSTB_TARGET_FPS_PID;
        perf_lock_rsc[5] = isBegin ? renderThreadTid : -renderThreadTid;
        LogUtil.traceBeginAndLog("ScrollPolicyFlip", "release Target FPS" + (isBegin ? MtkPatterns.KEY_URLDATA_START : "stop"));
        releaseFPSGOControl(isBegin, 2, perf_lock_rsc);
        LogUtil.traceEnd();
    }

    private int getRenderThreadTid() {
        if (mRenderThreadTid == NON_RENDER_THREAD_TID) {
            mRenderThreadTid = ActivityInfo.getInstance().getRenderThreadTid();
        }
        return mRenderThreadTid;
    }

    private void perfLockAcquire(int[] resList) {
        if (mPowerHalService != null) {
            mPowerHandle = mPowerHalService.perfLockAcquire(mPowerHandle, mReleaseFPSDuration, resList);
            mPowerHalService.perfLockRelease(mPowerHandle);
        }
    }

    private void uBoostAcquire() {
        if (mPowerHalService != null && !this.uboostEnable) {
            this.uboostEnable = true;
            int[] perf_lock_rsc = {PERF_RES_FPS_FPSGO_UBOOST, 1};
            mBoostHandle = mPowerHalService.perfLockAcquire(mBoostHandle, mReleaseFPSDuration, perf_lock_rsc);
        }
    }

    private void uBoostRelease() {
        if (mPowerHalService != null && this.uboostEnable) {
            this.uboostEnable = false;
            mPowerHalService.perfLockRelease(mBoostHandle);
        }
    }
}
