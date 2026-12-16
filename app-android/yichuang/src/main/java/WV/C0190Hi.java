package WV;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;
import org.chromium.content.browser.picker.DateTimeSuggestion;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0190Hi extends ArrayAdapter {
    public final Context a;

    public C0190Hi(Context context, List list) {
        super(context, YJ.w, list);
        this.a = context;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final int getCount() {
        return super.getCount() + 1;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Context context = this.a;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(YJ.w, viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(WJ.K);
        TextView textView2 = (TextView) view.findViewById(WJ.f2J);
        if (i == getCount() - 1) {
            textView.setText(context.getText(AbstractC0763bK.e0));
            textView2.setText("");
            return view;
        }
        DateTimeSuggestion dateTimeSuggestion = (DateTimeSuggestion) getItem(i);
        textView.setText(dateTimeSuggestion.b);
        textView2.setText(dateTimeSuggestion.c);
        return view;
    }
}
