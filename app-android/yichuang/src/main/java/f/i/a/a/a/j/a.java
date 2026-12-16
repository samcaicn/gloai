package f.i.a.a.a.j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import l.m.b.f;

/* compiled from: AdapterUtils.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a {
    public static final View a(ViewGroup viewGroup, @LayoutRes int i) {
        f.f(viewGroup, "$this$getItemView");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        f.b(inflate, "LayoutInflater.from(this…layoutResId, this, false)");
        return inflate;
    }
}
