package com.mediatek.boostfwk.policy.frame;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.ThreadedRenderer;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.info.ScrollState;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.powerhalmgr.PowerHalMgr;
import com.mediatek.powerhalmgr.PowerHalMgrFactory;
import com.mediatek.powerhalwrapper.PowerHalWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class BaseFramePolicy implements ActivityInfo.ActivityChangeListener {
    static final String TAG = "FramePolicy";
    static final String THREAD_NAME = "FramePolicy";
    ActivityInfo mActivityInfo;
    ScrollState.ScrollStateListener mScrollStateListener;
    static boolean mListenFrameHint = false;
    static boolean mDisableFrameRescue = true;
    static boolean mIsScrolling = false;
    static boolean mIsAnimationCtrl = false;
    static final float DEFAULT_CHECK_POINT = 0.5f;
    static float CHECK_POINT_CHECK = DEFAULT_CHECK_POINT;
    static boolean mCheckPointUpdate = false;
    private final int GET_RESCUE_CHECK_POINT_LIMIT = 2;
    private int mGetRescueCheckPointLimit = 2;
    PowerHalMgr mPowerHalService = null;
    PowerHalWrapper mPowerHalWrap = null;
    int mPowerHandle = 0;
    HandlerThread mWorkerThread = null;
    WorkerHandler mWorkerHandler = null;
    boolean mCoreServiceReady = false;
    float mCheckPoint = DEFAULT_CHECK_POINT;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    private class ScrollListener implements ScrollState.ScrollStateListener {
        private ScrollListener() {
        }

        @Override // com.mediatek.boostfwk.info.ScrollState.ScrollStateListener
        public void onScroll(boolean scrolling) {
            BaseFramePolicy.this.onScrollStateChange(scrolling);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseFramePolicy() {
        this.mScrollStateListener = null;
        this.mActivityInfo = null;
        initThread();
        this.mScrollStateListener = new ScrollListener();
        this.mActivityInfo = ActivityInfo.getInstance();
        this.mActivityInfo.registerActivityListener(this);
        ScrollState.registerScrollStateListener(this.mScrollStateListener);
    }

    private void initThread() {
        int priority;
        if (this.mWorkerThread != null && this.mWorkerThread.isAlive() && this.mWorkerHandler != null) {
            LogUtil.mLogd("FramePolicy", "re-init");
            return;
        }
        if (Config.getBoostFwkVersion() > 2) {
            priority = -2;
        } else {
            priority = 0;
        }
        this.mWorkerThread = new HandlerThread("FramePolicy", priority);
        this.mWorkerThread.start();
        Looper looper = this.mWorkerThread.getLooper();
        if (looper == null) {
            LogUtil.mLogd("FramePolicy", "Thread looper is null");
        } else {
            this.mWorkerHandler = new WorkerHandler(looper);
        }
    }

    public boolean initLimitTime(float frameIntervalTime) {
        return false;
    }

    public void onRequestNextVsync() {
    }

    public void doFrameStepHint(boolean isBegin, int step) {
    }

    public void doFrameHint(boolean isBegin, long frameId, long vsyncWakeUpTime) {
    }

    public void doFrameHint(boolean isBegin, long frameId, long vsyncWakeUpTime, long vsyncDeadlineNanos) {
        doFrameHint(isBegin, frameId, vsyncWakeUpTime);
    }

    public ThreadedRenderer getThreadedRenderer() {
        if (this.mActivityInfo == null) {
            return null;
        }
        return this.mActivityInfo.getThreadedRenderer();
    }

    public boolean enableRescue(boolean enable, float checkPoint) {
        if (!this.mCoreServiceReady && this.mActivityInfo != null) {
            initialPolicy(null);
        }
        if (checkPoint > 0.0f && checkPoint < 1.0f) {
            this.mCheckPoint = checkPoint;
        }
        mIsAnimationCtrl = enable;
        mDisableFrameRescue = (mIsAnimationCtrl || mIsScrolling) ? false : true;
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd("FramePolicy", "mIsAnimationCtrl=" + mIsAnimationCtrl + ", mIsScrolling=" + mIsScrolling);
        }
        if (!mDisableFrameRescue && mListenFrameHint) {
            return false;
        }
        if (!mDisableFrameRescue) {
            mListenFrameHint = true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onScrollStateChange(boolean scrolling) {
        if (Config.getBoostFwkVersion() >= 3 && !this.mCoreServiceReady && this.mActivityInfo != null && this.mActivityInfo.isPage(ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY)) {
            initialPolicy(null);
        }
        mDisableFrameRescue = !scrolling;
        mIsScrolling = scrolling;
        mDisableFrameRescue = (mIsAnimationCtrl || mIsScrolling) ? false : true;
        if (!mDisableFrameRescue) {
            mListenFrameHint = true;
        }
        if (scrolling) {
            int i = this.mGetRescueCheckPointLimit;
            this.mGetRescueCheckPointLimit = i - 1;
            if (i > 0) {
                float old = CHECK_POINT_CHECK;
                CHECK_POINT_CHECK = Config.getRescueCheckPoint();
                mCheckPointUpdate = CHECK_POINT_CHECK != old;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initCoreServiceInternal() {
        this.mPowerHalService = PowerHalMgrFactory.getInstance().makePowerHalMgr();
        this.mPowerHalWrap = PowerHalWrapper.getInstance();
        this.mCoreServiceReady = true;
    }

    protected void handleMessageInternal(Message msg) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public class WorkerHandler extends Handler {
        public static final int MSG_INIT_CORE_SERVICE = -1000;

        WorkerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == -1000) {
                BaseFramePolicy.this.initCoreServiceInternal();
            } else {
                BaseFramePolicy.this.handleMessageInternal(msg);
            }
        }
    }

    @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
    public void onChange(Context c) {
        initialPolicy(c);
    }

    private void initialPolicy(Context c) {
        if (!this.mCoreServiceReady && this.mWorkerHandler != null) {
            if (c == null) {
                initCoreServiceInternal();
            } else if (!this.mWorkerHandler.hasMessages(WorkerHandler.MSG_INIT_CORE_SERVICE)) {
                this.mWorkerHandler.sendEmptyMessage(WorkerHandler.MSG_INIT_CORE_SERVICE);
            }
        }
        this.mCheckPoint = Config.getRescueCheckPoint();
    }

    @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
    public void onAllActivityPaused(Context c) {
    }
}
