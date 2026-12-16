package WV;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HN implements AdapterView.OnItemClickListener {
    public final /* synthetic */ ListView a;
    public final /* synthetic */ JN b;

    public HN(JN jn, ListView listView) {
        this.a = listView;
        this.b = jn;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int[] c = JN.c(this.a);
        JN jn = this.b;
        jn.d(c);
        jn.a.dismiss();
    }
}
