package android.widget;

import android.content.Context;
import android.widget.OverScroller;
import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.refreshrate.RefreshRateScenario;
import com.mediatek.boostfwk.scenario.scroll.ScrollScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class SplineOverScrollerSocExtImpl implements ISplineOverScrollerSocExt {
    private OverScroller.SplineOverScroller mOverScroller;
    private RefreshRateScenario mRefreshRateScenario;
    private ScrollScenario mScrollScenario;
    private boolean mIsVariableRefreshRateEnabled = false;
    private boolean mIsSmoothFlingEnabled = false;

    public SplineOverScrollerSocExtImpl(Object obj) {
        this.mOverScroller = null;
        this.mOverScroller = (OverScroller.SplineOverScroller) obj;
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public void setFlingFriction(float flingFriction) {
        this.mRefreshRateScenario.setFlingFriction(flingFriction);
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public void perfHintStart(float currentVelocity) {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mScrollScenario.setBoostStatus(1));
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public void perfHintFinish() {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mScrollScenario.setBoostStatus(1));
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public void perfHintUpdate(long currentTime) {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mRefreshRateScenario.setCurrentTime(currentTime).setScenarioAction(1));
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public boolean isSmoothFlingEnabled() {
        return this.mIsSmoothFlingEnabled;
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public boolean isVariableRefreshRateEnabled() {
        return this.mIsVariableRefreshRateEnabled;
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public double getSplineFlingDistance() {
        return this.mRefreshRateScenario.getSplineFlingDistance();
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public int getSplineDuration() {
        return this.mRefreshRateScenario.getSplineDuration();
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public double getCurrentDistance() {
        return this.mRefreshRateScenario.getCurrentDistance();
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public float getCurrentVelocity() {
        return this.mRefreshRateScenario.getCurrentVelocity();
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public void setVariableRefreshRateEnable(boolean isVariableRefreshRateEnabled) {
        if (isVariableRefreshRateEnabled) {
            this.mRefreshRateScenario = new RefreshRateScenario(this.mOverScroller.getWrapper().getContext());
            BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mRefreshRateScenario.setScenarioAction(3).setOriginalSplinePosition(this.mOverScroller.getWrapper().getSplinePosition()).setFlingFriction(this.mOverScroller.getWrapper().getFlingFriction()).setPhysicalCoeff(this.mOverScroller.getWrapper().getPhysicalCoeff()));
            this.mIsSmoothFlingEnabled = this.mRefreshRateScenario.getSmoothFlingEnabled();
            this.mIsVariableRefreshRateEnabled = this.mRefreshRateScenario.getVariableRefreshRateEnabled();
            return;
        }
        this.mIsVariableRefreshRateEnabled = false;
    }

    @Override // android.widget.ISplineOverScrollerSocExt
    public void initScrollScenario(Context context) {
        this.mScrollScenario = new ScrollScenario(1, 2, context, this.mOverScroller);
    }
}
