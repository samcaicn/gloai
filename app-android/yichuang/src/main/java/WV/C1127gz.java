package WV;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1127gz extends QD {
    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        for (int i = 0; i < this.a.b.size(); i++) {
            if (!isEnabled(i)) {
                return false;
            }
        }
        return true;
    }

    @Override // WV.QD, android.widget.Adapter
    public final long getItemId(int i) {
        return ((PA) this.a.b.get(i)).b.b(AbstractC1192hz.h);
    }

    @Override // WV.QD, android.widget.Adapter
    public final View getView(final int i, View view, final ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        view2.setOnClickListener(new View.OnClickListener() { // from class: WV.fz
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ArrayList arrayList = C1127gz.this.a.b;
                ((ListView) viewGroup).performItemClick(view3, i, ((PA) arrayList.get(r1)).b.b(AbstractC1192hz.h));
            }
        });
        view2.setEnabled(isEnabled(i));
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        if (getItemViewType(i) != 0 && ((PA) this.a.b.get(i)).b.d(AbstractC1192hz.k)) {
            return true;
        }
        return false;
    }
}
