package WV;

import android.view.View;
import android.widget.AdapterView;
import org.chromium.content.browser.picker.DateTimeSuggestion;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0436Qv implements AdapterView.OnItemClickListener {
    public final /* synthetic */ C0190Hi a;
    public final /* synthetic */ int b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;
    public final /* synthetic */ double e;
    public final /* synthetic */ double f;
    public final /* synthetic */ C0592Wv g;

    public C0436Qv(C0592Wv c0592Wv, C0190Hi c0190Hi, int i, double d, double d2, double d3, double d4) {
        this.a = c0190Hi;
        this.b = i;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = d4;
        this.g = c0592Wv;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0190Hi c0190Hi = this.a;
        int count = c0190Hi.getCount() - 1;
        C0592Wv c0592Wv = this.g;
        if (i == count) {
            c0592Wv.a();
            this.g.c(this.b, this.c, this.d, this.e, this.f);
            return;
        }
        c0592Wv.d.a(((DateTimeSuggestion) c0190Hi.getItem(i)).a);
        c0592Wv.a();
        c0592Wv.b = true;
    }
}
