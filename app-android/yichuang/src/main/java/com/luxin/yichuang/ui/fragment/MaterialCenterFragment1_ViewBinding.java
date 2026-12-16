package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.MyTabView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialCenterFragment1_ViewBinding implements Unbinder {
    public MaterialCenterFragment1 a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialCenterFragment1 a;

        public a(MaterialCenterFragment1_ViewBinding materialCenterFragment1_ViewBinding, MaterialCenterFragment1 materialCenterFragment1) {
            this.a = materialCenterFragment1;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialCenterFragment1 a;

        public b(MaterialCenterFragment1_ViewBinding materialCenterFragment1_ViewBinding, MaterialCenterFragment1 materialCenterFragment1) {
            this.a = materialCenterFragment1;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialCenterFragment1 a;

        public c(MaterialCenterFragment1_ViewBinding materialCenterFragment1_ViewBinding, MaterialCenterFragment1 materialCenterFragment1) {
            this.a = materialCenterFragment1;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MaterialCenterFragment1_ViewBinding(MaterialCenterFragment1 materialCenterFragment1, View view) {
        this.a = materialCenterFragment1;
        View findRequiredView = Utils.findRequiredView(view, R.id.tab_gf_sc, "field 'tabGfSc' and method 'onClick'");
        materialCenterFragment1.tabGfSc = (MyTabView) Utils.castView(findRequiredView, R.id.tab_gf_sc, "field 'tabGfSc'", MyTabView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, materialCenterFragment1));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tab_vip_tg, "field 'tabVipTg' and method 'onClick'");
        materialCenterFragment1.tabVipTg = (MyTabView) Utils.castView(findRequiredView2, R.id.tab_vip_tg, "field 'tabVipTg'", MyTabView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, materialCenterFragment1));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tab_td_sc, "field 'tabTdSc' and method 'onClick'");
        materialCenterFragment1.tabTdSc = (MyTabView) Utils.castView(findRequiredView3, R.id.tab_td_sc, "field 'tabTdSc'", MyTabView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, materialCenterFragment1));
        materialCenterFragment1.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        materialCenterFragment1.llScRoot = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_sc_root, "field 'llScRoot'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        MaterialCenterFragment1 materialCenterFragment1 = this.a;
        if (materialCenterFragment1 == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialCenterFragment1.tabGfSc = null;
        materialCenterFragment1.tabVipTg = null;
        materialCenterFragment1.tabTdSc = null;
        materialCenterFragment1.viewPager = null;
        materialCenterFragment1.llScRoot = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
