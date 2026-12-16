package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.MyTabView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScPtVipActivity_ViewBinding implements Unbinder {
    public ScPtVipActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f127f;
    public View g;
    public View h;
    public View i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipActivity a;

        public a(ScPtVipActivity_ViewBinding scPtVipActivity_ViewBinding, ScPtVipActivity scPtVipActivity) {
            this.a = scPtVipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipActivity a;

        public b(ScPtVipActivity_ViewBinding scPtVipActivity_ViewBinding, ScPtVipActivity scPtVipActivity) {
            this.a = scPtVipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipActivity a;

        public c(ScPtVipActivity_ViewBinding scPtVipActivity_ViewBinding, ScPtVipActivity scPtVipActivity) {
            this.a = scPtVipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipActivity a;

        public d(ScPtVipActivity_ViewBinding scPtVipActivity_ViewBinding, ScPtVipActivity scPtVipActivity) {
            this.a = scPtVipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipActivity a;

        public e(ScPtVipActivity_ViewBinding scPtVipActivity_ViewBinding, ScPtVipActivity scPtVipActivity) {
            this.a = scPtVipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipActivity a;

        public f(ScPtVipActivity_ViewBinding scPtVipActivity_ViewBinding, ScPtVipActivity scPtVipActivity) {
            this.a = scPtVipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipActivity a;

        public g(ScPtVipActivity_ViewBinding scPtVipActivity_ViewBinding, ScPtVipActivity scPtVipActivity) {
            this.a = scPtVipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ ScPtVipActivity a;

        public h(ScPtVipActivity_ViewBinding scPtVipActivity_ViewBinding, ScPtVipActivity scPtVipActivity) {
            this.a = scPtVipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScPtVipActivity_ViewBinding(ScPtVipActivity scPtVipActivity, View view) {
        this.a = scPtVipActivity;
        scPtVipActivity.editSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search, "field 'editSearch'", EditText.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tab_yet_jh, "field 'tabYetJh' and method 'onClick'");
        scPtVipActivity.tabYetJh = (MyTabView) Utils.castView(findRequiredView, R.id.tab_yet_jh, "field 'tabYetJh'", MyTabView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scPtVipActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tab_no_jh, "field 'tabNoJh' and method 'onClick'");
        scPtVipActivity.tabNoJh = (MyTabView) Utils.castView(findRequiredView2, R.id.tab_no_jh, "field 'tabNoJh'", MyTabView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scPtVipActivity));
        scPtVipActivity.rvJhm = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_jhm, "field 'rvJhm'", RecyclerView.class);
        scPtVipActivity.flRv = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_rv, "field 'flRv'", FrameLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_sel_more, "field 'tvSelMore' and method 'onClick'");
        scPtVipActivity.tvSelMore = (TextView) Utils.castView(findRequiredView3, R.id.tv_sel_more, "field 'tvSelMore'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scPtVipActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_sel_one, "field 'tvSelOne' and method 'onClick'");
        scPtVipActivity.tvSelOne = (TextView) Utils.castView(findRequiredView4, R.id.tv_sel_one, "field 'tvSelOne'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, scPtVipActivity));
        scPtVipActivity.rvJhmMore = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_jhm_more, "field 'rvJhmMore'", RecyclerView.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_skip_sc, "method 'onClick'");
        this.f127f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, scPtVipActivity));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tv_search, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, scPtVipActivity));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.tv_copy_wa, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, scPtVipActivity));
        View findRequiredView8 = Utils.findRequiredView(view, R.id.tv_skip_sc_more_cunt, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, scPtVipActivity));
    }

    @CallSuper
    public void unbind() {
        ScPtVipActivity scPtVipActivity = this.a;
        if (scPtVipActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scPtVipActivity.editSearch = null;
        scPtVipActivity.tabYetJh = null;
        scPtVipActivity.tabNoJh = null;
        scPtVipActivity.rvJhm = null;
        scPtVipActivity.flRv = null;
        scPtVipActivity.tvSelMore = null;
        scPtVipActivity.tvSelOne = null;
        scPtVipActivity.rvJhmMore = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f127f.setOnClickListener(null);
        this.f127f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
    }
}
