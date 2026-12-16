package com.luxin.yichuang.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialTgMeFragment_ViewBinding implements Unbinder {
    public MaterialTgMeFragment a;

    @UiThread
    public MaterialTgMeFragment_ViewBinding(MaterialTgMeFragment materialTgMeFragment, View view) {
        this.a = materialTgMeFragment;
        materialTgMeFragment.tabLayoutState = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout_state, "field 'tabLayoutState'", TabLayout.class);
        materialTgMeFragment.rvMeTg = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_me_tg, "field 'rvMeTg'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        MaterialTgMeFragment materialTgMeFragment = this.a;
        if (materialTgMeFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialTgMeFragment.tabLayoutState = null;
        materialTgMeFragment.rvMeTg = null;
    }
}
