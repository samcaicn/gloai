package android.view;

import android.app.ActivityThread;
import android.app.OplusActivityThreadExtImpl;
import android.common.OplusFeatureCache;
import android.net.wifi.OplusWifiManager;
import android.os.Handler;
import android.os.IStrictModeExt;
import android.os.JankFactorTracker;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StrictMode;
import android.os.StrictModeExtImpl;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import android.view.Choreographer;
import android.view.DisplayEventReceiver;
import android.view.animation.AnimationUtils;
import android.view.debug.IOplusViewDebugManager;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.content.OplusFeatures;
import com.oplus.deepthinker.OplusDeepThinkerManager;
import com.oplus.dynamicframerate.DynamicFrameRateController;
import com.oplus.dynamicframerate.DynamicFrameRateManagerImpl;
import com.oplus.dynamicframerate.util.FramerateUtil;
import com.oplus.scrolloptim.ScrOptController;
import com.oplus.uifirst.IOplusUIFirstManager;
import com.oplus.view.IJankManager;
import com.oplus.view.JankManager;
import com.oplus.view.OplusChoreographerHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ChoreographerExtImpl implements IChoreographerExt {
    private static final int BASE_MULTIPLE = 3;
    private static final int BASE_MULTIPLE_UNIT = 1000000;
    private static boolean DEBUG_LOG = false;
    private static final long DEFAULT_FRAME_INTERVAL = 13000000;
    private static final int DEFAULT_UNITS = 1000;
    private static final long DELAY_TIME_LIMIT = 25000000;
    private static final int FIRST_FRAME = 2;
    private static final long FLAG_CAN_FORCE_DRAW = 256;
    private static final long FRAME_INTERVAL_60HZ_NANOS = 16666666;
    private static final int FRAME_INTERVAL_COMPARE_GAP = 500000;
    private static final long FRAME_STAGE_TIMEOUT = 5000000;
    private static final long HIGH_RATE_INTERVAL_NANO = 11111111;
    private static final int INVALID_POINTER = -1;
    private static final int MSG_DO_ANIM_CALLBACK = 103;
    private static final int MSG_DO_FRAME_INSERT = 104;
    private static final int NUM_0 = 0;
    private static final int NUM_10 = 10;
    private static final int NUM_5 = 5;
    private static final int OPLUS_FILED_NOT_USED = -1;
    private static final int PLUS_MULTIPLE = 4;
    private static final String SCREEN_ON = "sys.oplus.healthinfo.screen";
    private static final long SCROLL_STATE_FAKE_FLING = 2;
    private static final long SCROLL_STATE_FLING = 1;
    private static final long SCROLL_STATE_IDLE = 0;
    private static final long SCROLL_STATE_OVER_UP = 3;
    private static final long SENCOND_IN_NANO = 1000000000;
    private static final int SKIP_STATSD_LOG_THRESHOLD = 50;
    private static final int THRESHOLD_OF_IME_SHOW = 600000000;
    private static final long THRESHOLD_OF_UX_LOADING_SLOW = 100000000;
    private static final String WECHAT_PACKAGE_NAME = "com.tencent.mm";
    private static final float floatFaultTolarance = 1.0E-6f;
    private DynamicFrameRateController mADFRController;
    private long mActivityLaunchTime;
    private long mActivityPauseEndTime;
    private long mActivityPauseStartTime;
    private long mActivityResumeTime;
    private Choreographer mChoreographer;
    private int mDrawCount;
    private long mFocusBeginTime;
    private long mFocusChangeCostTime;
    private Choreographer.FrameData mFrameData;
    private long mFrameRateThresholdInterval;
    private boolean mFrameScheduled;
    private long mFrameStartNanos;
    private Handler mHandler;
    private long mInputEventTime;
    private long mInputProcessTime;
    private boolean mIsSupportAIBoostV2;
    private long mLayoutTimeConsume;
    private Object mLock;
    private long mMeasureTimeConsume;
    private long mOpFlags;
    private long mPauseLifecycleEndTime;
    private int mRelayoutCount;
    private ScrOptController mScrOptController;
    private long mTaskAnimEndTimeStamp;
    private long mTaskAnimStartTimeStamp;
    private long mTempFrameNanos;
    private VelocityTracker mVelocityTracker;
    private int mViewCount;
    private static final int SKIPPED_FRAME_THRESHOLD = SystemProperties.getInt("debug.skip_frame_threshold", 1);
    private static final int SKIPPED_MONITOR_FRAME_THRESHOLD = SystemProperties.getInt("persist.sys.skip_frame_threshold", 1);
    private static final boolean mDropFirstFrameStatistics = SystemProperties.getBoolean("persist.sys.oplus.drop_first_frame", false);
    private static final boolean TRACK_FRAME_SKIP = SystemProperties.getBoolean("debug.track_frame_skip", false);
    private static final int SKIPPED_FRAME_ANIM_TRACK_THRESHOLD = SystemProperties.getInt("debug.track_frame_skip.threshold_anim", 4);
    private static final int SKIPPED_FRAME_TRACK_THRESHOLD = SystemProperties.getInt("debug.track_frame_skip.threshold", 15);
    private static final int SKIPPED_FRAME_FOR_LIST_VIEW = SystemProperties.getInt("persist.sys.skip_frame.listview", 10);
    private static final int SKIPPED_FRAME_FOR_VIDEO = SystemProperties.getInt("persist.sys.skip_frame.video", 10);
    private boolean mIsSFChoregrapher = false;
    private long mTraceMoreFrames = 0;
    private int mDoFrameIndex = 0;
    private long mFrameIntervalNanos = FRAME_INTERVAL_60HZ_NANOS;
    private boolean mIsMainThread = false;
    private AtomicLong mFrameBufferObject = new AtomicLong(0);
    private boolean mJankTrackerEnable = false;
    private long mCallShowSoftInputTime = 0;
    private long mPreShowInputJankCount = 0;
    private long mShowSoftInputTime = 0;
    private int mActivePointerId = -1;
    private long mScrollState = 0;
    private boolean mTaskAnimStarted = false;
    private long mTaskAnimJankInterval = 0;
    private boolean mHasInput = false;
    private boolean mOnScrollChanged = false;
    private boolean mFlingState = false;
    private boolean mLastFlingState = false;
    private boolean mVideoScroll = false;
    private boolean mIsWechatPkg = false;
    private IJankManager.SceneInfo mSceneInfo = new IJankManager.SceneInfo();
    private boolean mHasPendingFramerateChange = false;
    private int mAfterPendingFramerateChangeCount = 0;
    private List<OplusChoreographerHelper.IOplusVsyncCallback> mVsyncCallbacks = new ArrayList();
    private final IOplusUIFirstManager mUIFirstMgr = (IOplusUIFirstManager) OplusFeatureCache.getOrCreate(IOplusUIFirstManager.DEFAULT, new Object[0]);
    private final IJankManager mJankManager = (IJankManager) OplusFeatureCache.getOrCreate(IJankManager.DEFAULT, new Object[0]);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private enum SkipFrameType {
        GENERAL_DROP,
        BIG_DROP
    }

    static {
        boolean z = true;
        if (!SystemProperties.getBoolean("persist.sys.assert.panic", false) && !SystemProperties.get("ro.build.version.ota", "na").contains("PRE_")) {
            z = false;
        }
        DEBUG_LOG = z;
    }

    public ChoreographerExtImpl(Object base) {
        this.mIsSupportAIBoostV2 = false;
        this.mChoreographer = (Choreographer) base;
        this.mIsSupportAIBoostV2 = OplusFeatureConfigManager.getInstance().hasFeature(OplusFeatures.ReadonlyFeature.FEATURE_REALME_ENABLE_AI_ENGINE_V2);
    }

    public void recordSkippedFrames(long skippedFrames, boolean animation, boolean traversal, long startNanos, long jitterNanos) {
        long fixJitterNanos;
        long fixSkippedFrames;
        boolean reportLog;
        float cost;
        String processName;
        String activityName;
        int i;
        long fixJitterNanos2;
        String processName2;
        int threshold;
        if (this.mScrOptController != null && this.mScrOptController.isInsertingFrame()) {
            return;
        }
        ActivityThread activityThread = ActivityThread.currentActivityThread();
        if ((skippedFrames >= SKIPPED_FRAME_THRESHOLD || skippedFrames >= SKIPPED_MONITOR_FRAME_THRESHOLD) && isFocusApp(activityThread)) {
            if (0 == this.mActivityResumeTime) {
                fixJitterNanos = jitterNanos;
                fixSkippedFrames = skippedFrames;
            } else {
                long fixJitterNanos3 = Math.min(startNanos - this.mActivityResumeTime, jitterNanos);
                long fixSkippedFrames2 = fixJitterNanos3 / this.mFrameIntervalNanos;
                fixJitterNanos = fixJitterNanos3;
                fixSkippedFrames = fixSkippedFrames2;
            }
            boolean animationWithoutTraversal = animation && !traversal;
            boolean hasImportMessage = activityThread.mOplusActivityThreadExt.hasImportMessage();
            String processName3 = ActivityThread.currentProcessName();
            String activityName2 = activityThread.mOplusActivityThreadExt.getCurrentActivityName();
            if (mDropFirstFrameStatistics) {
                if (hasImportMessage) {
                    this.mDoFrameIndex++;
                }
                if (this.mDoFrameIndex > 2 || !hasImportMessage) {
                    this.mDoFrameIndex = 0;
                    activityThread.mOplusActivityThreadExt.setImportMessage(false);
                    reportLog = true;
                } else {
                    reportLog = false;
                }
            } else {
                reportLog = true;
            }
            float cost2 = ((float) fixJitterNanos) * floatFaultTolarance;
            if (!reportLog || !this.mIsSupportAIBoostV2 || fixSkippedFrames < SKIPPED_FRAME_ANIM_TRACK_THRESHOLD) {
                cost = cost2;
                processName = processName3;
                activityName = activityName2;
                i = 2;
                fixJitterNanos2 = fixSkippedFrames;
            } else {
                i = 2;
                cost = cost2;
                processName = processName3;
                activityName = activityName2;
                fixJitterNanos2 = fixSkippedFrames;
                writeStatsdLog(SkipFrameType.GENERAL_DROP, animationWithoutTraversal, fixSkippedFrames, cost, processName);
            }
            if (!reportLog || !StrictMode.isPerfMonitorEnable()) {
                processName2 = processName;
            } else if (!StrictMode.mStrictModeExt.isCustomSlowCallEnable()) {
                processName2 = processName;
            } else if (!StrictMode.isAnimating()) {
                processName2 = processName;
            } else {
                StringBuilder builder = new StringBuilder();
                builder.append("Skipped: ").append(animationWithoutTraversal);
                builder.append(" ").append(fixJitterNanos2);
                builder.append(" cost ").append(cost);
                builder.append(" refreshRate ").append(this.mFrameIntervalNanos);
                builder.append(" bit ").append(OplusActivityThreadExtImpl.is64Bit());
                processName2 = processName;
                builder.append(" processName ").append(processName2);
                StrictMode.noteSlowCall(processName2 + " SkippedFrames:" + builder.toString());
                StringBuilder append = new StringBuilder().append("local:");
                IStrictModeExt iStrictModeExt = StrictMode.mStrictModeExt;
                StringBuilder append2 = append.append("strictmode").append(",").append(processName2).append(",").append(StrictMode.mStrictModeExt.getSceneDescription()).append(",");
                IStrictModeExt iStrictModeExt2 = StrictMode.mStrictModeExt;
                StringBuilder append3 = append2.append(i).append(",");
                IStrictModeExt iStrictModeExt3 = StrictMode.mStrictModeExt;
                Log.p("Quality", append3.append(2048).append(",").append(builder.toString()).toString());
                IStrictModeExt iStrictModeExt4 = StrictMode.mStrictModeExt;
                IStrictModeExt iStrictModeExt5 = StrictMode.mStrictModeExt;
                StrictModeExtImpl.writeAtomValue(1, 2048, "strictmode", processName2, builder.toString(), true);
            }
            if (fixJitterNanos2 > 50) {
                writeStatsdLog(SkipFrameType.BIG_DROP, animationWithoutTraversal, fixJitterNanos2, cost, processName2);
            }
            Trace.traceCounter(8L, "skippedFrames", (int) fixJitterNanos2);
            this.mTraceMoreFrames = fixJitterNanos2;
            if (TRACK_FRAME_SKIP) {
                if (animationWithoutTraversal) {
                    threshold = SKIPPED_FRAME_ANIM_TRACK_THRESHOLD;
                } else {
                    threshold = SKIPPED_FRAME_TRACK_THRESHOLD;
                }
                if (fixJitterNanos2 >= threshold && !FrameSkipReporter.checkDuplicate(startNanos, jitterNanos) && activityThread != null) {
                    FrameSkipReporter.setForebackStatus(activityThread.mOplusActivityThreadExt.isTopApp());
                    FrameSkipReporter.report(animationWithoutTraversal, fixJitterNanos2, ActivityThread.currentProcessName(), activityName);
                }
            }
            activityThread.mOplusActivityThreadExt.asyncReportFrames(skippedFrames);
        }
    }

    boolean isFocusApp(ActivityThread activityThread) {
        return activityThread.mOplusActivityThreadExt.isTopApp() && Process.myPid() == Process.myTid();
    }

    public void traceBeginForSkippedFrames() {
        Trace.traceBegin(8L, "Choreographer#skippedFrames" + (this.mTraceMoreFrames > 0 ? " " + this.mTraceMoreFrames : ""));
        this.mTraceMoreFrames = 0L;
    }

    public void traceEndForSkippedFrames() {
        Trace.traceEnd(8L);
    }

    public void setIsSFChoregrapher(boolean isSFChoregrapher) {
        this.mIsSFChoregrapher = isSFChoregrapher;
    }

    public void doFrameStartHook(long frameStartNanos) {
        this.mFrameStartNanos = -1L;
        this.mUIFirstMgr.ofbBoostHint(Process.myPid(), 0, 0, 0, 200, 0);
        if (this.mFrameIntervalNanos <= HIGH_RATE_INTERVAL_NANO) {
            this.mFrameStartNanos = frameStartNanos;
        }
    }

    public void doFrameHook() {
        if (this.mFrameStartNanos >= 0 && System.nanoTime() - this.mFrameStartNanos > FRAME_STAGE_TIMEOUT) {
            this.mUIFirstMgr.ofbBoostHint(Process.myPid(), 0, 0, 0, 212, 0);
            this.mFrameStartNanos = -1L;
        }
    }

    public void mfbFrameHint(int stage, int data) {
        if (this.mIsMainThread) {
            this.mUIFirstMgr.mfbFrameHint(stage, data);
        }
    }

    public void mfbSetFrameBufferObject(long expect, long update) {
        if (this.mIsMainThread) {
            if (expect == 0) {
                long value = this.mFrameBufferObject.get();
                if (value != update && this.mFrameBufferObject.compareAndSet(value, update)) {
                    this.mUIFirstMgr.mfbSetFrameBufferObject(update);
                    return;
                }
                return;
            }
            if (update == 0 && this.mFrameBufferObject.compareAndSet(expect, update)) {
                this.mUIFirstMgr.mfbSetFrameBufferObject(update);
            }
        }
    }

    public void adjustFrameTimeNanos(long frameTimeNanos, long lastFrameTimeNanos, long startNanos) {
        if (this.mScrOptController != null) {
            this.mScrOptController.updateFrameTimeNanos(frameTimeNanos, lastFrameTimeNanos, startNanos);
        }
    }

    public boolean isTimeBackward() {
        if (this.mScrOptController != null) {
            return this.mScrOptController.isTimeBackward();
        }
        return false;
    }

    public boolean isScrollOptEnabled() {
        if (this.mScrOptController != null) {
            return this.mScrOptController.getOptimConfig().checkOptEnable();
        }
        return false;
    }

    public void traceBeginForOptimizeSlidingEffect() {
        if (this.mScrOptController != null) {
            this.mScrOptController.traceBeginForOptimizeSlidingEffect();
        }
    }

    public long getAnimationFrameTimeNanos(Choreographer.FrameData frameData) {
        frameData.setInCallback(true);
        this.mTempFrameNanos = frameData.getFrameTimeNanos();
        frameData.setInCallback(false);
        this.mFrameData = frameData;
        if (this.mScrOptController != null && isScrollOptEnabled()) {
            if (this.mScrOptController.isNeedForceDraw()) {
                this.mChoreographer.mFrameInfo.addFlags(256L);
                this.mScrOptController.setNeedForceDraw(false);
            }
            if (this.mScrOptController.isInsertingFrame()) {
                synchronized (this.mLock) {
                    this.mChoreographer.getWrapper().setFrameScheduled(this.mFrameScheduled);
                }
            }
            if (this.mScrOptController.isInAnimAheadState()) {
                long animationFrameTimeNanos = this.mScrOptController.getLastFrameAnimOptTimeNanos();
                this.mChoreographer.getWrapper().setFrameTimeNanosForFrameData(frameData, animationFrameTimeNanos);
                return animationFrameTimeNanos;
            }
            long frameTimeNanos = this.mScrOptController.getFrameTimeNanos();
            this.mChoreographer.getWrapper().setFrameTimeNanosForFrameData(frameData, frameTimeNanos);
            return frameTimeNanos;
        }
        return this.mTempFrameNanos;
    }

    public void afterDoCallBacks(Choreographer.FrameData frameData) {
        if (this.mScrOptController != null && isScrollOptEnabled()) {
            this.mChoreographer.getWrapper().setFrameTimeNanosForFrameData(frameData, this.mTempFrameNanos);
        }
    }

    public void traceEndForOptimizeSlidingEffect() {
        if (this.mScrOptController != null) {
            this.mScrOptController.traceEndForOptimizeSlidingEffect();
        }
    }

    public void onChoreographerInit() {
        if (Looper.myLooper() == Looper.getMainLooper() && Choreographer.getMainThreadInstance() == null) {
            this.mJankTrackerEnable = SystemProperties.getBoolean("persist.sys.janktracker.enable", true);
            this.mHandler = this.mChoreographer.getWrapper().getHandler();
            this.mLock = this.mChoreographer.getWrapper().getLock();
            this.mScrOptController = ScrOptController.getInstance();
            this.mIsMainThread = true;
            this.mIsWechatPkg = WECHAT_PACKAGE_NAME.equals(ActivityThread.currentPackageName());
        }
    }

    public void onDoFrameFinished() {
        if (this.mScrOptController != null) {
            this.mScrOptController.onDoFrameFinished();
        }
        if (this.mADFRController == null) {
            this.mADFRController = DynamicFrameRateController.getInstance();
        }
        boolean hasFramerateChange = false;
        if (this.mADFRController.isEnable() && this.mScrOptController != null) {
            hasFramerateChange = this.mADFRController.onDoFrameFinishedForLowCapability(this.mScrOptController.isPreDraw());
            this.mFrameRateThresholdInterval = FramerateUtil.getFrameRateThresholdInterval();
            if (this.mADFRController.isHighCapabilityFrameRate()) {
                this.mFrameRateThresholdInterval = FramerateUtil.get60HzIntervalNanos();
            } else {
                this.mFrameRateThresholdInterval = FramerateUtil.getFrameRateThresholdInterval();
            }
            this.mHasPendingFramerateChange = hasFramerateChange && this.mScrOptController.isPreDraw();
        }
        if (this.mIsMainThread && !this.mHasPendingFramerateChange) {
            DynamicFrameRateManagerImpl.getInstance().onDoFrameFinish();
        }
        this.mADFRController.setIsInFrameUpdated(false);
        if (this.mHasPendingFramerateChange && this.mScrOptController != null) {
            synchronized (this.mLock) {
                this.mChoreographer.getWrapper().scheduleFrameLocked(this.mScrOptController.getLastFrameTimeNanos());
            }
            this.mScrOptController.setAnimAheadState(false);
        } else {
            if (this.mAfterPendingFramerateChangeCount > 0) {
                this.mAfterPendingFramerateChangeCount--;
            }
            if (this.mScrOptController != null && this.mAfterPendingFramerateChangeCount <= 0) {
                scrollOptAfterDoFrame(hasFramerateChange);
            }
        }
    }

    void scrollOptAfterDoFrame(boolean hasFramerateChange) {
        long frameTimeNanos = this.mScrOptController.getFrameTimeNanos();
        long lastFrameTimeNanos = this.mScrOptController.getLastFrameTimeNanos();
        if (this.mScrOptController.isScrollOptEnabledScene()) {
            if (this.mScrOptController.isInAnimAheadState() && !this.mScrOptController.isFling()) {
                synchronized (this.mLock) {
                    this.mChoreographer.getWrapper().scheduleFrameLocked(lastFrameTimeNanos);
                }
            }
            this.mScrOptController.setAnimAheadState(false);
            if (this.mScrOptController.isFling()) {
                dispatchScrollOpt(hasFramerateChange, frameTimeNanos, lastFrameTimeNanos);
            }
            this.mFrameData = null;
        }
    }

    private void dispatchScrollOpt(boolean hasFramerateChange, long frameTimeNanos, long lastFrameTimeNanos) {
        long nowFrameTimeNanos;
        if (this.mScrOptController.isInsertingFrame()) {
            this.mScrOptController.setNeedForceDraw(true);
        }
        long now = System.nanoTime();
        long intendedNextFrameTimeNanos = lastFrameTimeNanos + this.mFrameIntervalNanos;
        boolean hasScheduleNextFrame = false;
        long nowFrameTimeNanos2 = this.mScrOptController.getOriginalFrameTimeNanos();
        long gapFrameTimeNanos = now - nowFrameTimeNanos2;
        if (gapFrameTimeNanos < this.mFrameIntervalNanos) {
            nowFrameTimeNanos = nowFrameTimeNanos2;
        } else {
            nowFrameTimeNanos = now - (gapFrameTimeNanos % this.mFrameIntervalNanos);
        }
        if (this.mScrOptController.checkFrameInsertEnable() && !this.mScrOptController.isInsertingFrame() && !this.mScrOptController.reachInsertCountThreshold(nowFrameTimeNanos, intendedNextFrameTimeNanos) && isPreDrawFramerate(this.mFrameIntervalNanos)) {
            long intendedNextFrameTimeNanos2 = this.mScrOptController.getNextFrameTimeNanos(intendedNextFrameTimeNanos, now, lastFrameTimeNanos);
            this.mScrOptController.setFrameInsertTimeNanos(intendedNextFrameTimeNanos2);
            this.mScrOptController.setNeedForceDraw(true);
            synchronized (this.mLock) {
                Message msg = this.mHandler.obtainMessage(104);
                this.mFrameScheduled = this.mChoreographer.getWrapper().getFrameScheduled();
                this.mChoreographer.getWrapper().setFrameScheduled(true);
                this.mHandler.sendMessageAtFrontOfQueue(msg);
            }
            hasScheduleNextFrame = true;
            intendedNextFrameTimeNanos = intendedNextFrameTimeNanos2;
        }
        if (!this.mScrOptController.checkAnimAheadEnable() || hasScheduleNextFrame || this.mScrOptController.isInsertingFrame()) {
            return;
        }
        if (2000000 + now <= intendedNextFrameTimeNanos && !hasFramerateChange) {
            Message msg2 = this.mHandler.obtainMessage(103);
            msg2.obj = this.mFrameData;
            this.mScrOptController.setLastFrameAnimOptTimeNanos(intendedNextFrameTimeNanos);
            this.mHandler.sendMessageAtFrontOfQueue(msg2);
            return;
        }
        synchronized (this.mLock) {
            this.mChoreographer.getWrapper().scheduleFrameLocked(lastFrameTimeNanos);
        }
    }

    public void doFrameInsert(long obj, int arg1) {
        if (this.mScrOptController.isScrollOptDebugEnable()) {
            Trace.traceBegin(8L, "MSG_DO_FRAME_INSERT: " + (obj / 1000000));
        }
        this.mScrOptController.setInsertingFrame(true);
        DisplayEventReceiver.VsyncEventData vsyncEventData = new DisplayEventReceiver.VsyncEventData();
        vsyncEventData.frameInterval = FramerateUtil.getFrameIntervalNanos();
        this.mChoreographer.doFrame(obj, arg1, vsyncEventData);
        this.mScrOptController.setInsertingFrame(false);
        if (this.mScrOptController.isScrollOptDebugEnable()) {
            Trace.traceEnd(8L);
        }
    }

    public void doAnimAheadCallback(Choreographer.FrameData frameData) {
        long lastFrameAnimOptTimeNano = this.mScrOptController.getLastFrameAnimOptTimeNanos();
        if (this.mScrOptController.isScrollOptDebugEnable()) {
            Trace.traceBegin(8L, "scrollOpt-preanimation " + (lastFrameAnimOptTimeNano / 1000000));
        }
        this.mScrOptController.setAnimAheadState(true);
        synchronized (this.mLock) {
            this.mChoreographer.getWrapper().scheduleFrameLocked(lastFrameAnimOptTimeNano);
        }
        frameData.setInCallback(true);
        long tmp = frameData.getFrameTimeNanos();
        Choreographer.FrameTimeline timeline = frameData.getPreferredFrameTimeline();
        this.mChoreographer.getWrapper().setFrameTimeNanosForFrameData(frameData, lastFrameAnimOptTimeNano);
        try {
            AnimationUtils.lockAnimationClock(lastFrameAnimOptTimeNano / 1000000, timeline.getExpectedPresentationTimeNanos());
            this.mChoreographer.doCallbacks(1, FramerateUtil.getFrameIntervalNanos());
            this.mScrOptController.setLastFrameAnimOptTimeNanos(lastFrameAnimOptTimeNano);
            AnimationUtils.unlockAnimationClock();
            this.mChoreographer.getWrapper().setFrameTimeNanosForFrameData(frameData, tmp);
            frameData.setInCallback(false);
            if (this.mScrOptController.isScrollOptDebugEnable()) {
                Trace.traceEnd(8L);
            }
        } catch (Throwable th) {
            AnimationUtils.unlockAnimationClock();
            this.mChoreographer.getWrapper().setFrameTimeNanosForFrameData(frameData, tmp);
            frameData.setInCallback(false);
            throw th;
        }
    }

    public void updateFrameIntervalNanos(long frameIntervalNanos) {
        JankFactorTracker.getInstance().consumeVsync();
        if (frameIntervalNanos == 0) {
            return;
        }
        this.mFrameIntervalNanos = frameIntervalNanos;
        FramerateUtil.updateFrameIntervalNanos(frameIntervalNanos);
    }

    private void writeStatsdLog(SkipFrameType skipFrameType, boolean animationWithoutTraversal, long skippedFrames, float cost, String processName) {
        switch (skipFrameType) {
            case GENERAL_DROP:
                OplusFrameworkStatsLog.write(100027, System.currentTimeMillis(), OplusActivityThreadExtImpl.getPid(), animationWithoutTraversal, skippedFrames, cost, this.mFrameIntervalNanos, processName, OplusActivityThreadExtImpl.is64Bit());
                return;
            case BIG_DROP:
                OplusFrameworkStatsLog.write(OplusDeepThinkerManager.EVENTFOUNTAIN_RANGE_START, OplusActivityThreadExtImpl.getUid(), OplusActivityThreadExtImpl.getPid(), animationWithoutTraversal, skippedFrames, cost, this.mFrameIntervalNanos, processName, ActivityThread.currentPackageName(), OplusActivityThreadExtImpl.getPackageVersionCode(), OplusActivityThreadExtImpl.is64Bit());
                return;
            default:
                return;
        }
    }

    public boolean checkJankTrackerEnable() {
        return this.mJankTrackerEnable;
    }

    public void handleInputEvent(InputEvent event, int maximumVelocity, int minimumVelocity) {
        if (this.mIsMainThread) {
            DynamicFrameRateManagerImpl.getInstance().onHandleInputEvent(event);
        }
        if (!this.mJankTrackerEnable) {
            return;
        }
        long flag = 0;
        if (event instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) event;
            if (motionEvent.isFromSource(4098)) {
                int action = motionEvent.getActionMasked();
                if (action == 0) {
                    flag = 4;
                    this.mInputEventTime = motionEvent.getEventTimeNanos();
                    this.mInputProcessTime = System.nanoTime();
                    if (this.mVelocityTracker == null) {
                        this.mVelocityTracker = VelocityTracker.obtain();
                    } else {
                        this.mVelocityTracker.clear();
                    }
                    this.mVelocityTracker.addMovement(motionEvent);
                    this.mActivePointerId = motionEvent.getPointerId(0);
                    this.mScrollState = 0L;
                } else if (action == 2) {
                    flag = 8;
                    this.mInputEventTime = motionEvent.getEventTimeNanos();
                    if (this.mActivePointerId >= 0 && motionEvent.findPointerIndex(this.mActivePointerId) >= 0) {
                        this.mVelocityTracker.addMovement(motionEvent);
                    }
                    this.mScrollState = 0L;
                } else if (action == 1) {
                    flag = 16;
                    this.mInputEventTime = motionEvent.getEventTimeNanos();
                    this.mInputProcessTime = System.nanoTime();
                    if (this.mActivePointerId >= 0 && motionEvent.findPointerIndex(this.mActivePointerId) >= 0) {
                        this.mVelocityTracker.addMovement(motionEvent);
                        this.mVelocityTracker.computeCurrentVelocity(1000, maximumVelocity);
                        boolean isYv = Math.abs(this.mVelocityTracker.getYVelocity(this.mActivePointerId)) > ((float) minimumVelocity);
                        boolean isXv = Math.abs(this.mVelocityTracker.getXVelocity(this.mActivePointerId)) > ((float) minimumVelocity);
                        if (isYv || isXv) {
                            this.mScrollState = 2L;
                        } else {
                            this.mScrollState = SCROLL_STATE_OVER_UP;
                        }
                    }
                    this.mActivePointerId = -1;
                } else if (action == 3) {
                    this.mScrollState = 0L;
                    this.mActivePointerId = -1;
                }
            }
        } else if (event instanceof KeyEvent) {
            KeyEvent keyEvent = (KeyEvent) event;
            if (keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4) {
                flag = 256;
            }
        }
        this.mOpFlags |= flag;
    }

    public void populateMeasureCost(long cost, View view, String reason) {
        this.mMeasureTimeConsume += cost;
        if (this.mJankTrackerEnable && cost >= THRESHOLD_OF_UX_LOADING_SLOW) {
            OplusFrameworkStatsLog.write(100083, System.currentTimeMillis(), "uxMeasureTime", cost, view.getClass().getSimpleName(), reason, OplusActivityThreadExtImpl.getPid());
        }
    }

    public void populateLayoutCost(long cost, View view) {
        this.mLayoutTimeConsume += cost;
        if (this.mJankTrackerEnable && cost >= THRESHOLD_OF_UX_LOADING_SLOW) {
            OplusFrameworkStatsLog.write(100083, System.currentTimeMillis(), "uxLayoutTime", cost, view.getClass().getSimpleName(), (String) null, OplusActivityThreadExtImpl.getPid());
        }
    }

    public void windowFocusChangedBegin(boolean hasWindowFocus) {
        this.mFocusBeginTime = System.nanoTime();
    }

    public void windowFocusChangedEnd() {
        this.mFocusChangeCostTime = System.nanoTime() - this.mFocusBeginTime;
    }

    public void markDrawingCacheFlag() {
        this.mOpFlags |= 32;
    }

    public void markPerformClickFlag() {
        this.mOpFlags |= OplusWifiManager.OPLUS_WIFI_FEATURE_NETSHARE;
    }

    public void markRelayout() {
        this.mRelayoutCount++;
    }

    public void markDrawStart() {
        this.mDrawCount++;
    }

    public void markUpdateViewTreeDisplayListEnd(View view) {
        DynamicFrameRateManagerImpl.getInstance().onViewDraw(view);
    }

    public void syncViewCount(int viewCount) {
        this.mViewCount = viewCount;
    }

    public void resetFrameCount() {
        resetLaunchCount();
        this.mOpFlags = 0L;
        this.mFocusChangeCostTime = 0L;
        this.mInputEventTime = 0L;
        this.mInputProcessTime = 0L;
        this.mMeasureTimeConsume = 0L;
        this.mLayoutTimeConsume = 0L;
        this.mRelayoutCount = 0;
        this.mViewCount = 0;
        this.mDrawCount = 0;
        this.mShowSoftInputTime = 0L;
        JankFactorTracker.getInstance().stopTracker();
    }

    private void resetLaunchCount() {
        if (this.mDrawCount > 0) {
            this.mActivityLaunchTime = 0L;
            this.mActivityResumeTime = 0L;
            this.mActivityPauseStartTime = 0L;
            this.mActivityPauseEndTime = 0L;
            this.mPauseLifecycleEndTime = 0L;
        }
    }

    public void populateAndResetFrameInfo(long[] frameInfoArray, boolean appVisible) {
        if (!this.mJankTrackerEnable) {
            return;
        }
        updateFlingScene();
        if (appVisible) {
            this.mOpFlags |= 2;
        }
        if (this.mPauseLifecycleEndTime != 0) {
            this.mOpFlags |= OplusWifiManager.OPLUS_WIFI_FEATURE_Passpoint;
        }
        if (this.mActivityLaunchTime != 0) {
            this.mOpFlags |= 512;
        }
        if (this.mActivityResumeTime != 0) {
            this.mOpFlags |= OplusWifiManager.OPLUS_WIFI_FEATURE_IOTConnect;
        }
        if (this.mShowSoftInputTime != 0) {
            this.mOpFlags |= OplusWifiManager.OPLUS_WIFI_FEATURE_NOT_SUPPORT_AUTO_CHANGE;
        }
        frameInfoArray[0] = this.mOpFlags;
        frameInfoArray[1] = JankFactorTracker.getInstance().getTextureDestroyedTime();
        frameInfoArray[2] = this.mFocusChangeCostTime;
        frameInfoArray[3] = this.mInputEventTime;
        frameInfoArray[4] = this.mInputProcessTime;
        frameInfoArray[5] = this.mScrollState;
        frameInfoArray[6] = this.mMeasureTimeConsume;
        frameInfoArray[7] = this.mLayoutTimeConsume;
        frameInfoArray[8] = this.mRelayoutCount;
        frameInfoArray[9] = JankFactorTracker.getInstance().getBinderTime();
        frameInfoArray[10] = this.mDrawCount;
        frameInfoArray[11] = this.mActivityLaunchTime;
        frameInfoArray[12] = this.mActivityResumeTime;
        frameInfoArray[13] = this.mActivityPauseStartTime;
        frameInfoArray[14] = this.mActivityPauseEndTime;
        frameInfoArray[15] = this.mPauseLifecycleEndTime;
        frameInfoArray[16] = this.mJankManager.getSceneType();
        frameInfoArray[17] = this.mJankManager.getScene();
        frameInfoArray[18] = this.mJankManager.getScenePolicy();
        frameInfoArray[19] = this.mShowSoftInputTime != 0 ? this.mShowSoftInputTime : this.mJankManager.getSceneBeginTime();
        frameInfoArray[20] = this.mJankManager.getLatencyThresholdNs();
        frameInfoArray[21] = this.mJankManager.getSkippedFrameThreshold();
        frameInfoArray[22] = this.mJankManager.getSkippedFrame();
        if (DEBUG_LOG) {
            Trace.traceBegin(8L, "binder:" + JankFactorTracker.getInstance().getBinderTime() + " vd:" + JankFactorTracker.getInstance().getTextureDestroyedTime() + " scrollStage:" + this.mScrollState + " input:" + this.mInputEventTime + " inputProcess:" + this.mInputProcessTime + " re:" + this.mRelayoutCount + " Scroll:" + this.mScrOptController.isFling() + " flingState:" + getFlingState() + " drawCount:" + this.mDrawCount + " launch:" + this.mActivityLaunchTime + " ru:" + this.mActivityResumeTime + " p1:" + this.mActivityPauseStartTime + " p2:" + this.mActivityPauseEndTime + " p3:" + this.mPauseLifecycleEndTime + " vs:" + appVisible + " isLa:" + (this.mOpFlags & OplusWifiManager.OPLUS_WIFI_FEATURE_IOTConnect) + " isPa:" + (this.mOpFlags & OplusWifiManager.OPLUS_WIFI_FEATURE_Passpoint) + " st:" + this.mJankManager.getSceneType() + " sc:" + this.mJankManager.getScene() + " sl:" + this.mJankManager.getLatencyThresholdNs() + " sft:" + this.mJankManager.getSkippedFrameThreshold() + " sf:" + this.mJankManager.getSkippedFrame() + " ime:" + this.mShowSoftInputTime + " Enable:" + this.mJankTrackerEnable + " Flag:" + this.mOpFlags);
            Trace.traceEnd(8L);
        }
        JankFactorTracker.getInstance().endTracker();
    }

    private long getFlingState() {
        if (this.mScrOptController.isFling()) {
            return 1L;
        }
        return this.mScrollState;
    }

    public void setLifecycleState(int state, boolean haveOnCreate, long activityLaunchTime, long activityResumeTime, long activityPauseTime) {
        switch (state) {
            case 3:
                this.mActivityLaunchTime = activityLaunchTime;
                this.mActivityResumeTime = activityResumeTime;
                this.mOpFlags |= OplusWifiManager.OPLUS_WIFI_FEATURE_IOTConnect;
                if (haveOnCreate) {
                    this.mOpFlags |= 512;
                    return;
                }
                return;
            case 4:
                this.mActivityPauseStartTime = activityPauseTime;
                this.mActivityPauseEndTime = System.nanoTime();
                this.mOpFlags |= OplusWifiManager.OPLUS_WIFI_FEATURE_Passpoint;
                return;
            default:
                return;
        }
    }

    public void makePauseActivityEnd() {
        this.mPauseLifecycleEndTime = System.nanoTime();
    }

    public void showSoftInput(boolean fromIme) {
        if (DEBUG_LOG) {
            Trace.traceCounter(8L, "showSoftInput", fromIme ? 1 : 2);
        }
        if (fromIme) {
            this.mShowSoftInputTime = System.nanoTime();
            this.mJankTrackerEnable = true;
        } else {
            this.mCallShowSoftInputTime = System.nanoTime();
        }
    }

    public void hideSoftInput(boolean fromIme) {
        if (DEBUG_LOG) {
            Trace.traceCounter(8L, "hideSoftInput", 1);
        }
        if (fromIme) {
            this.mJankTrackerEnable = false;
        }
    }

    public void showInsetAnim(int types, boolean fromIme) {
        if (fromIme && types == 8 && this.mCallShowSoftInputTime != 0) {
            long preImeTime = System.nanoTime() - this.mCallShowSoftInputTime;
            this.mCallShowSoftInputTime = 0L;
            this.mPreShowInputJankCount++;
            if (preImeTime > 600000000) {
                Trace.traceCounter(8L, "slow_show_ime", 1);
                OplusFrameworkStatsLog.write(100026, System.currentTimeMillis(), "pre_show_ime_time", OplusActivityThreadExtImpl.getPid(), Process.myTid(), preImeTime, this.mPreShowInputJankCount);
                this.mPreShowInputJankCount = 0L;
            }
        }
    }

    public void onAnimationStart(boolean needsEarlyWakeup, long duration) {
        if (needsEarlyWakeup && duration > 0) {
            this.mTaskAnimStarted = true;
            this.mTaskAnimJankInterval = this.mFrameIntervalNanos * (this.mFrameIntervalNanos >= DEFAULT_FRAME_INTERVAL ? SCROLL_STATE_OVER_UP : 4L);
            long currentTimeStamp = System.nanoTime();
            this.mTaskAnimStartTimeStamp = this.mTaskAnimJankInterval + currentTimeStamp;
            this.mTaskAnimEndTimeStamp = ((1000000 * duration) + currentTimeStamp) - this.mTaskAnimJankInterval;
            this.mJankManager.ssAnimSceneBegin(null, 1, IJankManager.SsAnimScene.TASK_OPERATION_ANIMATION_DESC, this.mTaskAnimJankInterval, 0);
        }
    }

    public void dumpAnimationDropInfo(long startNanos) {
        if (this.mIsSFChoregrapher && this.mTaskAnimStarted) {
            long currentTime = System.nanoTime();
            if (currentTime >= this.mTaskAnimStartTimeStamp && currentTime < this.mTaskAnimEndTimeStamp) {
                this.mJankManager.flushFrame(1, this.mFrameIntervalNanos, currentTime - startNanos);
            }
        }
    }

    public void onAnimationEnd(boolean needsEarlyWakeup) {
        if (needsEarlyWakeup) {
            this.mJankManager.ssAnimSceneEnd(1);
            this.mTaskAnimStarted = false;
        }
    }

    public void setScheduleVsync() {
        JankFactorTracker.getInstance().setScheduleVsync();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class GfxFrameInfo {
        private static final int ACTIVITY_PAUSE_END_TIME = 14;
        private static final int APP_SCENE = 17;
        private static final int APP_SCENE_TYPE = 16;
        private static final int BINDER_TIME = 9;
        private static final int DRAW_COUNT = 10;
        private static final long FLAG_ACTIVITY_CREATE = 512;
        private static final long FLAG_ACTIVITY_PAUSE = 2048;
        private static final long FLAG_ACTIVITY_RESUME = 1024;
        private static final long FLAG_BACK_DOWN_EVENT = 128;
        private static final long FLAG_BACK_UP_EVENT = 256;
        private static final long FLAG_BUILD_DRAW_CACHE = 32;
        private static final long FLAG_DOWN_FRAME = 4;
        private static final long FLAG_FLING_STATE = 64;
        private static final long FLAG_IME_SHOW = 8192;
        private static final long FLAG_JANK_TRACKER_ENABLE = 2;
        private static final long FLAG_MOVE_FRAME = 8;
        private static final long FLAG_PERFORM_CLICK = 4096;
        private static final long FLAG_UP_FRAME = 16;
        private static final int FLING_STATE = 5;
        private static final int FOCUS_CHANGE_TIME = 2;
        private static final int INPUT_EVENT_TIME = 3;
        private static final int INPUT_PROCESS_TIME = 4;
        private static final int LATENCY_THRESHOLD = 20;
        private static final int LAUNCH_START_TIME = 11;
        private static final int LAYOUT_TIME_CONSUME = 7;
        private static final int MEASURE_TIME_CONSUME = 6;
        private static final int OP_FLAGS = 0;
        private static final int PAUSE_END_TIME = 15;
        private static final int PAUSE_START_TIME = 13;
        private static final int RELAYOUT_COUNT = 8;
        private static final int RESUME_START_TIME = 12;
        private static final int SCENE_BEGIN_TIME = 19;
        private static final int SCENE_POLICY = 18;
        private static final int SKIPPED_FRAME = 22;
        private static final int SKIPPED_FRAME_THRESHOLD = 21;
        private static final int VIEW_DETACH_TIME = 1;

        private GfxFrameInfo() {
        }
    }

    public void onEventHandled() {
        this.mHasInput = true;
    }

    public void onScrollChanged() {
        this.mOnScrollChanged = true;
    }

    public void onStartVideoScroll() {
        this.mVideoScroll = true;
        this.mSceneInfo.reset();
        this.mSceneInfo.initBasicInfo(null, 2, IJankManager.SceneIndex.VIDEO_SLIDE.getValue(), IJankManager.SceneDescription.VIDEO_SLIDE.getDescription());
        this.mSceneInfo.updateThreshold(0L, 0L, 0, 0L, SKIPPED_FRAME_FOR_VIDEO, 160L);
        JankManager.getInstance().gfxSceneBegin(null, this.mSceneInfo);
    }

    public void onFinishVideoScroll() {
        if (this.mVideoScroll) {
            JankManager.getInstance().gfxSceneEnd(null, IJankManager.SceneIndex.VIDEO_SLIDE.getValue());
            this.mVideoScroll = false;
        }
    }

    private void updateFlingScene() {
        if (!this.mIsWechatPkg) {
            return;
        }
        if (!this.mHasInput && this.mOnScrollChanged) {
            this.mFlingState = true;
            if (this.mFlingState != this.mLastFlingState) {
                this.mSceneInfo.reset();
                this.mSceneInfo.initBasicInfo(null, 2, IJankManager.SceneIndex.LIST_VIEW_SLIDE.getValue(), IJankManager.SceneDescription.LIST_VIEW_SLIDE.getDescription());
                this.mSceneInfo.updateThreshold(0L, 0L, 0, 0L, SKIPPED_FRAME_FOR_LIST_VIEW, 160L);
                JankManager.getInstance().gfxSceneBegin(null, this.mSceneInfo);
            }
        } else {
            this.mFlingState = false;
            if (this.mFlingState != this.mLastFlingState) {
                JankManager.getInstance().gfxSceneEnd(null, IJankManager.SceneIndex.LIST_VIEW_SLIDE.getValue());
            }
        }
        this.mLastFlingState = this.mFlingState;
        this.mHasInput = false;
        this.mOnScrollChanged = false;
        this.mFlingState = false;
    }

    public boolean hasPendingFramerateChange() {
        return this.mHasPendingFramerateChange;
    }

    public void handlePendingFramerateChange(long startNanos) {
        if (this.mScrOptController != null && this.mScrOptController.getFrameTimeNanos() - 500000 <= startNanos) {
            this.mHasPendingFramerateChange = false;
            if (this.mADFRController == null) {
                this.mADFRController = DynamicFrameRateController.getInstance();
            }
            this.mADFRController.handlePendingFramerateChange();
            this.mAfterPendingFramerateChangeCount = 2;
            DynamicFrameRateManagerImpl.getInstance().onDoFrameFinish();
        }
    }

    private boolean isPreDrawFramerate(long frameIntervalNanos) {
        return this.mADFRController == null || !this.mADFRController.isEnable() || frameIntervalNanos - 500000 < this.mFrameRateThresholdInterval;
    }

    public String markOnVsync(DisplayEventReceiver.VsyncEventData vsyncEventData, long timestampNanos, long lastFrameTimeNanos) {
        return getViewDebugManager().markOnVsync(vsyncEventData, timestampNanos, lastFrameTimeNanos);
    }

    public String markOnDoframe(DisplayEventReceiver.VsyncEventData vsyncEventData, long timestampNanos, long lastFrameTimeNanos) {
        return getViewDebugManager().markOnDoframe(vsyncEventData, timestampNanos, lastFrameTimeNanos);
    }

    public IOplusViewDebugManager getViewDebugManager() {
        return (IOplusViewDebugManager) OplusFeatureCache.getOrCreate(IOplusViewDebugManager.mDefault, new Object[0]);
    }

    public void setAnimating(boolean animating) {
        if (StrictMode.isPerfMonitorEnable()) {
            StrictMode.mStrictModeExt.setAnimating(animating);
        }
    }

    public void dispatchVsyncData(long timestampNanos, DisplayEventReceiver.VsyncEventData vsyncEventData) {
        try {
            synchronized (this) {
                for (int i = 0; i < this.mVsyncCallbacks.size(); i++) {
                    this.mVsyncCallbacks.get(i).onVsync(timestampNanos, vsyncEventData.preferredFrameTimeline().vsyncId);
                }
            }
        } catch (Exception e) {
            Log.e("ChoreographerExtImpl", "Failed to dispatch oplus Vsync data");
        }
    }

    public void addOplusVsyncCallback(Object object) {
        if (object instanceof OplusChoreographerHelper.IOplusVsyncCallback) {
            OplusChoreographerHelper.IOplusVsyncCallback callback = (OplusChoreographerHelper.IOplusVsyncCallback) object;
            synchronized (this) {
                this.mVsyncCallbacks.add(callback);
            }
        }
    }

    public void removeOplusVsyncCallback(Object object) {
        if (object instanceof OplusChoreographerHelper.IOplusVsyncCallback) {
            OplusChoreographerHelper.IOplusVsyncCallback callback = (OplusChoreographerHelper.IOplusVsyncCallback) object;
            synchronized (this) {
                if (this.mVsyncCallbacks.contains(callback)) {
                    this.mVsyncCallbacks.remove(callback);
                }
            }
        }
    }
}
