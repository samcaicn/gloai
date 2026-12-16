package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgSelActivity_ViewBinding implements Unbinder {
    public ScTgSelActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgSelActivity a;

        public a(ScTgSelActivity_ViewBinding scTgSelActivity_ViewBinding, ScTgSelActivity scTgSelActivity) {
            this.a = scTgSelActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgSelActivity a;

        public b(ScTgSelActivity_ViewBinding scTgSelActivity_ViewBinding, ScTgSelActivity scTgSelActivity) {
            this.a = scTgSelActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgSelActivity a;

        public c(ScTgSelActivity_ViewBinding scTgSelActivity_ViewBinding, ScTgSelActivity scTgSelActivity) {
            this.a = scTgSelActivity;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public ScTgSelActivity_ViewBinding(ScTgSelActivity scTgSelActivity, View view) {
        this.a = scTgSelActivity;
        View findRequiredView = Utils.findRequiredView(view, 2131364299, "field 'tvAffirm' and method 'onViewClicked'");
        scTgSelActivity.tvAffirm = (TextView) Utils.castView(findRequiredView, 2131364299, "field 'tvAffirm'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scTgSelActivity));
        scTgSelActivity.llCjz = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_cjz, "field 'llCjz'", LinearLayout.class);
        scTgSelActivity.rvZt = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_zt, "field 'rvZt'", RecyclerView.class);
        scTgSelActivity.llZtSon = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_zt_son, "field 'llZtSon'", LinearLayout.class);
        scTgSelActivity.rvZtSon = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_zt_son, "field 'rvZtSon'", RecyclerView.class);
        scTgSelActivity.rvCj = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_cj, "field 'rvCj'", RecyclerView.class);
        scTgSelActivity.llGj = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_gj, "field 'llGj'", LinearLayout.class);
        scTgSelActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        scTgSelActivity.viewLineMargin = Utils.findRequiredView(view, R.id.view_line_margin, "field 'viewLineMargin'");
        scTgSelActivity.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        scTgSelActivity.tvNoTgTip = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_no_tg_tip, "field 'tvNoTgTip'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_no_tg_reason, "field 'tvNoTgReason' and method 'onViewClicked'");
        scTgSelActivity.tvNoTgReason = (TextView) Utils.castView(findRequiredView2, R.id.tv_no_tg_reason, "field 'tvNoTgReason'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scTgSelActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_tg_me_sc, "field 'tvTgMeSc' and method 'onViewClicked'");
        scTgSelActivity.tvTgMeSc = (TextView) Utils.castView(findRequiredView3, R.id.tv_tg_me_sc, "field 'tvTgMeSc'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scTgSelActivity));
    }

    @CallSuper
    public void unbind() {
        ScTgSelActivity scTgSelActivity = this.a;
        if (scTgSelActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scTgSelActivity.tvAffirm = null;
        scTgSelActivity.llCjz = null;
        scTgSelActivity.rvZt = null;
        scTgSelActivity.llZtSon = null;
        scTgSelActivity.rvZtSon = null;
        scTgSelActivity.rvCj = null;
        scTgSelActivity.llGj = null;
        scTgSelActivity.tabLayout = null;
        scTgSelActivity.viewLineMargin = null;
        scTgSelActivity.viewPager = null;
        scTgSelActivity.tvNoTgTip = null;
        scTgSelActivity.tvNoTgReason = null;
        scTgSelActivity.tvTgMeSc = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
