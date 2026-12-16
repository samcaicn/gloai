package com.mediatek.boostfwk.info;

import android.app.ActivityThread;
import android.hardware.display.DisplayManager;
import android.hardware.display.DisplayManagerGlobal;
import android.os.Handler;
import android.os.Trace;
import com.mediatek.boostfwk.info.ScrollMbrainSync;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public final class ScrollState {
    public static final int SCROLL_STATUS_FLING_AOSP = 4;
    public static final int SCROLL_STATUS_FLING_GESTURE = 8;
    public static final int SCROLL_STATUS_HORIZONTAL = 32;
    public static final int SCROLL_STATUS_INPUT = 2;
    public static final int SCROLL_STATUS_NON_SCROLL = 0;
    public static final int SCROLL_STATUS_SCROLLING = 1;
    public static final int SCROLL_STATUS_VERTICAL = 16;
    private static final String TAG = "ScrollState";
    private static final int SCROL_TRACE_COOKIE = ScrollState.class.hashCode() + 33333;
    private static final int TOUCH_TRACE_COOKIE = ScrollState.class.hashCode() + 55555;
    public static float REFRESHRATE_60 = 60.0f;
    private static ArrayList<ScrollStateListener> mScrollStateListeners = new ArrayList<>(4);
    private static ArrayList<RefreshRateChangedListener> mRefreshRateListeners = new ArrayList<>(8);
    private static DisplayManager.DisplayListener mDisplayListener = null;
    private static float mRefreshRate = -1.0f;
    private static final Object LOCK = new Object();
    private static boolean mIsScrolling = false;
    private static boolean mIsAOSPFling = false;
    private static int mScrollStatus = 0;
    private static ScrollMbrainSync.T3Data mCurT3ScrollData = new ScrollMbrainSync.T3Data();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public interface RefreshRateChangedListener {
        void onDisplayRefreshRateChanged(int i, float f, float f2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public interface ScrollStateListener {
        void onScroll(boolean z);

        default void onFling(boolean fling, boolean isAOSP) {
        }

        default void onScrollWhenTouch(boolean scrolling) {
        }
    }

    public static void registerScrollStateListener(ScrollStateListener listener) {
        if (listener == null) {
            return;
        }
        synchronized (LOCK) {
            mScrollStateListeners.add(listener);
        }
    }

    public static void unregisterScrollStateListener(ScrollStateListener listener) {
        if (listener == null) {
            return;
        }
        synchronized (LOCK) {
            mScrollStateListeners.remove(listener);
        }
    }

    public static boolean onScrolling() {
        return mIsScrolling;
    }

    public static void setVertical() {
        updateScrollState(16, true);
    }

    public static void setHorizontal() {
        updateScrollState(32, true);
    }

    public static boolean setScrolling(boolean scroll, String msg) {
        boolean last = mIsScrolling;
        mIsScrolling = scroll;
        synchronized (LOCK) {
            if (LogUtil.DEBUG) {
                LogUtil.trace("scroll state changed to " + scroll + " because:" + msg);
            }
            if (last == mIsScrolling) {
                return false;
            }
            Iterator<ScrollStateListener> it = mScrollStateListeners.iterator();
            while (it.hasNext()) {
                ScrollStateListener scrollStateListener = it.next();
                scrollStateListener.onScroll(mIsScrolling);
            }
            if (mIsScrolling) {
                updateScrollState(1, mIsScrolling);
                Trace.asyncTraceBegin(8L, "Scrolling", SCROL_TRACE_COOKIE);
                if (Config.isEnableSBEMbrain()) {
                    mCurT3ScrollData.mScrollStartTime = System.currentTimeMillis();
                }
            } else {
                if (Config.isEnableSBEMbrain()) {
                    mCurT3ScrollData.mScrollType = mScrollStatus;
                    mCurT3ScrollData.mScrollEndTime = System.currentTimeMillis();
                }
                mScrollStatus = 0;
                Trace.asyncTraceEnd(8L, "Scrolling", SCROL_TRACE_COOKIE);
            }
            notfiyMbrainScrolling();
            return true;
        }
    }

    private static void notfiyMbrainScrolling() {
        if (Config.isEnableSBEMbrain() && mCurT3ScrollData.mScrollEndTime > 0) {
            int renderthread = ActivityInfo.getInstance().getRenderThreadTid();
            if (renderthread > 0) {
                mCurT3ScrollData.mRenderTid = ActivityInfo.getInstance().getRenderThreadTid();
                ScrollMbrainSync.T3Data curT2Data = mCurT3ScrollData.getCopy();
                ScrollMbrainSync.getInstance().onSendToMbrain(curT2Data);
            }
            ScrollMbrainSync.T3Data curT2Data2 = mCurT3ScrollData;
            curT2Data2.clear();
        }
    }

    public static boolean getFling() {
        return mIsAOSPFling;
    }

    public static void setFling(boolean fling) {
        mIsAOSPFling = fling;
        synchronized (LOCK) {
            updateScrollState(4, fling);
            Iterator<ScrollStateListener> it = mScrollStateListeners.iterator();
            while (it.hasNext()) {
                ScrollStateListener scrollStateListener = it.next();
                scrollStateListener.onFling(mIsAOSPFling, true);
            }
        }
    }

    public static void onGestureFling(boolean fling) {
        synchronized (LOCK) {
            updateScrollState(8, fling);
            Iterator<ScrollStateListener> it = mScrollStateListeners.iterator();
            while (it.hasNext()) {
                ScrollStateListener scrollStateListener = it.next();
                scrollStateListener.onFling(fling, false);
            }
        }
    }

    public static void onScrollWhenMove(boolean start) {
        updateScrollState(2, start);
        if (start) {
            Trace.asyncTraceBegin(8L, "ScrollingWhenMove", TOUCH_TRACE_COOKIE);
        } else {
            Trace.asyncTraceEnd(8L, "ScrollingWhenMove", TOUCH_TRACE_COOKIE);
        }
    }

    public static int updateScrollState(int mask, boolean add) {
        synchronized (LOCK) {
            if (add) {
                mScrollStatus |= mask;
            } else {
                mScrollStatus &= ~mask;
            }
        }
        if (LogUtil.DEBUG) {
            LogUtil.trace("updatescrollstatus to " + scrollStatus2Str());
        }
        return mScrollStatus;
    }

    public static boolean isScrollingWhenInput() {
        return (mScrollStatus & 2) != 0;
    }

    public static boolean isScrolling() {
        return (mScrollStatus & 1) != 0;
    }

    public static boolean isStatus(int status) {
        return (mScrollStatus & status) != 0;
    }

    public static String scrollStatus2Str() {
        if (!LogUtil.DEBUG) {
            return "";
        }
        if (isStatus(0)) {
            return "SCROLL_STATUS_NON_SCROLL";
        }
        if (!isStatus(1)) {
            return "";
        }
        String result = isStatus(2) ? "SCROLL_STATUS_SCROLLING & SCROLL_STATUS_INPUT" : "SCROLL_STATUS_SCROLLING";
        if (isStatus(4)) {
            result = result + " & SCROLL_STATUS_FLING_AOSP";
        }
        if (isStatus(8)) {
            result = result + " & SCROLL_STATUS_FLING_GESTURE";
        }
        if (isStatus(16)) {
            result = result + " & SCROLL_STATUS_VERTICAL";
        }
        if (isStatus(32)) {
            return result + " & SCROLL_STATUS_HORIZONTAL";
        }
        return result;
    }

    public static void registerRefreshRateChangedListener(RefreshRateChangedListener listener) {
        if (listener == null) {
            return;
        }
        mRefreshRateListeners.add(listener);
    }

    public static void unregisterRefreshRateChangedListener(RefreshRateChangedListener listener) {
        if (listener == null) {
            return;
        }
        mRefreshRateListeners.remove(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void notifyRefreshRateChangedIfNeeded() {
        synchronized (ScrollState.class) {
            float refreshRate = DisplayManagerGlobal.getInstance().getDisplayInfo(0).getRefreshRate();
            if (refreshRate != mRefreshRate) {
                mRefreshRate = refreshRate;
                float frameIntervalNanos = 1.0E9f / refreshRate;
                Iterator<RefreshRateChangedListener> it = mRefreshRateListeners.iterator();
                while (it.hasNext()) {
                    RefreshRateChangedListener listener = it.next();
                    listener.onDisplayRefreshRateChanged(0, refreshRate, frameIntervalNanos);
                }
            }
        }
    }

    private static void registerDisplyListenerIfNeeded() {
        synchronized (LOCK) {
            if (mDisplayListener != null) {
                return;
            }
            mDisplayListener = new DisplayManager.DisplayListener() { // from class: com.mediatek.boostfwk.info.ScrollState.1
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayAdded(int displayId) {
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayRemoved(int displayId) {
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayChanged(int displayId) {
                    if (displayId == 0) {
                        ScrollState.notifyRefreshRateChangedIfNeeded();
                    }
                }
            };
            String packgeName = ActivityThread.currentPackageName();
            if (packgeName != null) {
                DisplayManagerGlobal.getInstance().registerDisplayListener(mDisplayListener, new Handler(), 4L, packgeName);
            } else {
                LogUtil.mLoge(TAG, "sbe not control this app for current packagename null.");
            }
        }
    }

    public static float getRefreshRate() {
        if (mRefreshRate == -1.0f) {
            float refreshRate = DisplayManagerGlobal.getInstance().getDisplayInfo(0).getRefreshRate();
            mRefreshRate = refreshRate;
            registerDisplyListenerIfNeeded();
        }
        float refreshRate2 = mRefreshRate;
        if (refreshRate2 == 0.0f) {
            mRefreshRate = REFRESHRATE_60;
        }
        return mRefreshRate;
    }
}
