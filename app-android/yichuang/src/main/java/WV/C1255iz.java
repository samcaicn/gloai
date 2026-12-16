package WV;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1255iz implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ JC a;

    public C1255iz(JC jc) {
        this.a = jc;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        IC ic;
        if (i != -1 && (ic = this.a.c) != null) {
            ic.h = false;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
