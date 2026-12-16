package WV;

import android.R;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.Spinner;
import android.widget.TextView;
import java.util.Arrays;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Bo, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0040Bo extends ArrayAdapter {
    public C2268yo a;
    public List b;
    public final C0014Ao c;
    public final /* synthetic */ C0092Do d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0040Bo(C0092Do c0092Do, C1693po[] c1693poArr) {
        super(c0092Do.c0, 0);
        this.d = c0092Do;
        this.a = new C2268yo("");
        this.b = Arrays.asList(c1693poArr);
        this.c = new C0014Ao(this, c1693poArr);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final int getCount() {
        return this.b.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Filterable
    public final Filter getFilter() {
        return this.c;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final Object getItem(int i) {
        return (C1693po) this.b.get(i);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        if (((C1693po) this.b.get(i)) == null) {
            return 0;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.widget.AdapterView, android.widget.Spinner] */
    /* JADX WARN: Type inference failed for: r6v14, types: [int] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v26 */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        ArrayAdapter arrayAdapter;
        ?? r6;
        C1693po c1693po = (C1693po) this.b.get(i);
        int itemViewType = getItemViewType(i);
        C0092Do c0092Do = this.d;
        if (itemViewType == 0) {
            if (view == null) {
                view = c0092Do.i().inflate(YJ.z, (ViewGroup) null);
            }
            ((TextView) view.findViewById(WJ.e0)).setText("By enabling these features, you could lose app data or compromise your security or privacy. Enabled features apply to WebViews across all apps on the device.");
            return view;
        }
        if (view == null) {
            view = c0092Do.i().inflate(YJ.P, (ViewGroup) null);
        }
        TextView textView = (TextView) view.findViewById(WJ.b0);
        SpannableString a = this.a.a(c1693po.a);
        String str = c1693po.c;
        if (str != null) {
            textView.setText(new SpannableStringBuilder(a).append((CharSequence) "=".concat(str)));
        } else {
            textView.setText(a);
        }
        ((TextView) view.findViewById(WJ.a0)).setText(this.a.a(c1693po.b));
        ?? r5 = (Spinner) view.findViewById(WJ.d0);
        r5.setEnabled(c0092Do.Y);
        boolean z = c1693po.d;
        if (z) {
            arrayAdapter = new ArrayAdapter(c0092Do.c0, YJ.y, C0092Do.e0);
        } else {
            arrayAdapter = new ArrayAdapter(c0092Do.c0, YJ.y, C0092Do.f0);
        }
        arrayAdapter.setDropDownViewResource(R.layout.select_dialog_singlechoice);
        r5.setAdapter(arrayAdapter);
        String str2 = c1693po.a;
        if (z) {
            Boolean bool = (Boolean) c0092Do.a0.get(str2);
            if (bool == null) {
                r6 = 0;
            } else if (bool.booleanValue()) {
                r6 = 1;
            } else {
                r6 = 2;
            }
        } else {
            r6 = Boolean.TRUE.equals((Boolean) c0092Do.a0.get(str2));
        }
        r5.setSelection(r6);
        r5.setOnItemSelectedListener(new C2332zo(c0092Do, c1693po));
        TextView textView2 = (TextView) view.findViewById(WJ.b0);
        if (r6 == 0) {
            textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            return view;
        }
        textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(VJ.T, 0, 0, 0);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 2;
    }
}
