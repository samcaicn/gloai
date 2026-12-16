package android.widget;

import android.content.Context;
import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.scroll.ScrollScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class OverScrollerSocExtImpl implements IOverScrollerSocExt {
    private Context mContext = null;
    private OverScroller mOverScroller;
    private ScrollScenario mScrollScenario;

    public OverScrollerSocExtImpl(Object obj) {
        this.mOverScroller = null;
        this.mOverScroller = (OverScroller) obj;
    }

    @Override // android.widget.IOverScrollerSocExt
    public long getAdjustedAnimationClock(long time, long startTime) {
        return time;
    }

    @Override // android.widget.IOverScrollerSocExt
    public void setFlingFlag(boolean isFinished, int mode) {
    }

    @Override // android.widget.IOverScrollerSocExt
    public void setPerfHintContext(Context context) {
        this.mContext = context;
        this.mScrollScenario = new ScrollScenario(1, 2, this.mContext, this.mOverScroller);
    }

    @Override // android.widget.IOverScrollerSocExt
    public void hookScrollPerfHint(Object obj, boolean z) {
        if (this.mContext == null) {
            return;
        }
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mScrollScenario.setBoostStatus(!z ? 1 : 0).setObject(obj));
    }
}
