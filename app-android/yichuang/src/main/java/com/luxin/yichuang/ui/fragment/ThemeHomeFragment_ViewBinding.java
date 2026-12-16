package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeHomeFragment_ViewBinding implements Unbinder {
    public ThemeHomeFragment a;

    @UiThread
    public ThemeHomeFragment_ViewBinding(ThemeHomeFragment themeHomeFragment, View view) {
        this.a = themeHomeFragment;
        themeHomeFragment.rvNotice = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_notice, "field 'rvNotice'", RecyclerView.class);
        themeHomeFragment.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        themeHomeFragment.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        themeHomeFragment.tvIsUse = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_is_use, "field 'tvIsUse'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        ThemeHomeFragment themeHomeFragment = this.a;
        if (themeHomeFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        themeHomeFragment.rvNotice = null;
        themeHomeFragment.tabLayout = null;
        themeHomeFragment.viewPager = null;
        themeHomeFragment.tvIsUse = null;
    }
}
