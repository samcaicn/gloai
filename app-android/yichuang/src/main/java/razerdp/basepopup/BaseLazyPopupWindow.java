package razerdp.basepopup;

import android.util.Pair;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class BaseLazyPopupWindow extends BasePopupWindow {

    /* renamed from: k, reason: collision with root package name */
    public boolean f624k;

    /* renamed from: l, reason: collision with root package name */
    public Pair<Integer, Integer> f625l;

    @Override // razerdp.basepopup.BasePopupWindow
    public void d0(View view, boolean z) {
        if (!this.f624k) {
            e0();
        }
        super.d0(view, z);
    }

    public final void e0() {
        this.f624k = true;
        Pair<Integer, Integer> pair = this.f625l;
        if (pair != null) {
            n(((Integer) pair.first).intValue(), ((Integer) this.f625l.second).intValue());
            this.f625l = null;
        } else {
            n(0, 0);
        }
    }

    @Override // razerdp.basepopup.BasePopupWindow
    public void n(int i2, int i3) {
        if (this.f624k) {
            super.n(i2, i3);
        }
    }

    @Override // razerdp.basepopup.BasePopupWindow
    public void s(Object obj, int i2, int i3) {
        super.s(obj, i2, i3);
        this.f625l = Pair.create(Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
