package WV;

import android.os.Handler;
import android.widget.AbsListView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1448lz implements AbsListView.OnScrollListener {
    public final /* synthetic */ JC a;

    public C1448lz(JC jc) {
        this.a = jc;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            JC jc = this.a;
            if (jc.v.getInputMethodMode() != 2 && jc.v.getContentView() != null) {
                Handler handler = jc.r;
                RunnableC1320jz runnableC1320jz = jc.n;
                handler.removeCallbacks(runnableC1320jz);
                runnableC1320jz.run();
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
