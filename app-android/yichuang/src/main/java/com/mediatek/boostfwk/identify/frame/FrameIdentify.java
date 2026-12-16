package com.mediatek.boostfwk.identify.frame;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.mediatek.boostfwk.identify.BaseIdentify;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.info.ScrollState;
import com.mediatek.boostfwk.policy.frame.BaseFramePolicy;
import com.mediatek.boostfwk.policy.frame.FrameDecision;
import com.mediatek.boostfwk.policy.frame.FramePolicy;
import com.mediatek.boostfwk.policy.frame.FramePolicyV2;
import com.mediatek.boostfwk.policy.frame.FramePolicyV3;
import com.mediatek.boostfwk.policy.frame.ScrollingFramePrefetcher;
import com.mediatek.boostfwk.scenario.BasicScenario;
import com.mediatek.boostfwk.scenario.frame.FrameScenario;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class FrameIdentify extends BaseIdentify {
    private static final int DEFAULT_HASH = -9999;
    private static final String DEFAULT_PKG_NAME = "default";
    private static final int IMS_HASH = -10000;
    private static final String TAG = "FrameIdentify";
    private static final String THREAD_NAME = "AnimTimer";
    private BaseFramePolicy mFramePolicy;
    private ScrollingFramePrefetcher mScrollingFramePrefetcher;
    private static FrameIdentify sInstance = null;
    private static Object slock = new Object();
    private static boolean mIsOnVsyncCheck = false;
    private static boolean mIsDoFrameBegin = false;
    private static int lastFrameTrackingEnable = 0;
    private static float mRefreshRate = 0.0f;
    private static long mFrameIntervalMs = 0;
    private static long mLimitVsyncTime = 0;
    private static final int BOOST_FWK_VERSION = Config.getBoostFwkVersion();
    private HandlerThread mWorkerThread = null;
    private WorkerHandler mWorkerHandler = null;
    private List<FrameStateListener> mFrameStateListeners = new ArrayList();
    private List<Integer> animatorList = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public interface FrameStateListener {
        void onFrameStateChange(long j, boolean z);
    }

    public static FrameIdentify getInstance() {
        if (sInstance == null) {
            synchronized (slock) {
                if (sInstance == null) {
                    sInstance = new FrameIdentify();
                }
            }
        }
        return sInstance;
    }

    private FrameIdentify() {
        this.mFramePolicy = null;
        this.mScrollingFramePrefetcher = null;
        if (this.mFramePolicy == null) {
            if (BOOST_FWK_VERSION >= 4) {
                this.mFramePolicy = FramePolicyV3.getInstance();
            } else if (BOOST_FWK_VERSION >= 2) {
                this.mFramePolicy = FramePolicyV2.getInstance();
            } else {
                this.mFramePolicy = FramePolicy.getInstance();
            }
        }
        if (this.mScrollingFramePrefetcher == null) {
            this.mScrollingFramePrefetcher = ScrollingFramePrefetcher.getInstance();
        }
        if (BOOST_FWK_VERSION >= 4) {
            initThread();
        }
    }

    @Override // com.mediatek.boostfwk.identify.BaseIdentify
    public boolean dispatchScenario(BasicScenario basicScenario) {
        if (Config.disableFrameIdentify() || basicScenario == null) {
            return false;
        }
        FrameScenario scenario = (FrameScenario) basicScenario;
        int action = scenario.getScenarioAction();
        int status = scenario.getBoostStatus();
        int frameStep = scenario.getFrameStep();
        if (Config.isBoostFwkLogEnable()) {
            LogUtil.mLogd(TAG, "Frame action dispatcher to = " + action + " status = " + status + ", frame step = " + frameStep);
        }
        switch (action) {
            case 0:
                doFrameCheck(status, scenario.getFrameId(), scenario);
                return true;
            case 1:
                doFrameStepCheck(status, frameStep, scenario);
                return true;
            case 2:
                doFrameRequestNextVsync();
                return true;
            case 3:
                updateRenderInfo(scenario);
                return true;
            case 4:
                doScrollingFramePrefetcher(status, scenario);
                return true;
            case 5:
                doScrollingFramePrefetcherPreAnim(scenario);
                return true;
            case 6:
                notifyFramePerformDrawFinish(scenario);
                return true;
            case 7:
                notifyFrameUpdateView(scenario);
                return true;
            case 8:
                enableFrameTrackingAndRescue(scenario);
                return true;
            default:
                LogUtil.mLogw(TAG, "Not found dispatcher frame action.");
                return true;
        }
    }

    private void initThread() {
        if (this.mWorkerThread != null && this.mWorkerThread.isAlive() && this.mWorkerHandler != null) {
            LogUtil.mLogd(TAG, "re-init");
        }
        this.mWorkerThread = new HandlerThread(THREAD_NAME, -10);
        this.mWorkerThread.start();
        Looper looper = this.mWorkerThread.getLooper();
        if (looper == null) {
            LogUtil.mLogd(TAG, "Thread looper is null");
        } else {
            this.mWorkerHandler = new WorkerHandler(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public class WorkerHandler extends Handler {
        private static final int MSG_ANIM_STOP_FRAME_TRACKING = 0;
        private FrameScenario mFrameScenario;

        WorkerHandler(Looper looper) {
            super(looper);
            this.mFrameScenario = new FrameScenario().setBoostStatus(1).setPackageName(FrameIdentify.DEFAULT_PKG_NAME).setObjectHash(FrameIdentify.DEFAULT_HASH);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 0:
                    FrameIdentify.this.enableFrameTrackingAndRescue(this.mFrameScenario);
                    return;
                default:
                    return;
            }
        }
    }

    private void notifyFramePerformDrawFinish(FrameScenario scenario) {
        if (BOOST_FWK_VERSION > 2) {
            FrameDecision.getInstance().perfromDraw();
        }
    }

    private void notifyFrameUpdateView(FrameScenario scenario) {
        if (BOOST_FWK_VERSION > 3) {
            FrameDecision.getInstance().onFrameStatus(scenario);
            this.mFramePolicy.doFrameStepHint(true, scenario.getScenarioAction());
        }
    }

    private void updateRenderInfo(FrameScenario scenario) {
        int renderThreadTid = scenario.getRenderThreadTid();
        if (renderThreadTid > 0) {
            ActivityInfo.getInstance().setRenderThreadTid(renderThreadTid);
            if (BOOST_FWK_VERSION > 2) {
                checkStartFrameTracking(scenario.getPackageName());
            }
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd(TAG, "init renderThreadTid=" + renderThreadTid);
        }
        ActivityInfo.getInstance().setThreadedRenderer(scenario.getThreadedRendererAndClear());
        ActivityInfo.getInstance().setBufferQueue(scenario.getViewBufferQueueAndClear());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableFrameTrackingAndRescue(FrameScenario scenario) {
        String pkgName;
        if (Config.getBoostFwkVersion() < 4 || (pkgName = scenario.getPackageName()) == null || !Config.FRAME_RESCUE_LIST.contains(pkgName)) {
            return;
        }
        int frameTrackingEnable = Config.getFrameTrackingEnable();
        if (frameTrackingEnable == lastFrameTrackingEnable && frameTrackingEnable == 0) {
            return;
        }
        if (frameTrackingEnable != lastFrameTrackingEnable) {
            lastFrameTrackingEnable = frameTrackingEnable;
            if (frameTrackingEnable == 0) {
                scenario.setObjectHash(DEFAULT_HASH);
                scenario.setBoostStatus(1);
            }
        }
        boolean enable = scenario.getBoostStatus() == 0;
        float checkPoint = scenario.getCheckPoint();
        int hashId = scenario.getObjectHash().intValue();
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd(TAG, "boost status " + scenario.getBoostStatus() + " scroll state " + ScrollState.isScrolling());
        }
        if (skipAnimator(enable, hashId)) {
            return;
        }
        FrameDecision decision = FrameDecision.getInstance();
        if (!enable && ScrollState.isScrolling()) {
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd(TAG, "filter disbale waiting for scrolling shutdown ctrl");
            }
            decision.setForceCtrl(enable);
        } else {
            decision.setStartFrameTracking(enable);
            decision.enableClearFrameHint();
            decision.setForceCtrl(enable);
            if (enable) {
                decision.setStartListenFrameHint(enable);
            }
            this.mFramePolicy.enableRescue(enable, checkPoint);
        }
    }

    private boolean skipAnimator(boolean enable, int hashId) {
        if (this.animatorList == null) {
            return false;
        }
        synchronized (slock) {
            if (hashId == DEFAULT_HASH || hashId == IMS_HASH) {
                this.animatorList.clear();
                return false;
            }
            if ((enable && this.animatorList.contains(Integer.valueOf(hashId))) || (!enable && !this.animatorList.contains(Integer.valueOf(hashId)))) {
                return true;
            }
            if (enable) {
                this.mWorkerHandler.removeMessages(0);
                this.mWorkerHandler.sendEmptyMessageDelayed(0, Long.valueOf(Config.mFrameTrackingDuration).longValue());
                if (!this.animatorList.isEmpty()) {
                    this.animatorList.add(Integer.valueOf(hashId));
                    return true;
                }
                this.animatorList.add(Integer.valueOf(hashId));
            } else {
                Integer hash = Integer.valueOf(hashId);
                this.animatorList.remove(hash);
                if (!this.animatorList.isEmpty()) {
                    return true;
                }
                this.mWorkerHandler.removeMessages(0);
            }
            return false;
        }
    }

    private void checkStartFrameTracking(String pkgName) {
        FrameDecision decision = FrameDecision.getInstance();
        if (pkgName != null && pkgName != "" && !"android".equals(pkgName) && Config.getBoostFwkVersion() == 3 && Config.FRAME_TRACKING_LIST.contains(pkgName)) {
            LogUtil.mLogd(TAG, pkgName);
            decision.setStartFrameTracking(true);
            decision.setStartListenFrameHint(true);
        }
    }

    private void doFrameCheck(int status, long frameId, FrameScenario scenario) {
        boolean init = doFrameInit();
        FrameDecision frameDecision = FrameDecision.getInstance();
        boolean z = true;
        if (BOOST_FWK_VERSION > 1) {
            if (!init && !frameDecision.isEnableFrameTracking()) {
                z = false;
            }
            scenario.setIsListenFrameHint(z);
            scenario.setFling(ScrollingFramePrefetcher.getInstance().getFling());
            scenario.setSFPEnable(false).setPreAnimEnable(false);
        }
        mIsOnVsyncCheck = boostBeginEndCheck(status);
        if (BOOST_FWK_VERSION > 2) {
            if (!mIsOnVsyncCheck) {
                scenario.resetTraversalCallbackCount();
            }
            frameDecision.onDoFrame(mIsOnVsyncCheck, frameId);
        }
        if (init) {
            this.mFramePolicy.doFrameHint(mIsOnVsyncCheck, frameId, scenario.getVsyncWakeupTimeNanos(), scenario.getVsyncDeadlineNanos());
        }
        for (FrameStateListener frameStateListener : this.mFrameStateListeners) {
            frameStateListener.onFrameStateChange(frameId, mIsOnVsyncCheck);
        }
    }

    private void doFrameStepCheck(int status, int step, FrameScenario scenario) {
        if (!isBeginFrameAction()) {
            if (BOOST_FWK_VERSION > 3 && 1 == step) {
                this.mFramePolicy.doFrameStepHint(boostBeginEndCheck(status), step);
                return;
            }
            return;
        }
        FrameDecision.getInstance().onDoFrameStep(boostBeginEndCheck(status), step, scenario);
        this.mFramePolicy.doFrameStepHint(boostBeginEndCheck(status), step);
    }

    private void doFrameRequestNextVsync() {
        this.mFramePolicy.onRequestNextVsync();
        this.mScrollingFramePrefetcher.onRequestNextVsync();
    }

    private boolean doFrameInit() {
        mRefreshRate = ScrollState.getRefreshRate();
        mFrameIntervalMs = 1000.0f / mRefreshRate;
        return this.mFramePolicy.initLimitTime((float) mFrameIntervalMs);
    }

    private boolean isBeginFrameAction() {
        return mIsOnVsyncCheck;
    }

    private boolean boostBeginEndCheck(int status) {
        return status == 0;
    }

    private void doScrollingFramePrefetcher(int status, FrameScenario scenario) {
        boolean isBegin = boostBeginEndCheck(status);
        if (isBegin) {
            mIsDoFrameBegin = true;
            if (!mIsOnVsyncCheck && scenario.getFrameId() == -1) {
                scenario.setIsListenFrameHint(doFrameInit());
                mIsOnVsyncCheck = true;
                this.mFramePolicy.doFrameHint(true, scenario.getFrameId(), -1L, -1L);
                if (BOOST_FWK_VERSION > 2) {
                    FrameDecision.getInstance().onDoFrame(true, scenario.getFrameId());
                }
                for (FrameStateListener frameStateListener : this.mFrameStateListeners) {
                    frameStateListener.onFrameStateChange(scenario.getFrameId(), true);
                }
            }
            this.mScrollingFramePrefetcher.doScrollingFramePrefetcher(scenario);
            return;
        }
        if (mIsDoFrameBegin) {
            mIsDoFrameBegin = false;
            this.mScrollingFramePrefetcher.onFrameEnd(isBegin, scenario);
        }
    }

    private void doScrollingFramePrefetcherPreAnim(FrameScenario scenario) {
        scenario.setPreAnim(this.mScrollingFramePrefetcher.isPreAnimation());
    }

    public void registerFrameStateListener(FrameStateListener listener) {
        if (listener == null) {
            return;
        }
        this.mFrameStateListeners.add(listener);
    }
}
