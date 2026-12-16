package WV;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import java.util.LinkedHashMap;
import org.chromium.ui.base.ViewAndroidDelegate;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class F9 extends ViewAndroidDelegate {
    public final LinkedHashMap g;
    public final AbstractC1073g7 h;
    public final S8 i;

    public F9(ViewGroup viewGroup, AbstractC1073g7 abstractC1073g7, S8 s8) {
        super(viewGroup);
        this.g = new LinkedHashMap();
        this.h = abstractC1073g7;
        this.i = s8;
    }

    @Override // org.chromium.ui.base.ViewAndroidDelegate
    public final View acquireView() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return null;
        }
        View view = new View(viewGroup.getContext());
        viewGroup.addView(view);
        this.g.put(view, null);
        return view;
    }

    @Override // org.chromium.ui.base.ViewAndroidDelegate
    public final void onBackgroundColorChanged(int i) {
        AbstractC1073g7 abstractC1073g7 = this.h;
        abstractC1073g7.getClass();
        if (i == 0) {
            i = 1;
        }
        abstractC1073g7.b = i;
    }

    @Override // org.chromium.ui.base.ViewAndroidDelegate
    public final void removeView(View view) {
        this.g.remove(view);
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    @Override // org.chromium.ui.base.ViewAndroidDelegate
    public final void setViewPosition(View view, float f, float f2, float f3, float f4, int i, int i2) {
        ViewGroup viewGroup = this.b;
        LinkedHashMap linkedHashMap = this.g;
        if (linkedHashMap.containsKey(view) && viewGroup != null) {
            linkedHashMap.put(view, new E9(f, f2, f3, f4, i, i2));
            if (viewGroup instanceof FrameLayout) {
                super.setViewPosition(view, f, f2, f3, f4, i, i2);
                return;
            }
            S8 s8 = this.i;
            view.setLayoutParams(new AbsoluteLayout.LayoutParams(Math.round(f3), Math.round(f4), i + s8.b, i2 + s8.c));
        }
    }
}
