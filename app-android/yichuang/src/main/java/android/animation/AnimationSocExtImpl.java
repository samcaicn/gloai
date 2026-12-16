package android.animation;

import android.app.ActivityThread;
import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.frame.FrameScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class AnimationSocExtImpl implements IAnimationSocExt {
    private ValueAnimator mValueAnimator;
    private String mPackageName = ActivityThread.currentPackageName();
    private FrameScenario mFrameScenario = new FrameScenario();

    public AnimationSocExtImpl(Object obj) {
        this.mValueAnimator = null;
        this.mValueAnimator = (ValueAnimator) obj;
    }

    @Override // android.animation.IAnimationSocExt
    public void hookAnimationStartPerfHint() {
        if (this.mFrameScenario == null) {
            return;
        }
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mFrameScenario.setAction(8).setBoostStatus(0).setCheckPiont(0.5f).setPackageName(this.mPackageName).setObjectHash(this.mValueAnimator.hashCode()).setAnimType(this.mValueAnimator.getNameForTrace()));
    }

    @Override // android.animation.IAnimationSocExt
    public void hookAnimationEndPerfHint() {
        if (this.mFrameScenario == null) {
            return;
        }
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mFrameScenario.setAction(8).setBoostStatus(1).setPackageName(this.mPackageName).setObjectHash(this.mValueAnimator.hashCode()));
    }
}
