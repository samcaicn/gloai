package WV;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ts, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0511Ts extends ArrayAdapter {
    public final ArrayList a;
    public final /* synthetic */ C0537Us b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0511Ts(C0537Us c0537Us, ArrayList arrayList) {
        super(c0537Us.Y, YJ.R, arrayList);
        this.b = c0537Us;
        this.a = arrayList;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.i().inflate(YJ.R, (ViewGroup) null, true);
        }
        C0485Ss c0485Ss = (C0485Ss) this.a.get(i);
        TextView textView = (TextView) view.findViewById(R.id.text1);
        TextView textView2 = (TextView) view.findViewById(R.id.text2);
        textView.setText(c0485Ss.a);
        textView2.setText(c0485Ss.b);
        return view;
    }
}
