package WV;

import android.database.DataSetObserver;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1384kz extends DataSetObserver {
    public final /* synthetic */ JC a;

    public C1384kz(JC jc) {
        this.a = jc;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        JC jc = this.a;
        if (jc.v.isShowing()) {
            jc.a();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}
