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
public class MaterialVipTgFragment_ViewBinding implements Unbinder {
    public MaterialVipTgFragment a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f153f;
    public View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialVipTgFragment a;

        public a(MaterialVipTgFragment_ViewBinding materialVipTgFragment_ViewBinding, MaterialVipTgFragment materialVipTgFragment) {
            this.a = materialVipTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialVipTgFragment a;

        public b(MaterialVipTgFragment_ViewBinding materialVipTgFragment_ViewBinding, MaterialVipTgFragment materialVipTgFragment) {
            this.a = materialVipTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialVipTgFragment a;

        public c(MaterialVipTgFragment_ViewBinding materialVipTgFragment_ViewBinding, MaterialVipTgFragment materialVipTgFragment) {
            this.a = materialVipTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialVipTgFragment a;

        public d(MaterialVipTgFragment_ViewBinding materialVipTgFragment_ViewBinding, MaterialVipTgFragment materialVipTgFragment) {
            this.a = materialVipTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialVipTgFragment a;

        public e(MaterialVipTgFragment_ViewBinding materialVipTgFragment_ViewBinding, MaterialVipTgFragment materialVipTgFragment) {
            this.a = materialVipTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialVipTgFragment a;

        public f(MaterialVipTgFragment_ViewBinding materialVipTgFragment_ViewBinding, MaterialVipTgFragment materialVipTgFragment) {
            this.a = materialVipTgFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MaterialVipTgFragment_ViewBinding(MaterialVipTgFragment materialVipTgFragment, View view) {
        this.a = materialVipTgFragment;
        View findRequiredView = Utils.findRequiredView(view, R.id.tab_tg_new, "field 'tabTgNew' and method 'onClick'");
        materialVipTgFragment.tabTgNew = (TextView) Utils.castView(findRequiredView, R.id.tab_tg_new, "field 'tabTgNew'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, materialVipTgFragment));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tab_tg_cj, "field 'tabTgCj' and method 'onClick'");
        materialVipTgFragment.tabTgCj = (TextView) Utils.castView(findRequiredView2, R.id.tab_tg_cj, "field 'tabTgCj'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, materialVipTgFragment));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tab_tg_cjz, "field 'tabTgCjz' and method 'onClick'");
        materialVipTgFragment.tabTgCjz = (TextView) Utils.castView(findRequiredView3, R.id.tab_tg_cjz, "field 'tabTgCjz'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, materialVipTgFragment));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tab_tg_sp_gj, "field 'tabTgSpGj' and method 'onClick'");
        materialVipTgFragment.tabTgSpGj = (TextView) Utils.castView(findRequiredView4, R.id.tab_tg_sp_gj, "field 'tabTgSpGj'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, materialVipTgFragment));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tab_tg_tp_gj, "field 'tabTgTpGj' and method 'onClick'");
        materialVipTgFragment.tabTgTpGj = (TextView) Utils.castView(findRequiredView5, R.id.tab_tg_tp_gj, "field 'tabTgTpGj'", TextView.class);
        this.f153f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, materialVipTgFragment));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.tab_tg_svga_gj, "field 'tabTgSvgaGj' and method 'onClick'");
        materialVipTgFragment.tabTgSvgaGj = (TextView) Utils.castView(findRequiredView6, R.id.tab_tg_svga_gj, "field 'tabTgSvgaGj'", TextView.class);
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, materialVipTgFragment));
        materialVipTgFragment.viewPagerTg = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_tg, "field 'viewPagerTg'", ViewPager.class);
    }

    @CallSuper
    public void unbind() {
        MaterialVipTgFragment materialVipTgFragment = this.a;
        if (materialVipTgFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialVipTgFragment.tabTgNew = null;
        materialVipTgFragment.tabTgCj = null;
        materialVipTgFragment.tabTgCjz = null;
        materialVipTgFragment.tabTgSpGj = null;
        materialVipTgFragment.tabTgTpGj = null;
        materialVipTgFragment.tabTgSvgaGj = null;
        materialVipTgFragment.viewPagerTg = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f153f.setOnClickListener(null);
        this.f153f = null;
        this.g.setOnClickListener(null);
        this.g = null;
    }
}
