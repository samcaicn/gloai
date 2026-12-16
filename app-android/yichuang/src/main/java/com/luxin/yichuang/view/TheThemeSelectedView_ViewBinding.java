package com.luxin.yichuang.view;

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
public class TheThemeSelectedView_ViewBinding implements Unbinder {
    public TheThemeSelectedView a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TheThemeSelectedView a;

        public a(TheThemeSelectedView_ViewBinding theThemeSelectedView_ViewBinding, TheThemeSelectedView theThemeSelectedView) {
            this.a = theThemeSelectedView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TheThemeSelectedView a;

        public b(TheThemeSelectedView_ViewBinding theThemeSelectedView_ViewBinding, TheThemeSelectedView theThemeSelectedView) {
            this.a = theThemeSelectedView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TheThemeSelectedView a;

        public c(TheThemeSelectedView_ViewBinding theThemeSelectedView_ViewBinding, TheThemeSelectedView theThemeSelectedView) {
            this.a = theThemeSelectedView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ TheThemeSelectedView a;

        public d(TheThemeSelectedView_ViewBinding theThemeSelectedView_ViewBinding, TheThemeSelectedView theThemeSelectedView) {
            this.a = theThemeSelectedView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TheThemeSelectedView_ViewBinding(TheThemeSelectedView theThemeSelectedView, View view) {
        this.a = theThemeSelectedView;
        theThemeSelectedView.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        theThemeSelectedView.tvThemeName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_theme_name, "field 'tvThemeName'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_close, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, theThemeSelectedView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.fl_add_zt, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, theThemeSelectedView));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_zt_xz, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, theThemeSelectedView));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.fl_zt_gl, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, theThemeSelectedView));
    }

    @CallSuper
    public void unbind() {
        TheThemeSelectedView theThemeSelectedView = this.a;
        if (theThemeSelectedView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        theThemeSelectedView.viewPager = null;
        theThemeSelectedView.tvThemeName = null;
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
