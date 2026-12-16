package com.mediatek.boostfwk.identify.scroll;

import android.content.Context;
import android.os.Process;
import android.os.Trace;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.mediatek.boostfwk.identify.BaseIdentify;
import com.mediatek.boostfwk.info.ActivityInfo;
import com.mediatek.boostfwk.info.ScrollState;
import com.mediatek.boostfwk.policy.frame.ScrollingFramePrefetcher;
import com.mediatek.boostfwk.policy.scroll.ScrollPolicy;
import com.mediatek.boostfwk.policy.touch.TouchPolicy;
import com.mediatek.boostfwk.scenario.BasicScenario;
import com.mediatek.boostfwk.scenario.scroll.ScrollScenario;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.boostfwk.utils.TasksUtil;
import com.mediatek.boostfwk.utils.Util;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class ScrollIdentify extends BaseIdentify {
    private static final float DISPLAY_RATE_60 = 60.0f;
    public static final int NO_CHECKED_STATUS = -1;
    private static final int SCROLL_TYPE_SCROLLER = -2;
    private static final String TAG = "ScrollIdentify";
    private static final boolean sAUTO_SWITCH_FPSGO = true;
    private GestureDetector mGestureDetector;
    private static ScrollIdentify sInstance = null;
    private static Object lock = new Object();
    private static final Object SCROLL_LOCK = new Object();
    private static int mIsSpecialPageDesign = -1;
    private Object scrollerLock = null;
    private boolean mIsInput = false;
    private String mDispatcherPkgName = null;
    private boolean mIsSystemApp = false;
    private String mInputPkgName = "";
    private float mRefreshRate = 0.0f;
    private long mFrameIntervalMs = 0;
    private long mLimitVsyncTime = 0;
    protected float mMoveDistanceThreshold = Config.getMoveThreshold();
    protected final float FLING_DISTANCE_VERTICAL_DP = 70.0f;
    protected final int FLING_DISTANCE_HORIZONTAL_DP = 48;
    protected final int FLING_SPEED_VERTICAL_DP = 350;
    protected final int FLING_SPEED_HORIZONTAL_DP = 400;
    private float minVelocityHorizontal = -1.0f;
    private float minVelocityVertical = -1.0f;
    private float minTouchDistanceHorizontal = -1.0f;
    private float minTouchDistanceVertical = -1.0f;
    private boolean mHaveMoveEvent = false;
    private boolean mIsInputLockAcquired = false;
    private boolean mIsScrollLockAcquired = false;
    private boolean mIsScrolling = false;
    private boolean mIsUserTouched = false;
    private boolean mLastScrollerEnd = false;
    private int mApplicationType = -1;
    private final int APP_TYPE_GAME = 1;
    private final int APP_TYPE_READER = 2;
    private final int APP_TYPE_MAP = 3;
    private final int APP_TYPE_SYSTEM = 4;
    private final int APP_TYPE_STRICT_MODE = 5;
    private final int APP_TYPE_NORMAL = 6;
    private ActivityInfo mActivityInfo = null;
    private TouchPolicy mTouchPolicy = null;
    private MotionEvent mCurrentMotionEvent = null;
    private ActivityInfo.ActivityChangeListener activityChangeListener = null;
    private List<TouchEventListener> mTouchEventListeners = new ArrayList();
    private List<ScrollEventListener> mScrollEventListeners = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public interface ScrollEventListener {
        void onScrollEvent();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    private static class ActivityListener implements ActivityInfo.ActivityChangeListener {
        private ActivityListener() {
        }

        @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
        public void onChange(Context c) {
        }

        @Override // com.mediatek.boostfwk.info.ActivityInfo.ActivityChangeListener
        public void onAllActivityPaused(Context c) {
            if (ScrollIdentify.sInstance != null) {
                ScrollIdentify.sInstance.scrollerLock = null;
            }
        }
    }

    public static ScrollIdentify getInstance() {
        if (sInstance == null) {
            synchronized (lock) {
                if (sInstance == null) {
                    sInstance = new ScrollIdentify();
                }
            }
        }
        return sInstance;
    }

    private ScrollIdentify() {
    }

    @Override // com.mediatek.boostfwk.identify.BaseIdentify
    public boolean dispatchScenario(BasicScenario basicScenario) {
        if (!Config.isBoostFwkScrollIdentify() || basicScenario == null) {
            return false;
        }
        ScrollScenario scenario = (ScrollScenario) basicScenario;
        int action = scenario.getScenarioAction();
        int status = scenario.getBoostStatus();
        MotionEvent event = scenario.getScenarioInputEvent();
        Object object = scenario.getScenarioObj();
        Context viewContext = null;
        if (scenario.getScenarioContext() != null) {
            viewContext = scenario.getScenarioContext();
        }
        if (viewContext == null) {
            return false;
        }
        if (this.mActivityInfo == null) {
            this.mActivityInfo = ActivityInfo.getInstance();
        }
        String packageName = this.mActivityInfo.getPackageName();
        if (packageName == null) {
            packageName = viewContext.getPackageName();
        }
        if (packageName == null) {
            return false;
        }
        if (this.mDispatcherPkgName == null || !this.mDispatcherPkgName.equals(packageName)) {
            this.mApplicationType = -1;
        }
        if (this.mApplicationType == -1) {
            checkAppType(packageName);
        }
        if (this.mApplicationType == 1 || this.mApplicationType == 4 || this.mApplicationType == 5) {
            this.mDispatcherPkgName = packageName;
            return false;
        }
        if (this.mGestureDetector == null) {
            try {
                this.mGestureDetector = new GestureDetector(viewContext, new ScrollGestureListener());
            } catch (Exception e) {
                if (Config.isBoostFwkLogEnable()) {
                    LogUtil.mLoge(TAG, "layout not inflate, cannot create GestureDetector,try to next time.");
                }
                this.mGestureDetector = null;
                return false;
            }
        }
        if (this.activityChangeListener == null) {
            this.activityChangeListener = new ActivityListener();
            this.mActivityInfo.registerActivityListener(this.activityChangeListener);
        }
        updateRefreshRate();
        this.mDispatcherPkgName = packageName;
        if (Config.isBoostFwkLogEnable()) {
            LogUtil.mLogd(TAG, packageName + ", Scroll action dispatcher to = " + action + " status = " + status + ", viewContext = " + viewContext);
        }
        scenario.setSFPEnable(false);
        switch (action) {
            case 0:
                if (event != null) {
                    inputEventCheck(status, event);
                }
                return sAUTO_SWITCH_FPSGO;
            case 1:
                inputDrawCheck(status, packageName);
                notifyScrollEvent();
                return sAUTO_SWITCH_FPSGO;
            case 2:
                inertialScrollCheck(status, packageName, object);
                return sAUTO_SWITCH_FPSGO;
            case 3:
                if (this.mHaveMoveEvent) {
                    if (Config.isBoostFwkLogEnable()) {
                        LogUtil.mLogd(TAG, "using scroller when HORIZONTAL scroll Duration = " + scenario.getDuration());
                    }
                    if (Config.getBoostFwkVersion() < 3) {
                        inertialScrollCheck(SCROLL_TYPE_SCROLLER, packageName, object);
                    }
                    ScrollPolicy.getInstance().setScrollerDuration(scenario.getDuration());
                }
                return sAUTO_SWITCH_FPSGO;
            default:
                LogUtil.mLogw(TAG, "Not found dispatcher scroll action.");
                return sAUTO_SWITCH_FPSGO;
        }
    }

    private void updateRefreshRate() {
        float refreshRate = ScrollState.getRefreshRate();
        if (refreshRate == this.mRefreshRate) {
            return;
        }
        this.mRefreshRate = refreshRate;
        this.mFrameIntervalMs = 1000.0f / this.mRefreshRate;
    }

    public boolean disableForSpecialRate() {
        boolean result = (Config.isBoostFwkScrollIdentifyOn60hz() && this.mRefreshRate == DISPLAY_RATE_60) ? sAUTO_SWITCH_FPSGO : false;
        if (Config.isBoostFwkLogEnable() && result) {
            LogUtil.mLogd(TAG, "filter specila rate when scrolling: " + this.mRefreshRate);
        }
        return result;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    class ScrollGestureListener extends GestureDetector.SimpleOnGestureListener {
        ScrollGestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e) {
            return ScrollIdentify.sAUTO_SWITCH_FPSGO;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
            if (e1 == null || e2 == null) {
                return false;
            }
            if (ScrollIdentify.this.mActivityInfo == null) {
                ScrollIdentify.this.mActivityInfo = ActivityInfo.getInstance();
            }
            if (ScrollIdentify.this.mMoveDistanceThreshold <= 0.0f) {
                ScrollIdentify.this.mMoveDistanceThreshold = ScrollIdentify.this.mActivityInfo.getScaledTouchSlop();
                if (Config.isBoostFwkLogEnable()) {
                    LogUtil.mLogd(ScrollIdentify.TAG, "mMoveDistanceThreshold = " + ScrollIdentify.this.mMoveDistanceThreshold);
                }
            }
            float eventDistancX = Math.abs(e1.getX() - e2.getX());
            float eventDistancY = Math.abs(e1.getY() - e2.getY());
            if (eventDistancX > ScrollIdentify.this.mMoveDistanceThreshold || eventDistancY > ScrollIdentify.this.mMoveDistanceThreshold) {
                ScrollIdentify.this.checkSpecialPageType();
                if (Config.isBoostFwkLogEnable()) {
                    LogUtil.mLogd(ScrollIdentify.TAG, "mIsSpecialPageDesign = " + ScrollIdentify.mIsSpecialPageDesign);
                }
                if (ScrollIdentify.this.mActivityInfo.isPage(64)) {
                    return false;
                }
                if (Config.isBoostFwkLogEnable()) {
                    LogUtil.mLogd(ScrollIdentify.TAG, "onScroll - " + (eventDistancX > eventDistancY ? "horizontal" : "vertical"));
                }
                ScrollIdentify.this.mHaveMoveEvent = ScrollIdentify.sAUTO_SWITCH_FPSGO;
                ScrollIdentify.this.sbeHint(0, "Boost when move");
            }
            return ScrollIdentify.sAUTO_SWITCH_FPSGO;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            if (e1 == null || e2 == null || ScrollIdentify.this.mActivityInfo.isPage(64)) {
                return false;
            }
            float distanceX = Math.abs(e2.getX() - e1.getX());
            float distanceY = Math.abs(e2.getY() - e1.getY());
            if (Config.isBoostFwkLogEnable()) {
                LogUtil.mLogd(ScrollIdentify.TAG, "onFling --> distanceX: " + distanceX + " Math.abs(velocityX):" + Math.abs(velocityX) + " distanceY: " + distanceY + " Math.abs(velocityY): " + Math.abs(velocityY) + " minimumFlingVelocity:" + ScrollIdentify.this.mActivityInfo.getMinimumFlingVelocity());
            }
            LogUtil.mLogi(ScrollIdentify.TAG, "on fling");
            ScrollIdentify.this.initMinValuesIfNeeded();
            if (Math.abs(velocityX) > ScrollIdentify.this.mActivityInfo.getMinimumFlingVelocity() && 0.5f * distanceX > distanceY) {
                ScrollState.setHorizontal();
                ScrollIdentify.this.sbeHint(3, Math.abs(velocityX), "onFling Boost: HORIZONTAL");
                return ScrollIdentify.sAUTO_SWITCH_FPSGO;
            }
            if (Math.abs(velocityY) > ScrollIdentify.this.mActivityInfo.getMinimumFlingVelocity()) {
                ScrollState.setVertical();
                ScrollIdentify.this.sbeHint(2, Math.abs(velocityY), "onFling Boost: VERTICAL");
                return ScrollIdentify.sAUTO_SWITCH_FPSGO;
            }
            return ScrollIdentify.sAUTO_SWITCH_FPSGO;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initMinValuesIfNeeded() {
        if (this.minVelocityHorizontal == -1.0f || this.minTouchDistanceHorizontal == -1.0f || this.minTouchDistanceVertical == -1.0f || this.minVelocityVertical == -1.0f) {
            float density = this.mActivityInfo.getDensity();
            this.minVelocityHorizontal = density > 0.0f ? 400.0f * density : 1200.0f;
            this.minTouchDistanceHorizontal = density > 0.0f ? 48.0f * density : 150.0f;
            this.minVelocityVertical = density > 0.0f ? 350.0f * density : 1000.0f;
            this.minTouchDistanceVertical = density > 0.0f ? 70.0f * density : 200.0f;
            if (Config.isBoostFwkLogEnable()) {
                LogUtil.mLogd(TAG, "onFling density=" + density + " minTouchDistanceVertical=" + this.minTouchDistanceVertical + " minVelocityVertical=" + this.minVelocityVertical + " minVelocityHorizontal=" + this.minVelocityHorizontal + "minTouchDistanceHorizontal=" + this.minTouchDistanceHorizontal);
            }
        }
    }

    private void inputEventCheck(int status, MotionEvent motionEvent) {
        int actionCur;
        boolean begin = boostBeginEndCheck(status);
        if (begin) {
            this.mCurrentMotionEvent = motionEvent.copy();
            if (motionEvent.getActionMasked() == 0) {
                this.mIsUserTouched = sAUTO_SWITCH_FPSGO;
                for (TouchEventListener touchEventListener : this.mTouchEventListeners) {
                    touchEventListener.preTouchEvent(this.mCurrentMotionEvent);
                }
                return;
            }
            return;
        }
        MotionEvent event = motionEvent;
        int action = event.getActionMasked();
        if (this.mCurrentMotionEvent != null && action != (actionCur = this.mCurrentMotionEvent.getActionMasked()) && action == 3) {
            event = this.mCurrentMotionEvent;
            action = actionCur;
        }
        switch (action) {
            case 0:
                this.mLastScrollerEnd = false;
                if (this.mIsScrollLockAcquired && this.scrollerLock != null) {
                    this.scrollerLock = null;
                    this.mIsScrollLockAcquired = false;
                }
                this.mIsUserTouched = sAUTO_SWITCH_FPSGO;
                if (Config.getBoostFwkVersion() > 2) {
                    ScrollPolicy.getInstance().scrollHint(4, -1);
                    break;
                }
                break;
            case 1:
            case 3:
                if (Config.isBoostFwkLogEnable()) {
                    LogUtil.mLogd(TAG, "touch up/cancel ");
                }
                if (this.mHaveMoveEvent) {
                    this.mHaveMoveEvent = false;
                    sbeHint(1, "Boost when up/cancel " + action);
                }
                this.mIsInputLockAcquired = false;
                if (Config.getBoostFwkVersion() > 2) {
                    ScrollPolicy.getInstance().disableMTKScrollingFlingPolicyIfNeeded(sAUTO_SWITCH_FPSGO);
                }
                ScrollingFramePrefetcher.getInstance().disableAndLockSFP(false);
                break;
        }
        if (this.mGestureDetector != null) {
            this.mGestureDetector.onTouchEvent(event);
        }
        if (this.mTouchPolicy == null) {
            this.mTouchPolicy = TouchPolicy.getInstance();
        }
        for (TouchEventListener touchEventListener2 : this.mTouchEventListeners) {
            touchEventListener2.onTouchEvent(event);
        }
        if (action == 1 || action == 3) {
            this.mCurrentMotionEvent = null;
        }
    }

    private void inputDrawCheck(int action, String pkgName) {
        if (this.mLastScrollerEnd || (this.mHaveMoveEvent && !this.mIsInputLockAcquired)) {
            this.mLimitVsyncTime = this.mFrameIntervalMs >> 1;
            this.mIsInput = boostBeginEndCheck(action);
            this.mInputPkgName = pkgName;
            if (Config.isBoostFwkLogEnable()) {
                LogUtil.traceAndMLogd(TAG, "Vendor::inputDrawCheck begin, pkgName = " + pkgName + ", refresh rate = " + this.mRefreshRate + ", mFrameIntervalMs = " + this.mFrameIntervalMs);
            }
            this.mIsInputLockAcquired = sAUTO_SWITCH_FPSGO;
            this.mIsUserTouched = sAUTO_SWITCH_FPSGO;
        }
    }

    public void inertialScrollCheck(int action, String pkgName, Object obj) {
        if (!this.mIsUserTouched || this.mActivityInfo.isPage(ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY)) {
            if (Config.isBoostFwkLogEnable()) {
                LogUtil.traceAndMLogd(TAG, "inertialScrollCheck mIsUserTouched=" + this.mIsUserTouched + " mIsSpecialPageDesign=" + mIsSpecialPageDesign);
                return;
            }
            return;
        }
        if (action == SCROLL_TYPE_SCROLLER) {
            ScrollPolicy.getInstance().switchToFPSGo(sAUTO_SWITCH_FPSGO);
            this.mIsScrollLockAcquired = false;
            return;
        }
        if (Config.isBoostFwkLogEnable()) {
            LogUtil.traceAndMLogd(TAG, "inertialScrollCheck action=" + action + " pkgName=" + pkgName + " obj=" + obj + " " + this.scrollerLock);
        }
        boolean shouldBoost = boostBeginEndCheck(action);
        if (!checkScroller(shouldBoost, obj)) {
            return;
        }
        if (!this.mIsScrollLockAcquired && shouldBoost) {
            inertialScrollHint(sAUTO_SWITCH_FPSGO, pkgName);
            this.mIsScrollLockAcquired = sAUTO_SWITCH_FPSGO;
        } else if (this.mIsScrollLockAcquired && !shouldBoost) {
            inertialScrollHint(false, pkgName);
            this.mIsScrollLockAcquired = false;
        }
    }

    private void inertialScrollHint(boolean enable, String pkgName) {
        if (Config.getBoostFwkVersion() <= 2 && !this.mIsInput && this.mInputPkgName.equals("") && !this.mInputPkgName.equals(pkgName) && this.mActivityInfo.isPage(1)) {
            resetInputFlag(sAUTO_SWITCH_FPSGO);
            return;
        }
        ScrollPolicy.getInstance().switchToFPSGo(enable);
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd(TAG, "update state to " + (enable ? "fling" : "finish"));
        }
        ScrollState.setFling(enable);
        ScrollState.setVertical();
        ScrollingFramePrefetcher.getInstance().setFling(enable);
        ScrollPolicy.getInstance().releaseTargetFPS(enable);
        resetInputFlag(enable ^ sAUTO_SWITCH_FPSGO);
    }

    private void resetInputFlag(boolean reset) {
        if (reset) {
            this.mIsInput = false;
            this.mInputPkgName = "";
            this.mIsUserTouched = false;
        }
        this.mLastScrollerEnd = reset;
    }

    private boolean boostBeginEndCheck(int action) {
        switch (action) {
            case 0:
                return sAUTO_SWITCH_FPSGO;
            case 1:
                return false;
            default:
                LogUtil.mLoge(TAG, "Unknown define action inputed, exit now.");
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkSpecialPageType() {
        mIsSpecialPageDesign = this.mActivityInfo.getPageType();
        if (((this.mActivityInfo.isAOSPPageDesign() || this.mActivityInfo.isPage(ActivityInfo.PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY)) && Config.getBoostFwkVersion() >= 3) || this.mActivityInfo.isPage(2) || this.mActivityInfo.isPage(1024) || this.mActivityInfo.isPage(32) || this.mActivityInfo.isPage(64)) {
            this.mIsInputLockAcquired = sAUTO_SWITCH_FPSGO;
        }
    }

    private void checkAppType(String packageName) {
        String log = "APP_TYPE_NORMAL";
        if (TasksUtil.isAPPInStrictMode(packageName)) {
            this.mApplicationType = 5;
            log = "APP_TYPE_STRICT_MODE";
        } else if (TasksUtil.isGameAPP(packageName) && !Config.GAME_FILTER_LIST.contains(packageName)) {
            this.mApplicationType = 1;
            log = "APP_TYPE_GAME";
        } else if (isSystemApp(packageName)) {
            this.mApplicationType = 4;
            log = "APP_TYPE_SYSTEM";
        } else {
            this.mApplicationType = 6;
        }
        if (Config.isBoostFwkLogEnable()) {
            LogUtil.mLogd(TAG, "onScroll -- " + log);
        }
    }

    private boolean isSystemApp(String packageName) {
        if (Config.getBoostFwkVersion() > 1) {
            if (Config.SYSTEM_PACKAGE_ARRAY.contains(packageName) || "system_server".equals(Process.myProcessName())) {
                return sAUTO_SWITCH_FPSGO;
            }
            return false;
        }
        if (!packageName.equals("com.android.vending") && packageName.contains("android") && checkSystemAPP(packageName)) {
            return sAUTO_SWITCH_FPSGO;
        }
        return false;
    }

    private boolean checkScroller(boolean shouldBoost, Object obj) {
        if (obj == null) {
            return false;
        }
        if (shouldBoost) {
            if (this.scrollerLock == null) {
                this.scrollerLock = obj;
                return sAUTO_SWITCH_FPSGO;
            }
        } else if (this.scrollerLock != null && this.scrollerLock == obj) {
            this.scrollerLock = null;
            return sAUTO_SWITCH_FPSGO;
        }
        return false;
    }

    private boolean checkSystemAPP(String pkgName) {
        if (this.mDispatcherPkgName == null && this.mDispatcherPkgName != pkgName) {
            this.mIsSystemApp = Util.isSystemApp(pkgName);
        }
        boolean isSystemApp = this.mIsSystemApp;
        return isSystemApp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sbeHint(int whichStep, String logStr) {
        sbeHint(whichStep, -1.0f, logStr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sbeHint(int whichStep, float velocity, String logStr) {
        if (Config.isBoostFwkLogEnable() && logStr != null) {
            LogUtil.traceAndMLogd(TAG, "step=" + whichStep + " " + logStr + " mIsInputLockAcquired = " + this.mIsInputLockAcquired);
        }
        if ((whichStep != 2 && whichStep != 3) || mIsSpecialPageDesign == 0) {
            if (this.mIsInputLockAcquired) {
                ScrollPolicy.getInstance().scrollHint(whichStep, mIsSpecialPageDesign);
            }
        } else if (velocity >= 0.0f) {
            ScrollPolicy.getInstance().scrollHint(whichStep, mIsSpecialPageDesign, (int) velocity);
        } else {
            ScrollPolicy.getInstance().scrollHint(whichStep, mIsSpecialPageDesign);
        }
    }

    public boolean isScroll() {
        boolean z;
        synchronized (SCROLL_LOCK) {
            z = this.mIsScrolling;
        }
        return z;
    }

    public void setScrolling(boolean scrolling, String msg) {
        synchronized (SCROLL_LOCK) {
            this.mIsScrolling = scrolling;
            if (Config.isBoostFwkLogEnable()) {
                Trace.traceBegin(8L, msg + " curScrollingState=" + String.valueOf(this.mIsScrolling));
                Trace.traceEnd(8L);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public interface TouchEventListener {
        void onTouchEvent(MotionEvent motionEvent);

        default void preTouchEvent(MotionEvent event) {
        }
    }

    public void registerTouchEventListener(TouchEventListener listener) {
        if (listener == null) {
            return;
        }
        this.mTouchEventListeners.add(listener);
    }

    public void registerScrollEventListener(ScrollEventListener listener) {
        if (listener == null) {
            return;
        }
        this.mScrollEventListeners.add(listener);
    }

    public void notifyScrollEvent() {
        for (ScrollEventListener scrollEventListener : this.mScrollEventListeners) {
            scrollEventListener.onScrollEvent();
        }
    }
}
