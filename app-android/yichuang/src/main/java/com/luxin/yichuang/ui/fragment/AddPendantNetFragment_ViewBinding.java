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
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantNetFragment_ViewBinding implements Unbinder {
    public AddPendantNetFragment a;

    @UiThread
    public AddPendantNetFragment_ViewBinding(AddPendantNetFragment addPendantNetFragment, View view) {
        this.a = addPendantNetFragment;
        addPendantNetFragment.editSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search, "field 'editSearch'", EditText.class);
        addPendantNetFragment.llSearch = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_search, "field 'llSearch'", LinearLayout.class);
        addPendantNetFragment.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        addPendantNetFragment.rvType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_type, "field 'rvType'", RecyclerView.class);
        addPendantNetFragment.viewPagerSon = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_son, "field 'viewPagerSon'", ViewPager.class);
    }

    @CallSuper
    public void unbind() {
        AddPendantNetFragment addPendantNetFragment = this.a;
        if (addPendantNetFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addPendantNetFragment.editSearch = null;
        addPendantNetFragment.llSearch = null;
        addPendantNetFragment.recyclerView = null;
        addPendantNetFragment.rvType = null;
        addPendantNetFragment.viewPagerSon = null;
    }
}
