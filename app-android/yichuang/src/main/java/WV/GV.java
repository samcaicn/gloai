package WV;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GV implements LC {
    public CC a;
    public EC b;
    public final /* synthetic */ Toolbar c;

    public GV(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // WV.LC
    public final boolean c() {
        return false;
    }

    @Override // WV.LC
    public final boolean d(EC ec) {
        Toolbar toolbar = this.c;
        toolbar.removeView(toolbar.i);
        toolbar.removeView(toolbar.h);
        toolbar.i = null;
        ArrayList arrayList = toolbar.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        ec.B = false;
        ec.n.o(false);
        toolbar.y();
        return true;
    }

    @Override // WV.LC
    public final void e() {
        if (this.b != null) {
            CC cc = this.a;
            if (cc != null) {
                int size = cc.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            d(this.b);
        }
    }

    @Override // WV.LC
    public final boolean g(EC ec) {
        Toolbar toolbar = this.c;
        if (toolbar.h == null) {
            Y2 y2 = new Y2(toolbar.getContext(), SJ.u);
            toolbar.h = y2;
            y2.setImageDrawable(toolbar.f);
            toolbar.h.setContentDescription(toolbar.g);
            HV e = Toolbar.e();
            e.a = (toolbar.n & 112) | 8388611;
            e.b = 2;
            toolbar.h.setLayoutParams(e);
            toolbar.h.setOnClickListener(new EV(toolbar));
        }
        ViewParent parent = toolbar.h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.h);
            }
            toolbar.addView(toolbar.h);
        }
        View view = ec.z;
        if (view == null) {
            view = null;
        }
        toolbar.i = view;
        this.b = ec;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.i);
            }
            HV e2 = Toolbar.e();
            e2.a = (toolbar.n & 112) | 8388611;
            e2.b = 2;
            toolbar.i.setLayoutParams(e2);
            toolbar.addView(toolbar.i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((HV) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.E.add(childAt);
            }
        }
        toolbar.requestLayout();
        ec.B = true;
        ec.n.o(false);
        toolbar.y();
        return true;
    }

    @Override // WV.LC
    public final boolean i(IR ir) {
        return false;
    }

    @Override // WV.LC
    public final void j(Context context, CC cc) {
        EC ec;
        CC cc2 = this.a;
        if (cc2 != null && (ec = this.b) != null) {
            cc2.d(ec);
        }
        this.a = cc;
    }

    @Override // WV.LC
    public final void b(CC cc, boolean z) {
    }
}
