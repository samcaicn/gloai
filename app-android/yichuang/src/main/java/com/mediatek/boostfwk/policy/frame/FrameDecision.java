package com.mediatek.boostfwk.policy.frame;

import android.content.Context;
import android.view.ThreadedRenderer;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.info.ScrollState;
import com.mediatek.boostfwk.scenario.frame.FrameScenario;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.powerhalwrapper.PowerHalWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class FrameDecision implements ScrollState.ScrollStateListener, ActivityInfo.ActivityChangeListener {
    private static final String TAG = "FrameDecision";
    private ActivityInfo mActivityInfo;
    private static final Object LOCK = new Object();
    private static FrameDecision mInstance = null;
    private PowerHalWrapper mPowerHalWrap = null;
    private final long INVALID_FRAME_ID = -2147483648L;
    private final int FRAME_MUTIL_BUFFER = -2;
    private final int FRAME_UNUSUAL = -1;
    private final int FRAME_BEGIN = 0;
    private final int FRAME_END = 1;
    private final int FRAME_DO_FRAME_END = 2;
    private final int FRAME_ADD_DEP = 3;
    private final int PAGE_TYPE_HWUI = 0;
    private final int PAGE_TYPE_FLUTTER = 1;
    private final int PAGE_TYPE_WEBVIEW = 2;
    private final int DEP_MODE_DEFAULT = 0;
    private final int DEP_MODE_DEL_SPECIFIC_TASK = 1;
    private final int DEP_MODE_ADD_SPECIFIC_TASK = 2;
    private int mFrameDrawnCount = 0;
    private int mFrameRequestTraversalCount = 0;
    private int mLastHWUIDoFrameStep = -1;
    private long mLastFrameBeginFrameId = -2147483648L;
    private boolean mEnbaleFrameTracking = false;
    private boolean mStartListenFrameHint = false;
    private boolean mForceCtrl = false;
    private boolean mClearFrameHint = false;
    private boolean mAnimClearFrameHint = false;
    private boolean mSkipDoFrameEndHint = false;
    private int mRenderThreadTid = Integer.MIN_VALUE;
    private int mFrameStatus = 0;
    private final int FRAME_STATUS_OBTAINVIEW = 1;
    private final int FRAME_STATUS_INFLATE = 2;
    private final int FRAME_STATUS_INPUT = 4;
    private final int FRAME_STATUS_FLING = 8;
    private final int FRAME_STATUS_OTHERS = 16;

    public static FrameDecision getInstance() {
        if (mInstance == null) {
            synchronized (LOCK) {
                if (mInstance == null) {
                    mInstance = new FrameDecision();
                }
            }
        }
        return mInstance;
    }

    private FrameDecision() {
        if (Config.getBoostFwkVersion() > 2) {
            ScrollState.registerScrollStateListener(this);
            this.mActivityInfo = ActivityInfo.getInstance();
            this.mActivityInfo.registerActivityListener(this);
            ActivityInfo.updateSBEMask(8, LogUtil.DEBUG);
        }
    }

    public void onDoFrame(boolean begin, long frameId) {
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd(TAG, "begin=" + begin + " mEnableDecision=" + this.mEnbaleFrameTracking + " mStartListenFrameHint=" + this.mStartListenFrameHint);
        }
        if (begin) {
            onDoFrameBegin(frameId);
        } else {
            onDoFrameEnd(frameId);
        }
    }

    private void onDoFrameBegin(long frameId) {
        if (!this.mEnbaleFrameTracking || !this.mStartListenFrameHint) {
            return;
        }
        this.mFrameStatus = 0;
        this.mLastFrameBeginFrameId = frameId;
        int capacity = notifyFPSGoFrame(frameId, 0, 0);
        if (capacity <= 100 && capacity > 0) {
            this.mActivityInfo.recordLastFrameCapacity(capacity);
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd(TAG, "last capacity is " + capacity);
            }
        }
    }

    private void onDoFrameEnd(long frameId) {
        if (this.mSkipDoFrameEndHint) {
            LogUtil.trace("skip do frame end hint");
            this.mSkipDoFrameEndHint = false;
            return;
        }
        if (this.mAnimClearFrameHint || this.mClearFrameHint || (this.mEnbaleFrameTracking && this.mStartListenFrameHint && this.mLastFrameBeginFrameId != -2147483648L)) {
            this.mClearFrameHint = false;
            this.mAnimClearFrameHint = false;
            if (this.mLastHWUIDoFrameStep < 3 || this.mFrameDrawnCount == 0) {
                this.mFrameStatus = 0;
                notifyFPSGoFrame(frameId, -1, 0);
            } else if (this.mFrameDrawnCount < this.mFrameRequestTraversalCount && this.mFrameRequestTraversalCount > 1) {
                this.mFrameStatus = 0;
                notifyFPSGoFrame(frameId, 1, 0);
            } else if (Config.getBoostFwkVersion() > 3) {
                notifyFPSGoFrame(frameId, 2, 0);
            }
            this.mFrameDrawnCount = 0;
            this.mLastHWUIDoFrameStep = -1;
            this.mLastFrameBeginFrameId = -2147483648L;
        }
    }

    public boolean isObtianViewOrFlutter(long frameId) {
        if (this.mLastFrameBeginFrameId != frameId) {
            return false;
        }
        int mFrameFlags = this.mFrameStatus >> 16;
        return ((mFrameFlags & 1) == 0 && (mFrameFlags & 2) == 0) ? false : true;
    }

    public void onFrameStatus(FrameScenario scenario) {
        if (Config.getBoostFwkVersion() > 3 && this.mLastFrameBeginFrameId != -2147483648L && scenario.getScenarioAction() == 7) {
            int flag = 1 << 16;
            updateFrameStatus(flag, true);
        }
    }

    public synchronized int updateFrameStatus(int mask, boolean add) {
        if (Config.getBoostFwkVersion() <= 3) {
            return 0;
        }
        if (add) {
            this.mFrameStatus |= mask;
        } else {
            this.mFrameStatus &= ~mask;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd(TAG, "updateFrameStatus to " + this.mFrameStatus);
        }
        return this.mFrameStatus;
    }

    public void perfromDraw() {
        if (!this.mEnbaleFrameTracking || !this.mStartListenFrameHint) {
            return;
        }
        this.mFrameDrawnCount++;
    }

    public void onDoFrameStep(boolean begin, int step, FrameScenario scenario) {
        if (this.mEnbaleFrameTracking && this.mStartListenFrameHint) {
            if (begin) {
                if (step == 3) {
                    this.mFrameRequestTraversalCount = scenario.getTraversalCallbackCount();
                    if (LogUtil.DEBUG) {
                        LogUtil.traceBegin("check skip frame:" + this.mFrameRequestTraversalCount);
                    }
                    if (this.mFrameRequestTraversalCount > 1) {
                        int skipFrameCount = (this.mFrameRequestTraversalCount - 1) << 16;
                        long frameId = scenario.getFrameId();
                        int frameIdMask = frameId > 0 ? ((int) (frameId % 1000)) << 20 : 0;
                        if (LogUtil.DEBUG) {
                            LogUtil.traceAndMLogd(TAG, "skip frame:" + (skipFrameCount | frameIdMask | 4));
                        }
                        ThreadedRenderer.needFrameCompleteHint(skipFrameCount | 4 | frameIdMask);
                    }
                    LogUtil.traceEnd();
                    return;
                }
                return;
            }
            this.mLastHWUIDoFrameStep = step;
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd(TAG, "mLastHWUIDoFrameStep=" + this.mLastHWUIDoFrameStep);
            }
        }
    }

    private int notifyFPSGoFrame(long frameId, int frameStatus, int pageType) {
        int specificTaskSize;
        int mode;
        String specificTask;
        if (this.mPowerHalWrap == null) {
            this.mPowerHalWrap = PowerHalWrapper.getInstance();
        }
        int renderThreadTid = getRenderThreadTid();
        if (renderThreadTid < 0) {
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd(TAG, "invalid renderThreadTid");
                return -1;
            }
            return -1;
        }
        if (frameId < 0 && LogUtil.DEBUG) {
            LogUtil.traceAndMLogd(TAG, "mRenderThread " + renderThreadTid + "hint for prefetch frame");
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceBeginAndMLogd(TAG, "hint for frame [" + pageType + "] frameId=" + frameId + " status=" + frameStatus + " renderThreadTid=" + renderThreadTid + frameStatus2String());
        }
        if (frameStatus == 0 && !this.mActivityInfo.isAOSPPageDesign()) {
            String specificTask2 = this.mActivityInfo.getSpecificRenderStr();
            int specificTaskSize2 = this.mActivityInfo.getSpecificRenderSize();
            if (!this.mActivityInfo.isPage(ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_MAP)) {
                specificTaskSize = specificTaskSize2;
                mode = 1;
                specificTask = specificTask2;
            } else {
                specificTaskSize = 1;
                mode = 2;
                specificTask = "JavaScriptThrea";
            }
        } else {
            specificTaskSize = 0;
            mode = 1;
            specificTask = "";
        }
        int result = this.mPowerHalWrap.mtkNotifyFrame(mode, specificTask, specificTaskSize, renderThreadTid, frameStatus, frameId, this.mFrameStatus);
        LogUtil.traceEnd();
        return result;
    }

    private String frameStatus2String() {
        if (LogUtil.DEBUG) {
            return "";
        }
        int status = this.mFrameStatus >> 16;
        String result = (status & 2) != 0 ? "FrameStatus:  FRAME_STATUS_OBTAINVIEW |" : "FrameStatus: ";
        if ((status & 4) != 0) {
            result = result + " FRAME_STATUS_INFLATE |";
        }
        if ((status & 1) != 0) {
            result = result + " FRAME_STATUS_INPUT |";
        }
        if ((status & 8) != 0) {
            result = result + " FRAME_STATUS_FLING |";
        }
        if ((status & 16) != 0) {
            return result + " FRAME_STATUS_OTHERS |";
        }
        return result;
    }

    private int getRenderThreadTid() {
        if (this.mRenderThreadTid == Integer.MIN_VALUE) {
            this.mRenderThreadTid = ActivityInfo.getInstance().getRenderThreadTid();
        }
        return this.mRenderThreadTid;
    }

    @Override // com.mediatek.boostfwk.info.ScrollState.ScrollStateListener
    public void onScroll(boolean scrolling) {
        if (!this.mForceCtrl && Config.isFrameDecisionForScrolling()) {
            this.mEnbaleFrameTracking = scrolling;
            if (!Config.isEnableFrameRescue()) {
                updateSBEMask(this.mEnbaleFrameTracking, 2);
            }
            if (!this.mEnbaleFrameTracking && this.mLastFrameBeginFrameId > 0) {
                this.mClearFrameHint = true;
            }
            if (Config.getBoostFwkVersion() >= 3 && this.mActivityInfo.isPage(ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY)) {
                this.mStartListenFrameHint = true;
                updateSBEMask(this.mEnbaleFrameTracking, 2);
            }
        }
    }

    @Override // com.mediatek.boostfwk.info.ScrollState.ScrollStateListener
    public void onFling(boolean fling, boolean isAOSP) {
        updateFrameStatus(524288, fling);
    }

    @Override // com.mediatek.boostfwk.info.ScrollState.ScrollStateListener
    public void onScrollWhenTouch(boolean scrolling) {
        updateFrameStatus(262144, scrolling);
    }

    @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
    public void onChange(Context c) {
        this.mStartListenFrameHint = true;
        if (Config.isFrameDecisionForAll()) {
            this.mEnbaleFrameTracking = true;
        } else if (Config.isDisableFrameDecision()) {
            this.mEnbaleFrameTracking = false;
        }
        updateSBEMask(this.mEnbaleFrameTracking, 2);
        this.mRenderThreadTid = Integer.MIN_VALUE;
    }

    @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
    public void onAllActivityPaused(Context c) {
        if (this.mEnbaleFrameTracking) {
            if (this.mLastFrameBeginFrameId > 0) {
                notifyFPSGoFrame(this.mLastFrameBeginFrameId, -1, 0);
            }
            updateSBEMask(false, 2);
            if (!this.mForceCtrl) {
                this.mEnbaleFrameTracking = false;
            }
        }
    }

    public void setForceCtrl(boolean start) {
        this.mForceCtrl = start;
    }

    public void setStartFrameTracking(boolean start) {
        this.mForceCtrl = start;
        this.mEnbaleFrameTracking = start;
        updateSBEMask(start, 2);
    }

    public void setStartListenFrameHint(boolean start) {
        this.mStartListenFrameHint = start;
    }

    public void enableClearFrameHint() {
        if (!this.mEnbaleFrameTracking && this.mLastFrameBeginFrameId > 0) {
            this.mAnimClearFrameHint = true;
        }
    }

    public boolean isEnableFrameTracking() {
        return this.mEnbaleFrameTracking;
    }

    private void updateSBEMask(boolean add, int mask) {
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd(TAG, "updateSBEMask: " + mask + " " + add);
        }
        ThreadedRenderer.needFrameCompleteHint(ActivityInfo.updateSBEMask(mask, add));
    }
}
