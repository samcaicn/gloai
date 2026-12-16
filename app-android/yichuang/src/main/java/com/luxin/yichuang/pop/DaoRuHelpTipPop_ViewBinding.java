package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DaoRuHelpTipPop_ViewBinding implements Unbinder {
    public DaoRuHelpTipPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ DaoRuHelpTipPop a;

        public a(DaoRuHelpTipPop_ViewBinding daoRuHelpTipPop_ViewBinding, DaoRuHelpTipPop daoRuHelpTipPop) {
            this.a = daoRuHelpTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ DaoRuHelpTipPop a;

        public b(DaoRuHelpTipPop_ViewBinding daoRuHelpTipPop_ViewBinding, DaoRuHelpTipPop daoRuHelpTipPop) {
            this.a = daoRuHelpTipPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public DaoRuHelpTipPop_ViewBinding(DaoRuHelpTipPop daoRuHelpTipPop, View view) {
        this.a = daoRuHelpTipPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_affirm, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, daoRuHelpTipPop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131364579, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, daoRuHelpTipPop));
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
