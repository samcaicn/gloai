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
public class MaterialCenterSonFragment_ViewBinding implements Unbinder {
    public MaterialCenterSonFragment a;

    @UiThread
    public MaterialCenterSonFragment_ViewBinding(MaterialCenterSonFragment materialCenterSonFragment, View view) {
        this.a = materialCenterSonFragment;
        materialCenterSonFragment.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        materialCenterSonFragment.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
    }

    @CallSuper
    public void unbind() {
        MaterialCenterSonFragment materialCenterSonFragment = this.a;
        if (materialCenterSonFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialCenterSonFragment.tabLayout = null;
        materialCenterSonFragment.viewPager = null;
    }
}
