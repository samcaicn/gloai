package WV;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.io.File;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import org.chromium.android_webview.services.AwNetLogService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EE extends ArrayAdapter {
    public final ArrayList a;
    public final /* synthetic */ FE b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EE(FE fe, ArrayList arrayList) {
        super(fe.Y, 0);
        this.b = fe;
        this.a = arrayList;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final Object getItem(int i) {
        return (File) this.a.get(i);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.i().inflate(YJ.K, (ViewGroup) null);
        }
        File file = (File) this.a.get(i);
        TextView textView = (TextView) view.findViewById(WJ.Y);
        ArrayList arrayList = FE.a0;
        textView.setText(file.getName().split("_", 3)[2].substring(0, r1.length() - 5));
        TextView textView2 = (TextView) view.findViewById(WJ.Z);
        textView2.setText(DateFormat.getDateTimeInstance().format(new Date(AwNetLogService.a(file.getName()).longValue())));
        TextView textView3 = (TextView) view.findViewById(WJ.X);
        textView3.setText(String.format(Locale.US, "%.2f MB", Double.valueOf(file.length() / 1048576)));
        CE ce = new CE(this, i);
        textView.setOnClickListener(ce);
        textView2.setOnClickListener(ce);
        textView3.setOnClickListener(ce);
        return view;
    }
}
