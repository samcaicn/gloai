package f.i.a.a.a.h;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import l.m.b.f;

/* compiled from: SimpleLoadMoreView.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c extends b {
    @Override // f.i.a.a.a.h.b
    public View b(BaseViewHolder baseViewHolder) {
        f.f(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_load_complete_view);
    }

    @Override // f.i.a.a.a.h.b
    public View c(BaseViewHolder baseViewHolder) {
        f.f(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_load_end_view);
    }

    @Override // f.i.a.a.a.h.b
    public View d(BaseViewHolder baseViewHolder) {
        f.f(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_load_fail_view);
    }

    @Override // f.i.a.a.a.h.b
    public View e(BaseViewHolder baseViewHolder) {
        f.f(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_loading_view);
    }

    @Override // f.i.a.a.a.h.b
    public View f(ViewGroup viewGroup) {
        f.f(viewGroup, "parent");
        return f.i.a.a.a.j.a.a(viewGroup, R.layout.brvah_quick_view_load_more);
    }
}
