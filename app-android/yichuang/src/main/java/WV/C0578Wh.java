package WV;

import android.database.DataSetObserver;
import android.widget.TextView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Wh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0578Wh extends DataSetObserver {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ C0630Yh b;

    public C0578Wh(C0630Yh c0630Yh, TextView textView) {
        this.a = textView;
        this.b = c0630Yh;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        this.a.setText("Crashes (" + this.b.a.size() + ")");
    }
}
