package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BindWxTipPop_ViewBinding implements Unbinder {
    public BindWxTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ BindWxTipPop a;

        public a(BindWxTipPop_ViewBinding bindWxTipPop_ViewBinding, BindWxTipPop bindWxTipPop) {
            this.a = bindWxTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ BindWxTipPop a;

        public b(BindWxTipPop_ViewBinding bindWxTipPop_ViewBinding, BindWxTipPop bindWxTipPop) {
            this.a = bindWxTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public BindWxTipPop_ViewBinding(BindWxTipPop bindWxTipPop, View view) {
        this.a = bindWxTipPop;
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onClick'");
        bindWxTipPop.tvAffirm = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvAffirm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, bindWxTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131362658, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, bindWxTipPop));
    }

    @CallSuper
    public void unbind() {
        BindWxTipPop bindWxTipPop = this.a;
        if (bindWxTipPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        bindWxTipPop.tvAffirm = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
