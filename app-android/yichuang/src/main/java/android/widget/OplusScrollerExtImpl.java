package android.widget;

import android.app.ActivityThread;
import android.os.Looper;
import android.view.Choreographer;
import com.oplus.dynamicframerate.DynamicFrameRateController;
import com.oplus.dynamicframerate.DynamicFrameRateManagerImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusScrollerExtImpl implements IOplusScrollerExt {
    private static final String AWEME_SPLASH_ACTIVITY = "com.ss.android.ugc.aweme.splash.SplashActivity";
    private String mCurrActivityName;
    private boolean mJankTrackerEnable;
    private Scroller mScroller;

    public OplusScrollerExtImpl(Object base) {
        this.mJankTrackerEnable = false;
        this.mScroller = (Scroller) base;
        ActivityThread activityThread = ActivityThread.currentActivityThread();
        this.mCurrActivityName = activityThread.mOplusActivityThreadExt.getCurrentActivityName();
        this.mJankTrackerEnable = AWEME_SPLASH_ACTIVITY.equals(this.mCurrActivityName);
    }

    public void startScroll(int dx) {
        Choreographer choreographer;
        DynamicFrameRateManagerImpl.getInstance().setFrameRateObjectInner(this, 10005, -1, null);
        if (this.mJankTrackerEnable && Looper.myLooper() == Looper.getMainLooper() && dx == 0 && (choreographer = Choreographer.getInstance()) != null && choreographer.mChoreographerExt != null) {
            choreographer.mChoreographerExt.onStartVideoScroll();
        }
    }

    public void finishScroll() {
        Choreographer choreographer;
        DynamicFrameRateManagerImpl.getInstance().setFrameRateObjectInner(this, 10005, -2, null);
        if (this.mJankTrackerEnable && Looper.myLooper() == Looper.getMainLooper() && (choreographer = Choreographer.getInstance()) != null && choreographer.mChoreographerExt != null) {
            choreographer.mChoreographerExt.onFinishVideoScroll();
        }
    }

    public void onUpdateScroll(int x, int y, int gapToEnd) {
        DynamicFrameRateController.getInstance().getAnimationSpeedAware().onUpdateScroll(x, y);
        finishScrollGapToEnd(gapToEnd);
    }

    private void finishScrollGapToEnd(int gapToEnd) {
        if (gapToEnd > 0) {
            return;
        }
        this.mScroller.forceFinished(true);
        DynamicFrameRateManagerImpl.getInstance().setFrameRateObjectInner(this, 10005, -2, null);
    }
}
