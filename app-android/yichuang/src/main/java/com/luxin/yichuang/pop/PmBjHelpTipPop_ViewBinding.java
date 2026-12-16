package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PmBjHelpTipPop_ViewBinding implements Unbinder {
    public PmBjHelpTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PmBjHelpTipPop a;

        public a(PmBjHelpTipPop_ViewBinding pmBjHelpTipPop_ViewBinding, PmBjHelpTipPop pmBjHelpTipPop) {
            this.a = pmBjHelpTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ PmBjHelpTipPop a;

        public b(PmBjHelpTipPop_ViewBinding pmBjHelpTipPop_ViewBinding, PmBjHelpTipPop pmBjHelpTipPop) {
            this.a = pmBjHelpTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PmBjHelpTipPop_ViewBinding(PmBjHelpTipPop pmBjHelpTipPop, View view) {
        this.a = pmBjHelpTipPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_affirm, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, pmBjHelpTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, pmBjHelpTipPop));
    }

    @CallSuper
    public void unbind() {
        if (this.a == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
