package com.luxin.yichuang.ui.fragment;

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
public class MaterialCenterFragment_ViewBinding implements Unbinder {
    public MaterialCenterFragment a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialCenterFragment a;

        public a(MaterialCenterFragment_ViewBinding materialCenterFragment_ViewBinding, MaterialCenterFragment materialCenterFragment) {
            this.a = materialCenterFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialCenterFragment a;

        public b(MaterialCenterFragment_ViewBinding materialCenterFragment_ViewBinding, MaterialCenterFragment materialCenterFragment) {
            this.a = materialCenterFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialCenterFragment a;

        public c(MaterialCenterFragment_ViewBinding materialCenterFragment_ViewBinding, MaterialCenterFragment materialCenterFragment) {
            this.a = materialCenterFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MaterialCenterFragment_ViewBinding(MaterialCenterFragment materialCenterFragment, View view) {
        this.a = materialCenterFragment;
        View findRequiredView = Utils.findRequiredView(view, R.id.tab_cj, "field 'tabCj' and method 'onClick'");
        materialCenterFragment.tabCj = (TextView) Utils.castView(findRequiredView, R.id.tab_cj, "field 'tabCj'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, materialCenterFragment));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tab_cjz, "field 'tabCjz' and method 'onClick'");
        materialCenterFragment.tabCjz = (TextView) Utils.castView(findRequiredView2, R.id.tab_cjz, "field 'tabCjz'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, materialCenterFragment));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tab_gj, "field 'tabGj' and method 'onClick'");
        materialCenterFragment.tabGj = (TextView) Utils.castView(findRequiredView3, R.id.tab_gj, "field 'tabGj'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, materialCenterFragment));
        materialCenterFragment.viewPagerGf = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_gf, "field 'viewPagerGf'", ViewPager.class);
    }

    @CallSuper
    public void unbind() {
        MaterialCenterFragment materialCenterFragment = this.a;
        if (materialCenterFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialCenterFragment.tabCj = null;
        materialCenterFragment.tabCjz = null;
        materialCenterFragment.tabGj = null;
        materialCenterFragment.viewPagerGf = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
