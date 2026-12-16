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
public class JhTipPop_ViewBinding implements Unbinder {
    public JhTipPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ JhTipPop a;

        public a(JhTipPop_ViewBinding jhTipPop_ViewBinding, JhTipPop jhTipPop) {
            this.a = jhTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public JhTipPop_ViewBinding(JhTipPop jhTipPop, View view) {
        this.a = jhTipPop;
        jhTipPop.tvSuccessText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_success_text, "field 'tvSuccessText'", TextView.class);
        jhTipPop.tvTipContent = (TextView) Utils.findRequiredViewAsType(view, 2131365528, "field 'tvTipContent'", TextView.class);
        jhTipPop.tvSuccessTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_success_tip, "field 'tvSuccessTip'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onClick'");
        jhTipPop.tvAffirm = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvAffirm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, jhTipPop));
    }

    @CallSuper
    public void unbind() {
        JhTipPop jhTipPop = this.a;
        if (jhTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        jhTipPop.tvSuccessText = null;
        jhTipPop.tvTipContent = null;
        jhTipPop.tvSuccessTip = null;
        jhTipPop.tvAffirm = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
