package WV;

import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0922dp extends AbstractC1630op {
    public final /* synthetic */ AbstractComponentCallbacksC1117gp a;

    public C0922dp(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        this.a = abstractComponentCallbacksC1117gp;
    }

    @Override // WV.AbstractC1630op
    public final View e(int i) {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = this.a;
        View view = abstractComponentCallbacksC1117gp.H;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + abstractComponentCallbacksC1117gp + " does not have a view");
    }

    @Override // WV.AbstractC1630op
    public final boolean f() {
        if (this.a.H != null) {
            return true;
        }
        return false;
    }
}
