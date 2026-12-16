package WV;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1601oM extends ArrayAdapter {
    public final /* synthetic */ C1665pM a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1601oM(C1665pM c1665pM, ArrayList arrayList) {
        super(c1665pM.Y, YJ.L, arrayList);
        this.a = c1665pM;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.a.i().inflate(YJ.L, (ViewGroup) null, true);
        }
        ((TextView) view.findViewById(WJ.g)).setText(((C1281jM) getItem(i)).a);
        return view;
    }
}
