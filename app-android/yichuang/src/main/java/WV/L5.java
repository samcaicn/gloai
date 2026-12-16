package WV;

import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import java.util.ArrayList;
import org.chromium.components.autofill.AutofillProvider;
import org.chromium.ui.base.ViewAndroidDelegate;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class L5 extends C0114Ek implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, PopupWindow.OnDismissListener {
    public final C1299je b;
    public final O5 c;
    public ArrayList d;
    public final J5 e;

    public L5(C1299je c1299je, View view, O5 o5) {
        super(c1299je, view);
        this.e = new J5(this);
        this.b = c1299je;
        this.c = o5;
        this.a.i.setOnItemClickListener(this);
        this.a.g.i.b(this);
        ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1 = this.a.g;
        viewOnTouchListenerC1259j1.getClass();
        viewOnTouchListenerC1259j1.f.setOutsideTouchable(false);
        this.a.f = c1299je.getString(AbstractC0763bK.r);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        AutofillProvider autofillProvider = this.c.a;
        ViewAndroidDelegate H = autofillProvider.c.H();
        if (H != null) {
            H.removeView(autofillProvider.l);
        }
        autofillProvider.l = null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int indexOf = this.d.indexOf(((C5) adapterView.getAdapter()).getItem(i));
        AutofillProvider autofillProvider = this.c.a;
        String str = autofillProvider.j[indexOf].a;
        long j2 = autofillProvider.e;
        if (j2 != 0) {
            J.N.VJO(41, j2, str);
        }
        autofillProvider.hideDatalistPopup();
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        ((X5) ((AbstractC0088Dk) ((C5) adapterView.getAdapter()).getItem(i))).getClass();
        return false;
    }
}
