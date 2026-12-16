package WV;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class KN implements AdapterView.OnItemClickListener {
    public final /* synthetic */ NN a;

    public KN(NN nn) {
        this.a = nn;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        NN nn = this.a;
        nn.c(new int[]{i});
        nn.b(false);
    }
}
