package WV;

import android.widget.Filter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ao, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0014Ao extends Filter {
    public final /* synthetic */ C1693po[] a;
    public final /* synthetic */ C0040Bo b;

    public C0014Ao(C0040Bo c0040Bo, C1693po[] c1693poArr) {
        this.a = c1693poArr;
        this.b = c0040Bo;
    }

    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String[] split;
        ArrayList arrayList = new ArrayList();
        String trim = charSequence.toString().toLowerCase(Locale.getDefault()).trim();
        if (trim.length() == 0) {
            split = new String[0];
        } else {
            split = trim.split("\\s+");
        }
        for (C1693po c1693po : this.a) {
            if (split.length != 0) {
                if (c1693po != null) {
                    String lowerCase = c1693po.a.toLowerCase(Locale.getDefault());
                    String lowerCase2 = c1693po.b.toLowerCase(Locale.getDefault());
                    for (String str : split) {
                        if (lowerCase.contains(str) || lowerCase2.contains(str)) {
                        }
                    }
                }
            }
            arrayList.add(c1693po);
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        filterResults.values = arrayList;
        filterResults.count = arrayList.size();
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        C2268yo c2268yo = new C2268yo(charSequence);
        C0040Bo c0040Bo = this.b;
        c0040Bo.a = c2268yo;
        c0040Bo.b = (List) filterResults.values;
        c0040Bo.notifyDataSetChanged();
        C0092Do c0092Do = c0040Bo.d;
        String[] strArr = C0092Do.e0;
        c0092Do.getClass();
    }
}
