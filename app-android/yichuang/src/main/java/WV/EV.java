package WV;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EV implements View.OnClickListener {
    public final /* synthetic */ Toolbar a;

    public EV(Toolbar toolbar) {
        this.a = toolbar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EC ec;
        GV gv = this.a.K;
        if (gv == null) {
            ec = null;
        } else {
            ec = gv.b;
        }
        if (ec != null) {
            ec.collapseActionView();
        }
    }
}
