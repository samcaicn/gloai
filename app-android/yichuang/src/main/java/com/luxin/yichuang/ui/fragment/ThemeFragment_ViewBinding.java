package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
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
public class ThemeFragment_ViewBinding implements Unbinder {
    public ThemeFragment a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ThemeFragment a;

        public a(ThemeFragment_ViewBinding themeFragment_ViewBinding, ThemeFragment themeFragment) {
            this.a = themeFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ThemeFragment_ViewBinding(ThemeFragment themeFragment, View view) {
        this.a = themeFragment;
        themeFragment.llSearchZt = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_search_zt, "field 'llSearchZt'", LinearLayout.class);
        themeFragment.editSearchZt = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_zt, "field 'editSearchZt'", EditText.class);
        themeFragment.rvSearchZt = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_search_zt, "field 'rvSearchZt'", RecyclerView.class);
        themeFragment.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        themeFragment.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        themeFragment.llHome = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_home, "field 'llHome'", LinearLayout.class);
        themeFragment.viewPagerCenter = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_center, "field 'viewPagerCenter'", ViewPager.class);
        themeFragment.rvThemeType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_theme_type, "field 'rvThemeType'", RecyclerView.class);
        themeFragment.llMaterialCenter = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_material_center, "field 'llMaterialCenter'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_search, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, themeFragment));
    }

    @CallSuper
    public void unbind() {
        ThemeFragment themeFragment = this.a;
        if (themeFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        themeFragment.llSearchZt = null;
        themeFragment.editSearchZt = null;
        themeFragment.rvSearchZt = null;
        themeFragment.tabLayout = null;
        themeFragment.viewPager = null;
        themeFragment.llHome = null;
        themeFragment.viewPagerCenter = null;
        themeFragment.rvThemeType = null;
        themeFragment.llMaterialCenter = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
