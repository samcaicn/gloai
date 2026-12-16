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
public class ScTgShenHeOkActivity_ViewBinding implements Unbinder {
    public ScTgShenHeOkActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgShenHeOkActivity a;

        public a(ScTgShenHeOkActivity_ViewBinding scTgShenHeOkActivity_ViewBinding, ScTgShenHeOkActivity scTgShenHeOkActivity) {
            this.a = scTgShenHeOkActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgShenHeOkActivity a;

        public b(ScTgShenHeOkActivity_ViewBinding scTgShenHeOkActivity_ViewBinding, ScTgShenHeOkActivity scTgShenHeOkActivity) {
            this.a = scTgShenHeOkActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgShenHeOkActivity a;

        public c(ScTgShenHeOkActivity_ViewBinding scTgShenHeOkActivity_ViewBinding, ScTgShenHeOkActivity scTgShenHeOkActivity) {
            this.a = scTgShenHeOkActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ ScTgShenHeOkActivity a;

        public d(ScTgShenHeOkActivity_ViewBinding scTgShenHeOkActivity_ViewBinding, ScTgShenHeOkActivity scTgShenHeOkActivity) {
            this.a = scTgShenHeOkActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ScTgShenHeOkActivity_ViewBinding(ScTgShenHeOkActivity scTgShenHeOkActivity, View view) {
        this.a = scTgShenHeOkActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.tab_tg_cj, "field 'tabTgCj' and method 'onClick'");
        scTgShenHeOkActivity.tabTgCj = (TextView) Utils.castView(findRequiredView, R.id.tab_tg_cj, "field 'tabTgCj'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, scTgShenHeOkActivity));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tab_tg_cjz, "field 'tabTgCjz' and method 'onClick'");
        scTgShenHeOkActivity.tabTgCjz = (TextView) Utils.castView(findRequiredView2, R.id.tab_tg_cjz, "field 'tabTgCjz'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, scTgShenHeOkActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tab_tg_gj, "field 'tabTgGj' and method 'onClick'");
        scTgShenHeOkActivity.tabTgGj = (TextView) Utils.castView(findRequiredView3, R.id.tab_tg_gj, "field 'tabTgGj'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, scTgShenHeOkActivity));
        scTgShenHeOkActivity.viewPagerTg = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_tg, "field 'viewPagerTg'", ViewPager.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_help, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, scTgShenHeOkActivity));
    }

    @CallSuper
    public void unbind() {
        ScTgShenHeOkActivity scTgShenHeOkActivity = this.a;
        if (scTgShenHeOkActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        scTgShenHeOkActivity.tabTgCj = null;
        scTgShenHeOkActivity.tabTgCjz = null;
        scTgShenHeOkActivity.tabTgGj = null;
        scTgShenHeOkActivity.viewPagerTg = null;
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
