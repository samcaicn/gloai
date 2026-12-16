package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgShenHeActivity_ViewBinding implements Unbinder {
    public ScTgShenHeActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgShenHeActivity a;

        public a(ScTgShenHeActivity_ViewBinding scTgShenHeActivity_ViewBinding, ScTgShenHeActivity scTgShenHeActivity) {
            this.a = scTgShenHeActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgShenHeActivity a;

        public b(ScTgShenHeActivity_ViewBinding scTgShenHeActivity_ViewBinding, ScTgShenHeActivity scTgShenHeActivity) {
            this.a = scTgShenHeActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgShenHeActivity a;

        public c(ScTgShenHeActivity_ViewBinding scTgShenHeActivity_ViewBinding, ScTgShenHeActivity scTgShenHeActivity) {
            this.a = scTgShenHeActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgShenHeActivity a;

        public d(ScTgShenHeActivity_ViewBinding scTgShenHeActivity_ViewBinding, ScTgShenHeActivity scTgShenHeActivity) {
            this.a = scTgShenHeActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScTgShenHeActivity_ViewBinding(ScTgShenHeActivity scTgShenHeActivity, View view) {
        this.a = scTgShenHeActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.tab_tg_cj, "field 'tabTgCj' and method 'onClick'");
        scTgShenHeActivity.tabTgCj = (TextView) Utils.castView(findRequiredView, R.id.tab_tg_cj, "field 'tabTgCj'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scTgShenHeActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tab_tg_cjz, "field 'tabTgCjz' and method 'onClick'");
        scTgShenHeActivity.tabTgCjz = (TextView) Utils.castView(findRequiredView2, R.id.tab_tg_cjz, "field 'tabTgCjz'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scTgShenHeActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tab_tg_gj, "field 'tabTgGj' and method 'onClick'");
        scTgShenHeActivity.tabTgGj = (TextView) Utils.castView(findRequiredView3, R.id.tab_tg_gj, "field 'tabTgGj'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scTgShenHeActivity));
        scTgShenHeActivity.viewPagerTg = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_tg, "field 'viewPagerTg'", ViewPager.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_help, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, scTgShenHeActivity));
    }

    @CallSuper
    public void unbind() {
        ScTgShenHeActivity scTgShenHeActivity = this.a;
        if (scTgShenHeActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scTgShenHeActivity.tabTgCj = null;
        scTgShenHeActivity.tabTgCjz = null;
        scTgShenHeActivity.tabTgGj = null;
        scTgShenHeActivity.viewPagerTg = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
    }
}
