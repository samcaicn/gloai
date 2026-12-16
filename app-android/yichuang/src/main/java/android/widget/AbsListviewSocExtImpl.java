package android.widget;

import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.frame.FrameScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class AbsListviewSocExtImpl implements IAbsListviewSocExt {
    public AbsListviewSocExtImpl(Object service) {
    }

    @Override // android.widget.IAbsListviewSocExt
    public void hookObtainViewPerfHint() {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(new FrameScenario(2, 7));
    }
}
