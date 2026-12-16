package android.view;

import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.refreshrate.EventScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class SurfaceViewSocExtImpl implements ISurfaceViewSocExt {
    private EventScenario mEventScenario;
    private boolean mIsVariableRefreshRateEnabled = false;
    private SurfaceView mSurfaceView;

    public SurfaceViewSocExtImpl(Object obj) {
        this.mSurfaceView = (SurfaceView) obj;
    }

    @Override // android.view.ISurfaceViewSocExt
    public void hookPerfHint() {
        if (this.mEventScenario == null) {
            this.mEventScenario = new EventScenario();
            this.mIsVariableRefreshRateEnabled = true;
        }
        if (this.mIsVariableRefreshRateEnabled && !this.mEventScenario.getIsMarked()) {
            BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mEventScenario.setScenarioAction(1));
            this.mIsVariableRefreshRateEnabled = this.mEventScenario.getVariableRefreshRateEnabled();
        }
    }
}
