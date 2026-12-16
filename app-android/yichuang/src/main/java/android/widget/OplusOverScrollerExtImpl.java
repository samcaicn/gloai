package android.widget;

import android.common.OplusFeatureCache;
import android.common.OplusFrameworkFactory;
import android.content.Context;
import android.os.OplusPropertyList;
import android.os.OplusSystemProperties;
import android.util.BoostFramework;
import android.view.animation.Interpolator;
import android.view.springscroll.IOplusScrollManager;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.dynamicvsync.IOplusDynamicVsyncFeature;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusOverScrollerExtImpl implements IOplusOverScrollerExt {
    private static final int VSYNC_DURATION = 5000;
    private Context mContext;
    private IOplusDynamicVsyncFeature mDynamicVsyncFeature;
    private boolean mForceUsingSpring;
    private IOplusScrollOptimizationHelper mScrollOptHelper;
    private OplusSpringOverScroller mSpringOverScroller;
    private static boolean sOptHelperEnable = false;
    private static Object sLock = new Object();
    private static boolean sFlingOpt = false;
    private static boolean sCustomizationFling = false;

    public OplusOverScrollerExtImpl() {
        this(null);
    }

    public OplusOverScrollerExtImpl(Object os) {
        this.mForceUsingSpring = false;
        this.mDynamicVsyncFeature = (IOplusDynamicVsyncFeature) getFactory().getFeature(IOplusDynamicVsyncFeature.DEFAULT, new Object[0]);
        this.mScrollOptHelper = (IOplusScrollOptimizationHelper) getFactory().getFeature(IOplusScrollOptimizationHelper.DEFAULT, new Object[0]);
    }

    public void setFriction(float friction) {
        this.mSpringOverScroller.setFriction(friction);
    }

    public void setInterpolator(Interpolator interpolator) {
        this.mSpringOverScroller.setInterpolator(interpolator);
    }

    public void forceFinished(boolean finished) {
        this.mSpringOverScroller.forceFinished(finished);
    }

    public void extendDuration(int extend) {
    }

    public void setFinalX(int newX) {
        this.mSpringOverScroller.setFinalX(newX);
    }

    public void setFinalY(int newY) {
        this.mSpringOverScroller.setFinalY(newY);
    }

    public void startScroll(int startX, int startY, int dx, int dy) {
        this.mSpringOverScroller.startScroll(startX, startY, dx, dy);
    }

    public void startScroll(int startX, int startY, int dx, int dy, int duration) {
        this.mSpringOverScroller.startScroll(startX, startY, dx, dy, duration);
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
        this.mDynamicVsyncFeature.flingEvent(this.mContext.getPackageName(), 5000);
        this.mSpringOverScroller.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
    }

    public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
        this.mDynamicVsyncFeature.flingEvent(this.mContext.getPackageName(), 5000);
        this.mSpringOverScroller.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, overX, overY);
        hookFling(minX, maxX, minY, maxY);
    }

    public void notifyHorizontalEdgeReached(int startX, int finalX, int overX) {
        this.mSpringOverScroller.notifyHorizontalEdgeReached(startX, finalX, overX);
    }

    public void notifyVerticalEdgeReached(int startY, int finalY, int overY) {
        this.mSpringOverScroller.notifyVerticalEdgeReached(startY, finalY, overY);
    }

    public void abortAnimation() {
        this.mSpringOverScroller.abortAnimation();
    }

    public int getStartX() {
        return this.mSpringOverScroller.getOplusStartX();
    }

    public int getStartY() {
        return this.mSpringOverScroller.getOplusStartY();
    }

    public int getDuration() {
        return this.mSpringOverScroller.getDuration();
    }

    public int getCurrX() {
        return this.mSpringOverScroller.getCurrX();
    }

    public int getCurrY() {
        return this.mSpringOverScroller.getCurrY();
    }

    public int getFinalX() {
        return this.mSpringOverScroller.getFinalX();
    }

    public int getFinalY() {
        return this.mSpringOverScroller.getFinalY();
    }

    public int timePassed() {
        return this.mSpringOverScroller.timePassed();
    }

    public float getCurrVelocity() {
        return this.mSpringOverScroller.getCurrVelocity();
    }

    public boolean isOverScrolled() {
        return this.mSpringOverScroller.isOverScrolled();
    }

    public boolean isScrollingInDirection(float xvel, float yvel) {
        return this.mSpringOverScroller.isScrollingInDirection(xvel, yvel);
    }

    public boolean springBack(int startX, int startY, int minX, int maxX, int minY, int maxY) {
        this.mDynamicVsyncFeature.flingEvent(this.mContext.getPackageName(), 5000);
        return this.mSpringOverScroller.springBack(startX, startY, minX, maxX, minY, maxY);
    }

    public boolean computeScrollOffset() {
        return this.mSpringOverScroller.computeScrollOffset();
    }

    public boolean getForceUsingSpring() {
        return this.mForceUsingSpring;
    }

    public boolean isFinished() {
        return this.mSpringOverScroller.isFinished();
    }

    private OplusFrameworkFactory getFactory() {
        return OplusFrameworkFactory.getInstance();
    }

    public boolean getSpringScrollEnableAndConfig() {
        String highLevelScrollConfig;
        boolean isOverScrollerEnableSpringScroll = ((IOplusScrollManager) OplusFeatureCache.getOrCreate(IOplusScrollManager.mDefault, new Object[0])).isOverScrollerEnableSpringScroll();
        if (isOverScrollerEnableSpringScroll && (highLevelScrollConfig = ((IOplusScrollManager) OplusFeatureCache.getOrCreate(IOplusScrollManager.mDefault, new Object[0])).getHighLevelScrollConfig()) != null && !highLevelScrollConfig.isEmpty()) {
            this.mSpringOverScroller.setSpringConfigFromRus(highLevelScrollConfig);
        }
        return isOverScrollerEnableSpringScroll;
    }

    public boolean hookAbortAnimation(ISplineOverScrollerExt mSplineOverScrollerExtX, ISplineOverScrollerExt mSplineOverScrollerExtY) {
        BoostFramework.ScrollOptimizer.setFlingFlag(0);
        mSplineOverScrollerExtX.hookSaveCurrVeloAccuCount();
        mSplineOverScrollerExtY.hookSaveCurrVeloAccuCount();
        long current = System.currentTimeMillis();
        mSplineOverScrollerExtX.hookSetAbortTime(current);
        mSplineOverScrollerExtY.hookSetAbortTime(current);
        return false;
    }

    public boolean hookOverScroller(Context context, Interpolator interpolator) {
        this.mContext = context;
        this.mSpringOverScroller = new OplusSpringOverScroller(context, interpolator);
        this.mForceUsingSpring = getSpringScrollEnableAndConfig();
        return true;
    }

    public Interpolator getInterpolator(Interpolator interpolator) {
        synchronized (sLock) {
            sOptHelperEnable = getOptHelperEnable();
            if (interpolator != null || !sOptHelperEnable || !interpolatorValid()) {
                return interpolator;
            }
            return this.mScrollOptHelper.getInterpolator();
        }
    }

    public boolean getOptHelperEnable() {
        return this.mScrollOptHelper.enable();
    }

    public boolean interpolatorValid() {
        return this.mScrollOptHelper.interpolatorValid();
    }

    public boolean getCustomizationFling() {
        boolean z;
        synchronized (sLock) {
            z = sCustomizationFling;
        }
        return z;
    }

    public boolean getFlingOpt() {
        boolean z;
        synchronized (sLock) {
            z = sFlingOpt;
        }
        return z;
    }

    public boolean hookCheckFlingFlag() {
        synchronized (sLock) {
            return (!sFlingOpt || sCustomizationFling || sOptHelperEnable) ? false : true;
        }
    }

    private void hookFling(int minX, int maxX, int minY, int maxY) {
        synchronized (sLock) {
            sCustomizationFling = ((minX == Integer.MIN_VALUE || minX == 0) && (minY == Integer.MIN_VALUE || minY == 0) && ((maxX == Integer.MAX_VALUE || maxX == 0) && (maxY == Integer.MAX_VALUE || maxY == 0))) ? false : true;
            if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.list_optimize")) {
                sFlingOpt = OplusSystemProperties.getBoolean(OplusPropertyList.PROPETY_LIST_OPTIMIZE_ENABLE, false);
            }
        }
    }
}
