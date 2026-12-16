package com.mediatek.boostfwk.policy.refreshrate;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.Window;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.scenario.refreshrate.EventScenario;
import com.mediatek.boostfwk.scenario.refreshrate.RefreshRateScenario;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.boostfwk.utils.Util;
import dalvik.system.PathClassLoader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class RefreshRatePolicy {
    private static final int DEFAULT_FRAME_ID = 0;
    private static final int DEFAULT_MIN_REFRESHRATE_CHANGE_VALUE = 1000;
    private static final float FLING_STOP_PROGRESS_THRESHOLED = 0.99f;
    private static final int IDLE_DELAY_TIME = 2000;
    private static final int INVALID_FRAME_ID = -1;
    private static final int LIST_FINISH_THRESHOLED = 150;
    private static final int LIST_STATE_FLING_FINISH = 2;
    private static final int LIST_STATE_FLING_START = 0;
    private static final int LIST_STATE_FLING_UPDATE = 1;
    private static final int LIST_STATE_SCROLLER_INIT = 3;
    private static final int MIN_REFRESH_RATE_SUPPORT_IN_FLING = 60;
    private static final float MIN_VELOCITY = 1.0f;
    private static final int MOTION_EVENT_ACTION_DEFAULT = -1;
    private static final int MOTION_EVENT_ACTION_DOWN = 0;
    private static final int MOTION_EVENT_ACTION_MOVE = 1;
    private static final int MOTION_EVENT_ACTION_UP = 2;
    private static final int MSG_ENTER_IDLE = 0;
    private static final int REFRESH_RATE_IDLE = 1000;
    private static final int REFRESH_RATE_TOUCH_SCROLL_DOWN = 1001;
    private static final int REFRESH_RATE_TOUCH_SCROLL_UP = 1000;
    private static final int SCENARIO_ACTION_DEFAULT = 0;
    private static final int SCENARIO_ACTION_HIDE = 2;
    private static final int SCENARIO_ACTION_SHOW = 1;
    private static final int SCENARIO_TYPE_DEFAULT = 0;
    private static final int SCENARIO_TYPE_FRAMEID = 3;
    private static final int SCENARIO_TYPE_IME = 1;
    private static final int SCENARIO_TYPE_VOICE = 2;
    private static final String TAG = "M-ProMotion";
    private static final int TOUCH_SCROLL_STATE_HIGH_SPEED = 0;
    private static final int TOUCH_SCROLL_STATE_INVALID_SPEED = -1;
    private static final int TOUCH_SCROLL_STATE_LOW_SPEED = 1;
    private static ArrayList<VariableRefreshRateListener> mRefreshRateListeners = new ArrayList<>(8);
    private PathClassLoader mClassLoader;
    private ArrayList<Float> mFlingRefreshRateChangeGap;
    private ArrayList<Float> mFlingRefreshRateTimeOffset;
    private ArrayList<Float> mFlingRefreshRateVsyncTime;
    private int mFlingSupportRefreshRateCount;
    private ArrayList<Integer> mFlingSupportedRefreshRate;
    private ArrayList<Float> mFlingVelocityThreshhold;
    private WeakReference<Window> mImeWindow;
    private float mLastTouchMovePointerY;
    private RefreshRateInfo mRefreshRateInfo;
    private int mSplinePositionCount;
    private float mTouchDownPointerY;
    private WorkerHandler mWorkerHandler;
    private RefreshRateScenario mActiveRefreshScenario = null;
    private EventScenario mActiveReEventScenario = null;
    private boolean mIsDataInited = false;
    private boolean mMSyncSupportedByProcess = true;
    private IRefreshRateEx mRefreshRatePolicyExt = null;
    private int mTouchScrollSpeed = 0;
    private long mLastRefreshChangeTime = 0;
    private int mCurrentTouchState = -1;
    private boolean mIsRealTouchMove = false;
    private boolean mIsTouchDownToBeHandled = false;
    private boolean mIsTouchUpToBeHandled = false;
    private VelocityTracker mVelocityTracker = null;
    private long mTouchDownTime = 0;
    private long mTouchDuration = 0;
    private boolean mMarkRefreshRateChange = false;
    private int mLowSpeedRefreshRateIndex = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public interface VariableRefreshRateListener {
        void onVariableRefreshRateChanged(int i);
    }

    public static void registerVariableRefreshRateListener(VariableRefreshRateListener listener) {
        if (listener == null) {
            return;
        }
        mRefreshRateListeners.add(listener);
    }

    public static void unregisterVariableRefreshRateListener(VariableRefreshRateListener listener) {
        if (listener == null) {
            return;
        }
        mRefreshRateListeners.remove(listener);
    }

    private static synchronized void notifyRefreshRateChangedIfNeeded(int refreshRate) {
        synchronized (RefreshRatePolicy.class) {
            Iterator<VariableRefreshRateListener> it = mRefreshRateListeners.iterator();
            while (it.hasNext()) {
                VariableRefreshRateListener listener = it.next();
                listener.onVariableRefreshRateChanged(refreshRate);
            }
        }
    }

    public RefreshRatePolicy() {
        this.mRefreshRateInfo = null;
        this.mWorkerHandler = null;
        this.mRefreshRateInfo = new RefreshRateInfo();
        registerActivityListener();
        this.mWorkerHandler = new WorkerHandler(Looper.getMainLooper());
    }

    public void registerActivityListener() {
        ActivityInfo.getInstance().registerActivityListener(new ActivityInfo.ActivityChangeListener() { // from class: com.mediatek.boostfwk.policy.refreshrate.RefreshRatePolicy.1
            @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
            public void onChange(Context c) {
                LogUtil.mLogd(RefreshRatePolicy.TAG, "Activity Changed");
                if (!RefreshRatePolicy.this.mMSyncSupportedByProcess || c == null || !(c instanceof Activity)) {
                    return;
                }
                RefreshRatePolicy.this.mRefreshRateInfo.updateCurrentActivityName(c);
                if (!RefreshRatePolicy.this.mRefreshRateInfo.isSameActivity(c)) {
                    LogUtil.mLogd(RefreshRatePolicy.TAG, "Not same activity, Clear context info");
                    RefreshRatePolicy.this.mActiveRefreshScenario = null;
                    RefreshRatePolicy.this.mActiveReEventScenario = null;
                    if (RefreshRatePolicy.this.mVelocityTracker != null) {
                        RefreshRatePolicy.this.mVelocityTracker.recycle();
                        RefreshRatePolicy.this.mVelocityTracker = null;
                    }
                }
                if (RefreshRatePolicy.this.mIsDataInited) {
                    return;
                }
                RefreshRatePolicy.this.mRefreshRateInfo.initHardwareSupportRefreshRate(c);
                RefreshRatePolicy.this.mRefreshRateInfo.initMSync3SupportRefreshRate();
                RefreshRatePolicy.this.mRefreshRateInfo.initPackageInfo(c);
                RefreshRatePolicy.this.mFlingSupportedRefreshRate = RefreshRatePolicy.this.mRefreshRateInfo.getFlingSupportedRefreshRate();
                RefreshRatePolicy.this.mFlingRefreshRateChangeGap = RefreshRatePolicy.this.mRefreshRateInfo.getFlingRefreshRateChangeGap();
                RefreshRatePolicy.this.mFlingRefreshRateTimeOffset = RefreshRatePolicy.this.mRefreshRateInfo.getFlingRefreshRateTimeOffset();
                RefreshRatePolicy.this.mFlingSupportRefreshRateCount = RefreshRatePolicy.this.mRefreshRateInfo.getFlingSupportedRefreshRateCount();
                RefreshRatePolicy.this.mFlingRefreshRateVsyncTime = RefreshRatePolicy.this.mRefreshRateInfo.getFlingRefreshRateVSyncTime();
                RefreshRatePolicy.this.mFlingVelocityThreshhold = RefreshRatePolicy.this.mRefreshRateInfo.getFlingVelocityThreshhold();
                RefreshRatePolicy.this.mLowSpeedRefreshRateIndex = RefreshRatePolicy.this.mFlingSupportedRefreshRate.indexOf(Integer.valueOf(RefreshRatePolicy.this.mRefreshRateInfo.getSlowScrollRefreshRate()));
                try {
                    RefreshRatePolicy.this.mClassLoader = new PathClassLoader("/system/framework/msync-lib.jar", c.getClassLoader());
                    Class<?> clazz = Class.forName("com.mediatek.msync.RefreshRatePolicyExt", false, RefreshRatePolicy.this.mClassLoader);
                    RefreshRatePolicy.this.mRefreshRatePolicyExt = (IRefreshRateEx) clazz.getConstructor(new Class[0]).newInstance(new Object[0]);
                    if (RefreshRatePolicy.this.mRefreshRatePolicyExt != null) {
                        RefreshRatePolicy.this.mRefreshRatePolicyExt.setVeloctiyThreshhold(RefreshRatePolicy.this.mFlingVelocityThreshhold);
                    }
                } catch (Exception e) {
                    LogUtil.mLoge(RefreshRatePolicy.TAG, "msync-lib.jar not exits");
                }
                RefreshRatePolicy.this.mIsDataInited = true;
            }

            @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
            public void onActivityPaused(Context c) {
                if (RefreshRatePolicy.this.mActiveRefreshScenario != null) {
                    LogUtil.mLogd(RefreshRatePolicy.TAG, "onActivityPaused");
                    RefreshRatePolicy.this.mActiveRefreshScenario.setActivityStopped(true);
                    if (RefreshRatePolicy.this.checkIfActivityStopped(RefreshRatePolicy.this.mActiveRefreshScenario)) {
                        LogUtil.mLogd(RefreshRatePolicy.TAG, "Activity paused , Disable msync while flinging");
                    }
                }
            }
        });
    }

    public void setVeriableRefreshRateSupported(boolean isSupport) {
        this.mMSyncSupportedByProcess = isSupport;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public class WorkerHandler extends Handler {
        WorkerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 0:
                    if (RefreshRatePolicy.this.mActiveRefreshScenario != null) {
                        RefreshRatePolicy.this.updateRefreshRateWhenFling(Config.TOUCH_HINT_DURATION_DEFAULT, RefreshRatePolicy.this.mActiveRefreshScenario);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public void dispatchScenario(RefreshRateScenario refreshRateScenario) {
        int action = refreshRateScenario.getScenarioAction();
        LogUtil.traceBeginAndMLogd(TAG, "Dispatch Scenario Action =" + action);
        switch (action) {
            case 0:
                if (this.mIsDataInited) {
                    onListFlingStart(refreshRateScenario);
                    break;
                } else {
                    return;
                }
            case 1:
                if (this.mIsDataInited) {
                    if (this.mRefreshRateInfo.getIsCustomerFlingPolicy()) {
                        onListFlingUpdateWithCustomerPolicy(refreshRateScenario);
                        break;
                    } else {
                        onListFlingUpdate(refreshRateScenario);
                        break;
                    }
                } else {
                    return;
                }
            case 2:
                if (this.mIsDataInited) {
                    onListFlingFinished(refreshRateScenario);
                    break;
                } else {
                    return;
                }
            case 3:
                onListScrollerInit(refreshRateScenario);
                break;
        }
        LogUtil.traceEnd();
    }

    public void dispatchEvent(EventScenario eventScenario) {
        int action = eventScenario.getScenarioAction();
        LogUtil.traceBeginAndMLogd(TAG, "Dispatch View Event Action = " + action);
        switch (action) {
            case 0:
            case 1:
                onViewEventUpdate(eventScenario);
                eventScenario.setVariableRefreshRateEnabled(true);
                break;
        }
        LogUtil.traceEnd();
    }

    private void onListScrollerInit(RefreshRateScenario refreshRateScenario) {
        refreshRateScenario.setCurrentFlingState(3).setVariableRefreshRateEnabled(Config.isVariableRefreshRateSupported()).setSmoothFlingEnabled(Config.isMSync3SmoothFlingEnabled()).setListScrollStateListening(true).setFlingRefreshRateChangeTimeOffset(this.mFlingRefreshRateTimeOffset).setFlingRefreshRateVSyncTime(this.mFlingRefreshRateVsyncTime);
        LogUtil.mLogd(TAG, "onListScrollerInit action = SCROLL_INIT");
    }

    private void onListFlingStart(RefreshRateScenario refreshRateScenario) {
        LogUtil.mLogi(TAG, "List fling start");
        if (this.mActiveRefreshScenario != null) {
            this.mActiveRefreshScenario.setRefreshRateChangeEnabledWhenFling(false);
            this.mWorkerHandler.removeMessages(0);
        }
        if (Config.isMSync3SmoothFlingEnabled() && this.mRefreshRatePolicyExt != null) {
            refreshRateScenario.setRealSplinePosition(this.mRefreshRatePolicyExt.getSmoothFlingSplinePosition());
            this.mSplinePositionCount = this.mRefreshRatePolicyExt.getSmoothFlingSplinePositionCount();
        } else {
            refreshRateScenario.setRealSplinePosition(refreshRateScenario.getOriginalSplinePosition());
            this.mSplinePositionCount = refreshRateScenario.getOriginalSplinePosition().length - 1;
        }
        this.mActiveRefreshScenario = refreshRateScenario;
        float velocity = refreshRateScenario.getCurrentVelocity();
        refreshRateScenario.setCurrentFlingState(0).resetTotalOffsetTime().setRefreshRateChangeNotFinish(false).setIsChangingRefreshRate(false);
        if (this.mActiveReEventScenario != null) {
            this.mActiveReEventScenario.setIsMarked(false);
        }
        int touchScrollState = getTouchScrollState();
        int velocityIndex = calculateRefreshRateIndex(Math.abs(velocity), this.mLowSpeedRefreshRateIndex);
        int refreshrateIndex = velocityIndex < touchScrollState ? velocityIndex : touchScrollState;
        int refreshRateByTouch = 0;
        if (touchScrollState != -1) {
            refreshRateByTouch = this.mFlingSupportedRefreshRate.get(refreshrateIndex).intValue();
        }
        if (touchScrollState == -1 || Math.abs(velocity) < 1000.0f || refreshRateByTouch <= MIN_REFRESH_RATE_SUPPORT_IN_FLING) {
            refreshRateScenario.setRefreshRateChangeEnabledWhenFling(false);
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "Do igonre refresh rate change when fling  touchScrollState = " + touchScrollState + ", velocity = " + velocity + ", refreshRateByTouch = " + refreshRateByTouch);
            }
        } else {
            refreshRateScenario.setFlingRefreshRateChangeIndex(refreshrateIndex).setCurrentRefreshrate(refreshRateByTouch).setRefreshRateChangeEnabledWhenFling(true);
            boostToMaxRefreshRate(refreshRateScenario, refreshRateByTouch);
            notifyRefreshRateChangedIfNeeded(refreshRateByTouch);
            if (this.mRefreshRateInfo.getIsCustomerFlingPolicy()) {
                refreshRateScenario.setCurrentDeltaTime(this.mFlingRefreshRateTimeOffset.get(refreshRateScenario.getFlingRefreshRateChangeIndex()).doubleValue()).setDistanceCoef(0.0f);
            }
        }
        if (isPipModeOrMultiWindowMode(refreshRateScenario.getScenarioContext())) {
            refreshRateScenario.setRefreshRateChangeEnabledWhenFling(false);
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "PIP Mode or MultiWindow Mode");
            }
        }
        if (velocity != 0.0f && !this.mRefreshRateInfo.getIsCustomerFlingPolicy()) {
            refreshRateScenario.setCurrentVelocity(adjustVelocity(velocity));
            if (this.mRefreshRatePolicyExt != null) {
                int splineDuration = this.mRefreshRatePolicyExt.getSplineFlingDuration(this.mRefreshRateInfo.getInflextion(), refreshRateScenario.getCurrentVelocity(), refreshRateScenario.getFlingFriction(), refreshRateScenario.getPhysicalCoeff(), this.mRefreshRateInfo.getMaximumVelocity(), this.mSplinePositionCount, refreshRateScenario.getRealSplinePosition(), Config.isMSync3SmoothFlingEnabled());
                Double splineFlingDistance = Double.valueOf(this.mRefreshRatePolicyExt.getSplineFlingDistance(this.mRefreshRateInfo.getInflextion(), refreshRateScenario.getCurrentVelocity(), refreshRateScenario.getFlingFriction(), refreshRateScenario.getPhysicalCoeff(), this.mRefreshRateInfo.getMaximumVelocity(), this.mSplinePositionCount, refreshRateScenario.getRealSplinePosition(), Config.isMSync3SmoothFlingEnabled()));
                int splineDistance = (int) (splineFlingDistance.doubleValue() * Math.signum(velocity));
                refreshRateScenario.setSplineDuration(splineDuration).setSplineFlingDistance(splineFlingDistance.doubleValue()).setSplineDistance(splineDistance).setDistanceCoef(0.0f);
                if (LogUtil.DEBUG) {
                    LogUtil.traceAndMLogd(TAG, "FLING START splineDuration = " + splineDuration + " splineDistance =" + splineDistance + " velocity = " + velocity);
                    refreshRateScenario.setLastCurrentTime(0L);
                }
            }
        }
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "onListFlingStart action = FLING_START velocity = " + velocity + " mSplineDuration = " + refreshRateScenario.getSplineDuration() + " mSplineFlingDistance = " + refreshRateScenario.getSplineFlingDistance() + " mSplineDistance = " + refreshRateScenario.getSplineDistance() + " isEnabled = " + refreshRateScenario.getRefreshRateChangeEnabledWhenFling());
        }
    }

    private int calculateRefreshRateIndex(float velocity, int lowSpeedRefreshRateIndex) {
        int count = this.mFlingVelocityThreshhold.size();
        int i = 0;
        while (i < count) {
            if (velocity > this.mFlingVelocityThreshhold.get(i).floatValue()) {
                return i > lowSpeedRefreshRateIndex ? lowSpeedRefreshRateIndex : i;
            }
            i++;
        }
        return lowSpeedRefreshRateIndex;
    }

    private boolean isPipModeOrMultiWindowMode(Context Context) {
        Activity activity = (Activity) Context;
        if (activity != null) {
            return activity.isInMultiWindowMode() || activity.isInPictureInPictureMode();
        }
        return false;
    }

    private float adjustVelocity(float velocity) {
        long touchScrollTime = SystemClock.uptimeMillis() - this.mTouchDownTime;
        float deltaY = this.mTouchDownPointerY - this.mLastTouchMovePointerY;
        float deltaV = velocity / ((deltaY / ((float) touchScrollTime)) * 1000.0f);
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "adjustVelocity  velocity = " + velocity + " touchScrollTime = " + touchScrollTime + " deltaY = " + deltaY + " result = " + deltaV);
        }
        if (touchScrollTime >= 200 || Math.abs(deltaY) >= 400.0f || Math.abs(deltaV) <= 2.5d) {
            return velocity;
        }
        float newVelocity = ((float) ((deltaY / ((float) touchScrollTime)) * 1000.0f * 2.5d)) * Math.signum(velocity);
        return newVelocity;
    }

    private void onListFlingUpdateWithCustomerPolicy(RefreshRateScenario refreshRateScenario) {
        refreshRateScenario.setCurrentFlingState(1);
        double currentDistance = refreshRateScenario.getCurrentDistance();
        double currentDeltaDistance = refreshRateScenario.getCurrentDeltaDistance();
        int flingRefreshRateChangeIndex = refreshRateScenario.getFlingRefreshRateChangeIndex();
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "onListFlingUpdateWithCustomerPolicy  currentDistance = " + currentDistance + " currentDeltaDistance = " + currentDeltaDistance);
        }
        if (!refreshRateScenario.getRefreshRateChangeEnabledWhenFling() || flingRefreshRateChangeIndex >= this.mFlingSupportRefreshRateCount - 1) {
            return;
        }
        if (hasVideoWhenFlingUpdate(refreshRateScenario, flingRefreshRateChangeIndex)) {
            return;
        }
        if (this.mRefreshRatePolicyExt != null && this.mRefreshRatePolicyExt.checkIfRefreshRateChangeNeeded(currentDistance, currentDeltaDistance, flingRefreshRateChangeIndex, this.mFlingSupportRefreshRateCount, this.mFlingRefreshRateChangeGap.get(flingRefreshRateChangeIndex).floatValue()) && updateRefreshRateWhenFling(this.mFlingSupportedRefreshRate.get(flingRefreshRateChangeIndex + 1).intValue(), refreshRateScenario)) {
            refreshRateScenario.setCurrentDeltaTime(this.mFlingRefreshRateTimeOffset.get(flingRefreshRateChangeIndex).doubleValue()).setIsChangingRefreshRate(true);
            notifyRefreshRateChangedIfNeeded(this.mFlingSupportedRefreshRate.get(flingRefreshRateChangeIndex + 1).intValue());
        }
        float distanceCoef = ((float) currentDistance) / refreshRateScenario.getSplineDistance();
        refreshRateScenario.setDistanceCoef(distanceCoef);
    }

    private void onListFlingUpdate(RefreshRateScenario refreshRateScenario) {
        float distanceCoef;
        float velocityCoef;
        int flingRefreshRateChangeIndex;
        RefreshRateScenario refreshRateScenario2;
        refreshRateScenario.setCurrentFlingState(1);
        long currentTime = refreshRateScenario.getCurrentTime();
        int splineDuration = refreshRateScenario.getSplineDuration();
        int splineDistance = refreshRateScenario.getSplineDistance();
        float[] realSplinePosition = refreshRateScenario.getRealSplinePosition();
        int flingRefreshRateChangeIndex2 = refreshRateScenario.getFlingRefreshRateChangeIndex();
        refreshRateScenario.getCurrentRefreshrate();
        if (refreshRateScenario.getRefreshRateChangeNotFinish() && !Config.isEnableFramePrefetcher()) {
            currentTime = adjustCurrentTime(refreshRateScenario);
        }
        float t = ((float) currentTime) / ((float) (splineDuration * 1000000));
        int index = (int) (this.mSplinePositionCount * t);
        if (index < this.mSplinePositionCount) {
            float t_inf = index / this.mSplinePositionCount;
            float t_sup = (index + 1) / this.mSplinePositionCount;
            float d_inf = realSplinePosition[index];
            float d_sup = realSplinePosition[index + 1];
            float velocityCoef2 = (d_sup - d_inf) / (t_sup - t_inf);
            float distanceCoef2 = d_inf + ((t - t_inf) * velocityCoef2);
            distanceCoef = distanceCoef2;
            velocityCoef = velocityCoef2;
        } else {
            distanceCoef = 1.0f;
            velocityCoef = 0.0f;
        }
        float distanceCoef3 = splineDistance;
        double currentDistance = distanceCoef3 * distanceCoef;
        float currentVelocity = ((splineDistance * velocityCoef) / splineDuration) * 1000.0f;
        double lastDistance = refreshRateScenario.getCurrentDistance();
        refreshRateScenario.setCurrentDistance(currentDistance).setCurrentVelocity(currentVelocity).setDistanceCoef(distanceCoef);
        if (!refreshRateScenario.getRefreshRateChangeEnabledWhenFling() || flingRefreshRateChangeIndex2 >= this.mFlingSupportRefreshRateCount - 1) {
            return;
        }
        if (!hasVideoWhenFlingUpdate(refreshRateScenario, flingRefreshRateChangeIndex2) && this.mRefreshRatePolicyExt != null) {
            double stepGap = this.mRefreshRatePolicyExt.calculateGap(currentTime, refreshRateScenario.getCurrentRefreshrate(), (int) Util.getRefreshRate(), this.mFlingSupportedRefreshRate.get(flingRefreshRateChangeIndex2).intValue(), this.mFlingRefreshRateVsyncTime.get(flingRefreshRateChangeIndex2).doubleValue(), this.mFlingRefreshRateTimeOffset.get(flingRefreshRateChangeIndex2).doubleValue(), splineDuration, splineDistance, this.mSplinePositionCount, realSplinePosition);
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd(TAG, "dis = " + currentDistance + " currentTime = " + currentTime + " deltaDistance =" + (currentDistance - lastDistance) + " deltaTime = " + (((float) (currentTime - refreshRateScenario.getLastCurrentTime())) / 1000000.0f) + " deltaGap = " + stepGap + " velocity = " + currentVelocity + " realVelocity = " + ((currentDistance - lastDistance) / (((float) (currentTime - refreshRateScenario.getLastCurrentTime())) / 1000000.0f)));
                flingRefreshRateChangeIndex = flingRefreshRateChangeIndex2;
                LogUtil.mLogd(TAG, "onListFlingUpdate stepGap = " + stepGap + " flingRefreshRateChangeIndex = " + flingRefreshRateChangeIndex);
                refreshRateScenario2 = refreshRateScenario;
                refreshRateScenario2.setLastCurrentTime(currentTime);
            } else {
                flingRefreshRateChangeIndex = flingRefreshRateChangeIndex2;
                refreshRateScenario2 = refreshRateScenario;
            }
            if (flingRefreshRateChangeIndex < this.mFlingSupportRefreshRateCount && stepGap <= this.mFlingRefreshRateChangeGap.get(flingRefreshRateChangeIndex).floatValue() && stepGap > 0.0d && updateRefreshRateWhenFling(this.mFlingSupportedRefreshRate.get(flingRefreshRateChangeIndex + 1).intValue(), refreshRateScenario2)) {
                refreshRateScenario2.setRefreshRateChangeNotFinish(true).setIsChangingRefreshRate(true);
                notifyRefreshRateChangedIfNeeded(refreshRateScenario.getCurrentRefreshrate());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkIfActivityStopped(RefreshRateScenario refreshRateScenario) {
        if (!refreshRateScenario.getRefreshRateChangeEnabledWhenFling()) {
            return false;
        }
        LogUtil.mLogd(TAG, "checkActivityStopped true");
        updateRefreshInternal(refreshRateScenario, Config.TOUCH_HINT_DURATION_DEFAULT, 0, 3);
        refreshRateScenario.setRefreshRateChangeEnabledWhenFling(false);
        return true;
    }

    private boolean hasVideoWhenFlingUpdate(RefreshRateScenario refreshRateScenario, int flingRefreshRateChangeIndex) {
        if (refreshRateScenario.hasVideo() && this.mFlingSupportedRefreshRate.get(flingRefreshRateChangeIndex + 1).intValue() < this.mRefreshRateInfo.getVideoFloorRefreshRate()) {
            LogUtil.mLogd(TAG, "List with video, min support refresh rate is " + this.mRefreshRateInfo.getVideoFloorRefreshRate());
            return true;
        }
        return false;
    }

    private long adjustCurrentTime(RefreshRateScenario refreshRateScenario) {
        int currentRefreshRate = refreshRateScenario.getCurrentRefreshrate();
        long currentTime = refreshRateScenario.getCurrentTime();
        long lastOriginTime = refreshRateScenario.getLastOriginTime();
        int flingRefreshRateChangeIndex = refreshRateScenario.getFlingRefreshRateChangeIndex();
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "adjustCurrentTime currentRefreshRate = " + currentRefreshRate + " currentTime = " + currentTime + " flingRefreshRateChangeIndex = " + flingRefreshRateChangeIndex + " mFlingSupportRefreshRateCount = " + this.mFlingSupportRefreshRateCount + " realRefreshRate = " + ((int) Util.getRefreshRate()));
        }
        if (flingRefreshRateChangeIndex >= this.mFlingSupportRefreshRateCount || flingRefreshRateChangeIndex - 1 < 0) {
            return currentTime;
        }
        float timeOffset = this.mFlingRefreshRateTimeOffset.get(flingRefreshRateChangeIndex - 1).floatValue();
        if (currentRefreshRate != ((int) Util.getRefreshRate()) && ((float) (currentTime - lastOriginTime)) < this.mFlingRefreshRateVsyncTime.get(flingRefreshRateChangeIndex).floatValue() - (timeOffset / 2.0f)) {
            refreshRateScenario.setCurrentOffsetTime(timeOffset);
            refreshRateScenario.increaseTotalOffsetTime(timeOffset);
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "realAdjustCurrentTime timeOffset  = " + timeOffset + " TotalOffsetTime = " + refreshRateScenario.getTotalOffsetTime());
            }
        } else {
            refreshRateScenario.setIsChangingRefreshRate(false);
        }
        refreshRateScenario.setLastOriginTime(currentTime);
        long currentTime2 = ((float) currentTime) + refreshRateScenario.getTotalOffsetTime();
        refreshRateScenario.setCurrentTime(currentTime2);
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "adjustCurrentTime newCurrentTime  = " + currentTime2);
        }
        return currentTime2;
    }

    private void onListFlingFinished(RefreshRateScenario refreshRateScenario) {
        if (refreshRateScenario.getCurrentFlingState() != 1) {
            refreshRateScenario.setCurrentFlingState(2);
            return;
        }
        refreshRateScenario.setLastFlingFinishTime(SystemClock.uptimeMillis());
        if (refreshRateScenario.getDistanceCoef() > FLING_STOP_PROGRESS_THRESHOLED) {
            if (this.mActiveRefreshScenario != null && this.mActiveRefreshScenario != refreshRateScenario && this.mActiveRefreshScenario.getCurrentFlingState() == 1) {
                LogUtil.mLogd(TAG, "Another list is fling update");
            } else {
                updateRefreshRateWhenFling(Config.TOUCH_HINT_DURATION_DEFAULT, refreshRateScenario);
            }
        } else {
            this.mWorkerHandler.removeMessages(0);
            this.mWorkerHandler.sendEmptyMessageDelayed(0, 150L);
            LogUtil.mLogd(TAG, "onListFlingFinished List stop by other reason");
        }
        refreshRateScenario.setCurrentFlingState(2).setFlingRefreshRateChangeIndex(0).setRefreshRateChangeEnabledWhenFling(false).setDistanceCoef(0.0f).setRefreshRateChangeNotFinish(false).setIsChangingRefreshRate(false);
        notifyRefreshRateChangedIfNeeded(-1);
    }

    private void onViewEventUpdate(EventScenario eventScenario) {
        this.mActiveReEventScenario = eventScenario;
        if (this.mActiveRefreshScenario != null && this.mActiveRefreshScenario.getCurrentFlingState() == 1) {
            this.mActiveRefreshScenario.setHasVideo(true);
        }
        this.mActiveReEventScenario.setIsMarked(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean updateRefreshRateWhenFling(int refreshRate, RefreshRateScenario refreshRateScenario) {
        if (refreshRate == 1000) {
            refreshRateScenario.setFrameId(0L);
        }
        if (refreshRateScenario.getCurrentRefreshrate() == refreshRate || refreshRateScenario.getFrameId() == -1 || !updateRefreshInternal(refreshRateScenario, refreshRate, (int) refreshRateScenario.getFrameId(), 3)) {
            return false;
        }
        refreshRateScenario.setCurrentRefreshrate(refreshRate);
        refreshRateScenario.increaseFlingRefreshRateChangeIndex();
        return true;
    }

    private void boostToMaxRefreshRate(RefreshRateScenario refreshRateScenario, int refreshRate) {
        updateRefreshInternal(refreshRateScenario, refreshRate, 0, 3);
    }

    public void onTouchEvent(MotionEvent event) {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        switch (event.getActionMasked()) {
            case 0:
                this.mVelocityTracker.clear();
                this.mVelocityTracker.addMovement(event);
                this.mTouchDownTime = SystemClock.uptimeMillis();
                this.mTouchDownPointerY = event.getY();
                this.mLastTouchMovePointerY = 0.0f;
                onScrollStateChange(0, 0.0f);
                this.mCurrentTouchState = 0;
                this.mTouchScrollSpeed = 0;
                if (this.mRefreshRatePolicyExt != null) {
                    this.mRefreshRatePolicyExt.resetRefreshRateMarker();
                }
                this.mIsRealTouchMove = false;
                return;
            case 1:
            case 3:
                this.mVelocityTracker.addMovement(event);
                this.mVelocityTracker.computeCurrentVelocity(100);
                onScrollStateChange(1, this.mVelocityTracker.getYVelocity());
                this.mCurrentTouchState = 2;
                this.mTouchScrollSpeed = -1;
                this.mLastTouchMovePointerY = event.getY();
                if (this.mRefreshRatePolicyExt != null) {
                    this.mRefreshRatePolicyExt.resetRefreshRateMarker();
                }
                this.mIsRealTouchMove = false;
                return;
            case 2:
                this.mVelocityTracker.addMovement(event);
                this.mVelocityTracker.computeCurrentVelocity(100);
                this.mTouchDuration = SystemClock.uptimeMillis() - this.mTouchDownTime;
                onVelocityChange(this.mVelocityTracker.getYVelocity(), this.mTouchDuration);
                this.mCurrentTouchState = 1;
                this.mLastTouchMovePointerY = event.getY();
                return;
            default:
                return;
        }
    }

    public void onVelocityChange(float velocity, long duration) {
        if (!this.mIsRealTouchMove || Math.abs(velocity) < MIN_VELOCITY || ActivityInfo.getInstance().getContext() == null || !Config.isMSync3TouchScrollEnabled()) {
            LogUtil.mLogd(TAG, "Activity is null or touch scroll is disabled");
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "onVelocityChange velocity = " + velocity + " duration = " + duration);
        }
        int tempTouchScrollSpeed = this.mRefreshRatePolicyExt.getRefreshRateIndex(velocity, duration, this.mLastRefreshChangeTime, this.mLowSpeedRefreshRateIndex, this.mTouchScrollSpeed);
        if (tempTouchScrollSpeed != -1) {
            this.mLastRefreshChangeTime = duration;
            this.mTouchScrollSpeed = tempTouchScrollSpeed;
            if (this.mActiveRefreshScenario != null) {
                this.mActiveRefreshScenario.setCurrentRefreshrate(this.mFlingSupportedRefreshRate.get(this.mTouchScrollSpeed).intValue());
            }
        }
    }

    private void updateRefreshRateWhenScroll(RefreshRateScenario refreshRateScenario, int refreshRate) {
        LogUtil.mLogd(TAG, "updateRefreshRateWhenScroll oldRefreshRate = " + refreshRateScenario.getCurrentRefreshrate() + " New RefreshRate = " + refreshRate);
        if (updateRefreshInternal(refreshRateScenario, refreshRate, 0, 3)) {
            refreshRateScenario.setCurrentRefreshrate(refreshRate);
        }
    }

    private boolean updateRefreshRateWhenTouchScroll(int refreshRate) {
        LogUtil.mLogd(TAG, "updateRefreshRateWhenScroll refreshRate = " + refreshRate);
        if (!updateRefreshInternal(null, refreshRate, 0, 3)) {
            return false;
        }
        if (this.mActiveRefreshScenario != null) {
            this.mActiveRefreshScenario.setCurrentRefreshrate(refreshRate);
            return true;
        }
        return true;
    }

    public void onScrollStateChange(int scrollState, float velocity) {
        switch (scrollState) {
            case 0:
                if (this.mActiveRefreshScenario != null) {
                    this.mActiveRefreshScenario.setRefreshRateChangeEnabledWhenFling(false);
                    this.mWorkerHandler.removeMessages(0);
                    updateScrollAction(this.mActiveRefreshScenario, Config.TOUCH_HINT_DURATION_DEFAULT);
                }
                this.mLastRefreshChangeTime = 0L;
                this.mTouchScrollSpeed = 0;
                this.mIsTouchDownToBeHandled = true;
                return;
            case 1:
            case 3:
                if (this.mIsTouchUpToBeHandled) {
                    if (this.mActiveRefreshScenario == null) {
                        updateRefreshRateWhenTouchScroll(Config.TOUCH_HINT_DURATION_DEFAULT);
                    } else if (Math.abs(velocity) <= 100.0f) {
                        updateScrollAction(this.mActiveRefreshScenario, Config.TOUCH_HINT_DURATION_DEFAULT);
                    }
                    this.mIsTouchUpToBeHandled = false;
                    return;
                }
                return;
            case 2:
            default:
                return;
        }
    }

    private void updateScrollAction(RefreshRateScenario refreshRateScenario, int refreshRate) {
        updateRefreshInternal(refreshRateScenario, refreshRate, 0, 3);
    }

    private boolean updateRefreshInternal(RefreshRateScenario refreshRateScenario, int refreshRate, int scenarioAction, int scenarioType) {
        Context activityContext;
        LogUtil.mLogd(TAG, "updateRefreshInternal RefreshRate = " + refreshRate);
        if (refreshRateScenario != null) {
            activityContext = refreshRateScenario.getScenarioContext();
        } else {
            activityContext = ActivityInfo.getInstance().getContext();
        }
        if (activityContext == null) {
            return false;
        }
        isPipModeOrMultiWindowMode(activityContext);
        return false;
    }

    private int getTouchScrollState() {
        int currentRefreshRate = (int) Util.getRefreshRate();
        if (currentRefreshRate < this.mRefreshRateInfo.getSlowScrollRefreshRate()) {
            return -1;
        }
        return this.mFlingSupportedRefreshRate.indexOf(Integer.valueOf(currentRefreshRate));
    }

    public void onScrollEvent() {
        if (this.mCurrentTouchState == 1) {
            this.mIsRealTouchMove = true;
        }
        if (this.mIsTouchDownToBeHandled && this.mIsRealTouchMove) {
            dealWithDownEvent();
            this.mIsTouchDownToBeHandled = false;
            this.mIsTouchUpToBeHandled = true;
            return;
        }
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "onScrollEvent  mCurrentTouchState =" + this.mCurrentTouchState + " mTouchScrollSpeed = " + this.mTouchScrollSpeed + " mIsRealTouchMove = " + this.mIsRealTouchMove);
        }
        if (this.mCurrentTouchState == 1 && this.mTouchScrollSpeed != -1 && this.mRefreshRatePolicyExt != null && this.mRefreshRatePolicyExt.isRefreshRateMarkerSet()) {
            int refreshRate = this.mFlingSupportedRefreshRate.get(this.mTouchScrollSpeed).intValue();
            if (refreshRate < this.mRefreshRateInfo.getSlowScrollRefreshRate()) {
                refreshRate = this.mRefreshRateInfo.getSlowScrollRefreshRate();
            }
            if (updateRefreshRateWhenTouchScroll(refreshRate)) {
                this.mRefreshRatePolicyExt.resetRefreshRateMarker();
                LogUtil.mLogd(TAG, "onScrollEvent,Refresh rate change to " + refreshRate);
            }
        }
    }

    private void dealWithDownEvent() {
        LogUtil.mLogd(TAG, "dealWithDownEvent");
        if (this.mActiveRefreshScenario != null) {
            updateScrollAction(this.mActiveRefreshScenario, REFRESH_RATE_TOUCH_SCROLL_DOWN);
        } else {
            updateRefreshRateWhenTouchScroll(REFRESH_RATE_TOUCH_SCROLL_DOWN);
        }
    }

    public void onVoiceDialogEvent(boolean isVoiceShow) {
        LogUtil.mLogi(TAG, "Voice Dialog Show = " + isVoiceShow);
        if (isVoiceShow) {
            updateVoiceDialogRefreshRate(1);
        } else {
            updateVoiceDialogRefreshRate(2);
        }
    }

    private void updateVoiceDialogRefreshRate(int scenarioAction) {
        Window window;
        LogUtil.traceBeginAndMLogd(TAG, "Voice Action=" + scenarioAction);
        Context activityContext = ActivityInfo.getInstance().getContext();
        if (activityContext != null && (activityContext instanceof Activity) && (window = ((Activity) activityContext).getWindow()) != null) {
            window.getAttributes();
        }
        LogUtil.traceEnd();
    }

    public void onIMEInit(Window window) {
        if (window == null) {
            return;
        }
        if (this.mImeWindow != null) {
            this.mImeWindow.clear();
        }
        this.mImeWindow = new WeakReference<>(window);
        LogUtil.mLogd(TAG, "IME init");
    }

    private Window getIMEWindow() {
        if (this.mImeWindow == null) {
            return null;
        }
        return this.mImeWindow.get();
    }

    public void onIMEVisibilityChange(boolean isIMEShow) {
        Window imeWindow = getIMEWindow();
        if (imeWindow != null) {
            LogUtil.mLogi(TAG, "IME show = " + isIMEShow);
            if (isIMEShow) {
                updateIMERefreshRate(1, imeWindow);
            } else {
                updateIMERefreshRate(2, imeWindow);
            }
        }
    }

    private void updateIMERefreshRate(int action, Window window) {
        LogUtil.traceBeginAndMLogd(TAG, "Update IME Action = " + action);
        window.getAttributes();
        LogUtil.traceEnd();
    }

    public void onFrameStateChange(long frameId) {
        if (this.mActiveRefreshScenario != null && this.mActiveRefreshScenario.getCurrentFlingState() == 1) {
            this.mActiveRefreshScenario.setFrameId(frameId);
        }
    }
}
