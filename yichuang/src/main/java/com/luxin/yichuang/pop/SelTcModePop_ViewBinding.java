package com.luxin.yichuang.pop;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelTcModePop_ViewBinding implements Unbinder {
    public SelTcModePop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcModePop a;

        public a(SelTcModePop_ViewBinding selTcModePop_ViewBinding, SelTcModePop selTcModePop) {
            this.a = selTcModePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcModePop a;

        public b(SelTcModePop_ViewBinding selTcModePop_ViewBinding, SelTcModePop selTcModePop) {
            this.a = selTcModePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcModePop a;

        public c(SelTcModePop_ViewBinding selTcModePop_ViewBinding, SelTcModePop selTcModePop) {
            this.a = selTcModePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SelTcModePop_ViewBinding(SelTcModePop selTcModePop, View view) {
        this.a = selTcModePop;
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_tc_zn_tc_pop, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, selTcModePop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_tc_ys_tc_pop, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, selTcModePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_close_pop, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, selTcModePop));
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
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
