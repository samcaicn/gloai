package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelTcTypePop_ViewBinding implements Unbinder {
    public SelTcTypePop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f64f;
    public View g;
    public View h;
    public View i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcTypePop a;

        public a(SelTcTypePop_ViewBinding selTcTypePop_ViewBinding, SelTcTypePop selTcTypePop) {
            this.a = selTcTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcTypePop a;

        public b(SelTcTypePop_ViewBinding selTcTypePop_ViewBinding, SelTcTypePop selTcTypePop) {
            this.a = selTcTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcTypePop a;

        public c(SelTcTypePop_ViewBinding selTcTypePop_ViewBinding, SelTcTypePop selTcTypePop) {
            this.a = selTcTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcTypePop a;

        public d(SelTcTypePop_ViewBinding selTcTypePop_ViewBinding, SelTcTypePop selTcTypePop) {
            this.a = selTcTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcTypePop a;

        public e(SelTcTypePop_ViewBinding selTcTypePop_ViewBinding, SelTcTypePop selTcTypePop) {
            this.a = selTcTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcTypePop a;

        public f(SelTcTypePop_ViewBinding selTcTypePop_ViewBinding, SelTcTypePop selTcTypePop) {
            this.a = selTcTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcTypePop a;

        public g(SelTcTypePop_ViewBinding selTcTypePop_ViewBinding, SelTcTypePop selTcTypePop) {
            this.a = selTcTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ SelTcTypePop a;

        public h(SelTcTypePop_ViewBinding selTcTypePop_ViewBinding, SelTcTypePop selTcTypePop) {
            this.a = selTcTypePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SelTcTypePop_ViewBinding(SelTcTypePop selTcTypePop, View view) {
        this.a = selTcTypePop;
        selTcTypePop.rlRootView = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_root_view, "field 'rlRootView'", RelativeLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_tc_qp, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, selTcTypePop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_tc_xf, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, selTcTypePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_tc_ps, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, selTcTypePop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.iv_xf, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, selTcTypePop));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.iv_qp, "method 'onClick'");
        this.f64f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, selTcTypePop));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.iv_ps, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, selTcTypePop));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.iv_close_pop, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, selTcTypePop));
        View findRequiredView8 = Utils.findRequiredView(view, R.id.fl_xf_sm, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, selTcTypePop));
    }

    @CallSuper
    public void unbind() {
        SelTcTypePop selTcTypePop = this.a;
        if (selTcTypePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        selTcTypePop.rlRootView = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f64f.setOnClickListener(null);
        this.f64f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
    }
}
