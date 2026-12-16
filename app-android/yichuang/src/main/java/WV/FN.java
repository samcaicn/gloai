package WV;

import android.content.DialogInterface;
import android.widget.ListView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FN implements DialogInterface.OnClickListener {
    public final /* synthetic */ ListView a;
    public final /* synthetic */ JN b;

    public FN(JN jn, ListView listView) {
        this.a = listView;
        this.b = jn;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.b.d(JN.c(this.a));
    }
}
