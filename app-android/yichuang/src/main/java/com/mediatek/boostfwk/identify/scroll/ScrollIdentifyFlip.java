package com.mediatek.boostfwk.identify.scroll;

import android.content.Context;
import android.os.Trace;
import android.util.Slog;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.mediatek.boostfwk.identify.BaseIdentify;
import com.mediatek.boostfwk.policy.scroll.ScrollPolicyFlip;
import com.mediatek.boostfwk.scenario.BasicScenario;
import com.mediatek.boostfwk.scenario.scroll.ScrollScenario;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.TasksUtil;
import com.mediatek.boostfwk.utils.Util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class ScrollIdentifyFlip extends BaseIdentify {
    public static final int AOSP_DESIGN = 0;
    private static final float DISPLAY_RATE_60 = 60.0f;
    protected static final float FLING_DISTANCE = 200.0f;
    protected static final int FLING_SPEED = 1000;
    protected static final float MOVE_DISTANCE = 50.0f;
    public static final int NO_CHECKED_STATUS = -1;
    public static final int SPECIAL_DESIGN = 1;
    public static final int SPECIAL_DESIGN_WEB = 2;
    private static final String TAG = "ScrollIdentifyFlip";
    private static final boolean sAUTO_SWITCH_FPSGO = true;
    private GestureDetector mGestureDetector;
    private boolean mHaveMoveEvent = false;
    private boolean mIsInputLockAcquired = false;
    private boolean mIsScrollLockAcquired = false;
    private boolean mIsScrolling = false;
    private boolean mLastScrollerEnd = false;
    private static ScrollIdentifyFlip sInstance = null;
    private static Object lock = new Object();
    private static final Object SCROLL_LOCK = new Object();
    private static Object scrollerLock = null;
    private static Context mContext = null;
    private static boolean mIsInput = false;
    private static String mDispatcherPkgName = null;
    private static boolean mIsSystemApp = false;
    private static String mInputPkgName = "";
    private static float mRefreshRate = 0.0f;
    private static long mFrameIntervalMs = 0;
    private static long mLimitVsyncTime = 0;
    private static int mIsSpecialAppDesign = -1;
    private static int mIsGameAppDesign = -1;

    public static ScrollIdentifyFlip getInstance() {
        if (sInstance == null) {
            synchronized (lock) {
                if (sInstance == null) {
                    sInstance = new ScrollIdentifyFlip();
                }
            }
        }
        return sInstance;
    }

    private ScrollIdentifyFlip() {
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
        String packageName = null;
        if (scenario.getScenarioContext() != null) {
            mContext = scenario.getScenarioContext();
            packageName = scenario.getScenarioContext().getPackageName();
        }
        if (packageName != null && "android".equals(packageName) && checkSystemAPP(packageName)) {
            return false;
        }
        if (Config.isBoostFwkScrollIdentifyOn60hz()) {
            mRefreshRate = Util.getRefreshRate();
        }
        if (mDispatcherPkgName == null && mDispatcherPkgName != packageName) {
            mIsSpecialAppDesign = -1;
        }
        if (mIsGameAppDesign == -1) {
            checkGameAPP(packageName);
        }
        if (mIsGameAppDesign == 1) {
            if (Config.isBoostFwkLogEnable()) {
                Slog.d(TAG, "onScroll -- game app");
            }
            return false;
        }
        if (this.mGestureDetector == null) {
            try {
                this.mGestureDetector = new GestureDetector(mContext, new ScrollGestureListener());
            } catch (Exception e) {
                if (Config.isBoostFwkLogEnable()) {
                    Slog.e(TAG, "layout not inflate, cannot create GestureDetector,try to next time.");
                }
                this.mGestureDetector = null;
                return false;
            }
        }
        updateRefreshRate();
        mDispatcherPkgName = packageName;
        if (Config.isBoostFwkLogEnable()) {
            Slog.d(TAG, packageName + ", Scroll action dispatcher to = " + action + " status = " + status + ", mContext = " + mContext);
        }
        switch (action) {
            case 0:
                if (event != null) {
                    inputEventCheck(event);
                }
                return sAUTO_SWITCH_FPSGO;
            case 1:
                inputDrawCheck(status, packageName);
                return sAUTO_SWITCH_FPSGO;
            case 2:
                inertialScrollCheck(status, packageName, object);
                return sAUTO_SWITCH_FPSGO;
            case 3:
                if (this.mHaveMoveEvent) {
                    if (Config.isBoostFwkLogEnable()) {
                        Slog.d(TAG, "using scroller when HORIZONTAL scroll");
                    }
                    inertialScrollCheck(-2, packageName, object);
                }
                return sAUTO_SWITCH_FPSGO;
            default:
                Slog.w(TAG, "Not found dispatcher scroll action.");
                return sAUTO_SWITCH_FPSGO;
        }
    }

    private void updateRefreshRate() {
        float refreshRate = Util.getRefreshRate();
        if (refreshRate == mRefreshRate) {
            return;
        }
        mRefreshRate = refreshRate;
        mFrameIntervalMs = 1000.0f / mRefreshRate;
    }

    public boolean disableForSpecialRate() {
        boolean result = (Config.isBoostFwkScrollIdentifyOn60hz() && mRefreshRate == DISPLAY_RATE_60) ? sAUTO_SWITCH_FPSGO : false;
        if (Config.isBoostFwkLogEnable() && result) {
            Slog.d(TAG, "filter specila rate when scrolling: " + mRefreshRate);
        }
        return result;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    class ScrollGestureListener extends GestureDetector.SimpleOnGestureListener {
        ScrollGestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e) {
            return ScrollIdentifyFlip.sAUTO_SWITCH_FPSGO;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
            if (e1 == null || e2 == null) {
                if (Config.isBoostFwkLogEnable()) {
                    Slog.e(ScrollIdentifyFlip.TAG, "motion event is null, cannot do scroll");
                }
                return false;
            }
            if (e1.getY() - e2.getY() > ScrollIdentifyFlip.MOVE_DISTANCE || e2.getY() - e1.getY() > ScrollIdentifyFlip.MOVE_DISTANCE) {
                if (Config.isBoostFwkLogEnable()) {
                    Slog.d(ScrollIdentifyFlip.TAG, "onScroll");
                }
                ScrollIdentifyFlip.this.mHaveMoveEvent = ScrollIdentifyFlip.sAUTO_SWITCH_FPSGO;
                ScrollIdentifyFlip.this.checkSpecialAPPDesign();
                if (Config.isBoostFwkLogEnable()) {
                    Slog.d(ScrollIdentifyFlip.TAG, "mIsSpecialAppDesign = " + ScrollIdentifyFlip.mIsSpecialAppDesign);
                }
                ScrollIdentifyFlip.this.sbeHint(0, "Boost when move");
            }
            return ScrollIdentifyFlip.sAUTO_SWITCH_FPSGO;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            if (e1 == null || e2 == null) {
                if (Config.isBoostFwkLogEnable()) {
                    Slog.e(ScrollIdentifyFlip.TAG, "motion event is null, cannot do fling");
                    return false;
                }
                return false;
            }
            float distance_down = e2.getY() - e1.getY();
            float distance_up = e1.getY() - e2.getY();
            if ((distance_down > ScrollIdentifyFlip.FLING_DISTANCE && Math.abs(velocityY) > 1000.0f) || (distance_up > ScrollIdentifyFlip.FLING_DISTANCE && Math.abs(velocityY) > 1000.0f)) {
                if (Config.isBoostFwkLogEnable()) {
                    Slog.d(ScrollIdentifyFlip.TAG, "onFling --> distance_down: " + distance_down + ", distance_up: " + distance_up + ", Math.abs(velocityY): " + Math.abs(velocityY));
                }
                ScrollIdentifyFlip.this.sbeHint(2, "Boost when fling");
                return ScrollIdentifyFlip.sAUTO_SWITCH_FPSGO;
            }
            return ScrollIdentifyFlip.sAUTO_SWITCH_FPSGO;
        }
    }

    private void inputEventCheck(MotionEvent event) {
        if (event.getActionMasked() == 0) {
            this.mLastScrollerEnd = false;
            if (this.mIsScrollLockAcquired && scrollerLock != null) {
                scrollerLock = null;
                this.mIsScrollLockAcquired = false;
            }
        }
        if (this.mHaveMoveEvent && event.getActionMasked() == 1) {
            if (Config.isBoostFwkLogEnable()) {
                Slog.d(TAG, "touch up");
            }
            this.mHaveMoveEvent = false;
            sbeHint(1, "Boost when up");
            this.mIsInputLockAcquired = false;
        }
        if (this.mGestureDetector != null) {
            this.mGestureDetector.onTouchEvent(event);
        }
    }

    private void inputDrawCheck(int action, String pkgName) {
        if (this.mLastScrollerEnd || (this.mHaveMoveEvent && !this.mIsInputLockAcquired)) {
            mLimitVsyncTime = mFrameIntervalMs >> 1;
            mIsInput = boostBeginEndCheck(action);
            mInputPkgName = pkgName;
            if (Config.isBoostFwkLogEnable()) {
                Slog.d(TAG, "Vendor::inputDrawCheck begin, pkgName = " + pkgName + ", refresh rate = " + mRefreshRate + ", mFrameIntervalMs = " + mFrameIntervalMs);
            }
            this.mIsInputLockAcquired = sAUTO_SWITCH_FPSGO;
        }
    }

    public void inertialScrollCheck(int action, String pkgName, Object obj) {
        if (action == -2) {
            ScrollPolicyFlip.getInstance().switchToFPSGo(sAUTO_SWITCH_FPSGO);
            this.mIsInputLockAcquired = false;
            this.mIsScrollLockAcquired = false;
            return;
        }
        if (Config.isBoostFwkLogEnable()) {
            Slog.d(TAG, "inertialScrollCheck action=" + action + " pkgName=" + pkgName + " obj=" + obj + " " + scrollerLock);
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
        if (!mIsInput && mInputPkgName.equals("") && !mInputPkgName.equals(pkgName) && mIsSpecialAppDesign == 0) {
            resetInputFlag(sAUTO_SWITCH_FPSGO);
            return;
        }
        ScrollPolicyFlip.getInstance().switchToFPSGo(enable);
        ScrollPolicyFlip.getInstance().releaseTargetFPS(enable);
        resetInputFlag(enable ^ sAUTO_SWITCH_FPSGO);
    }

    private void resetInputFlag(boolean reset) {
        if (reset) {
            mIsInput = false;
            mInputPkgName = "";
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
                Slog.e(TAG, "Unknown define action inputed, exit now.");
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkSpecialAPPDesign() {
        switch (mIsSpecialAppDesign) {
            case -1:
                if (mContext == null) {
                    mIsSpecialAppDesign = 1;
                    this.mIsInputLockAcquired = sAUTO_SWITCH_FPSGO;
                    return;
                }
                return;
            case 0:
                return;
            case 1:
            case 2:
                this.mIsInputLockAcquired = sAUTO_SWITCH_FPSGO;
                return;
            default:
                Slog.e(TAG, "Unknown special app design status. flag = " + mIsSpecialAppDesign);
                return;
        }
    }

    private void checkGameAPP(String packageName) {
        if (mContext == null) {
            mIsGameAppDesign = 1;
        } else if (mIsGameAppDesign == -1) {
            if (TasksUtil.isGameAPP(packageName)) {
                mIsGameAppDesign = 1;
            } else {
                mIsGameAppDesign = 0;
            }
        }
    }

    private boolean checkScroller(boolean shouldBoost, Object obj) {
        if (obj == null) {
            return false;
        }
        if (shouldBoost) {
            if (scrollerLock == null) {
                scrollerLock = obj;
                return sAUTO_SWITCH_FPSGO;
            }
        } else if (scrollerLock != null && scrollerLock == obj) {
            scrollerLock = null;
            return sAUTO_SWITCH_FPSGO;
        }
        return false;
    }

    private boolean checkSystemAPP(String pkgName) {
        if (mDispatcherPkgName == null && mDispatcherPkgName != pkgName) {
            mIsSystemApp = Util.isSystemApp(pkgName);
        }
        boolean isSystemApp = mIsSystemApp;
        return isSystemApp;
    }

    private boolean needSupportAt60() {
        if (mRefreshRate != DISPLAY_RATE_60) {
            return sAUTO_SWITCH_FPSGO;
        }
        if (mIsSpecialAppDesign == 2 || mIsSpecialAppDesign == 0) {
            return false;
        }
        return sAUTO_SWITCH_FPSGO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sbeHint(int whichStep, String logStr) {
        if (whichStep == 2 && mIsSpecialAppDesign != -1 && mIsSpecialAppDesign != 0) {
            ScrollPolicyFlip.getInstance().scrollHint(whichStep, mIsSpecialAppDesign);
            return;
        }
        if (this.mIsInputLockAcquired && needSupportAt60()) {
            if (Config.isBoostFwkLogEnable() && logStr != null) {
                Slog.d(TAG, logStr);
            }
            ScrollPolicyFlip.getInstance().scrollHint(whichStep, mIsSpecialAppDesign);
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
}
