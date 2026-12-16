package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialVipTgYetBuyFragment_ViewBinding implements Unbinder {
    public MaterialVipTgYetBuyFragment a;

    @UiThread
    public MaterialVipTgYetBuyFragment_ViewBinding(MaterialVipTgYetBuyFragment materialVipTgYetBuyFragment, View view) {
        this.a = materialVipTgYetBuyFragment;
        materialVipTgYetBuyFragment.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        materialVipTgYetBuyFragment.viewLineMargin = Utils.findRequiredView(view, R.id.view_line_margin, "field 'viewLineMargin'");
        materialVipTgYetBuyFragment.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
    }

    @CallSuper
    public void unbind() {
        MaterialVipTgYetBuyFragment materialVipTgYetBuyFragment = this.a;
        if (materialVipTgYetBuyFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialVipTgYetBuyFragment.tabLayout = null;
        materialVipTgYetBuyFragment.viewLineMargin = null;
        materialVipTgYetBuyFragment.viewPager = null;
    }
}
