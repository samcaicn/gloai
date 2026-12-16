package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShootSceneFragment_ViewBinding implements Unbinder {
    public ShootSceneFragment a;

    @UiThread
    public ShootSceneFragment_ViewBinding(ShootSceneFragment shootSceneFragment, View view) {
        this.a = shootSceneFragment;
        shootSceneFragment.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        shootSceneFragment.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        shootSceneFragment.editSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search, "field 'editSearch'", EditText.class);
        shootSceneFragment.llSearch = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_search, "field 'llSearch'", LinearLayout.class);
        shootSceneFragment.recyclerViewSearch = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view_search, "field 'recyclerViewSearch'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        ShootSceneFragment shootSceneFragment = this.a;
        if (shootSceneFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        shootSceneFragment.tabLayout = null;
        shootSceneFragment.viewPager = null;
        shootSceneFragment.editSearch = null;
        shootSceneFragment.llSearch = null;
        shootSceneFragment.recyclerViewSearch = null;
    }
}
