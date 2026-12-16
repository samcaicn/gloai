package android.widget;

import android.content.Context;
import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.scroll.ScrollScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ScrollerSocExtImpl implements IScrollerSocExt {
    private Context mContext = null;
    private ScrollScenario mScenario;

    public ScrollerSocExtImpl(Object scroller) {
    }

    @Override // android.widget.IScrollerSocExt
    public void setPerfHintContext(Context context) {
        this.mContext = context;
        this.mScenario = new ScrollScenario(1, 3, 0, context);
    }

    @Override // android.widget.IScrollerSocExt
    public void hookScrollHorizontalPerfHint(int duration) {
        if (this.mContext != null && duration > 0) {
            BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mScenario.setDuration(duration));
        }
    }
}
