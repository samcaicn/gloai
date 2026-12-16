package WV;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ig, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1237ig extends ArrayAdapter {
    public final /* synthetic */ C1301jg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1237ig(C1301jg c1301jg, ArrayList arrayList) {
        super(c1301jg.Y, YJ.r, arrayList);
        this.a = c1301jg;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.a.i().inflate(YJ.r, (ViewGroup) null, true);
        }
        C0914dg c0914dg = (C0914dg) getItem(i);
        TextView textView = (TextView) view.findViewById(R.id.text1);
        TextView textView2 = (TextView) view.findViewById(R.id.text2);
        textView.setText(c0914dg.a);
        String str = c0914dg.b;
        if (str.equals("")) {
            textView2.setText("No installed versions.");
            return view;
        }
        textView2.setText("Version: " + str);
        return view;
    }
}
