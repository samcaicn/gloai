package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgBhTipPop_ViewBinding implements Unbinder {
    public ScTgBhTipPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgBhTipPop a;

        public a(ScTgBhTipPop_ViewBinding scTgBhTipPop_ViewBinding, ScTgBhTipPop scTgBhTipPop) {
            this.a = scTgBhTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScTgBhTipPop_ViewBinding(ScTgBhTipPop scTgBhTipPop, View view) {
        this.a = scTgBhTipPop;
        scTgBhTipPop.tvTipTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365529, "field 'tvTipTitle'", TextView.class);
        scTgBhTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        scTgBhTipPop.tvXzTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xz_title, "field 'tvXzTitle'", TextView.class);
        scTgBhTipPop.tvCj = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_cj, "field 'tvCj'", TextView.class);
        scTgBhTipPop.tvGj = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_gj, "field 'tvGj'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scTgBhTipPop));
    }

    @CallSuper
    public void unbind() {
        ScTgBhTipPop scTgBhTipPop = this.a;
        if (scTgBhTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scTgBhTipPop.tvTipTitle = null;
        scTgBhTipPop.tvTipContent = null;
        scTgBhTipPop.tvXzTitle = null;
        scTgBhTipPop.tvCj = null;
        scTgBhTipPop.tvGj = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
