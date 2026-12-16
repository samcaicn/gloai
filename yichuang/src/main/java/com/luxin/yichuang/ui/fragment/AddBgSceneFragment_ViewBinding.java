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
public class AddBgSceneFragment_ViewBinding implements Unbinder {
    public AddBgSceneFragment a;

    @UiThread
    public AddBgSceneFragment_ViewBinding(AddBgSceneFragment addBgSceneFragment, View view) {
        this.a = addBgSceneFragment;
        addBgSceneFragment.viewPagerCenter = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_center, "field 'viewPagerCenter'", ViewPager.class);
        addBgSceneFragment.rvSceneType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_scene_type, "field 'rvSceneType'", RecyclerView.class);
        addBgSceneFragment.llMaterialCenter = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_material_center, "field 'llMaterialCenter'", LinearLayout.class);
        addBgSceneFragment.editSearchCj = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_cj, "field 'editSearchCj'", EditText.class);
        addBgSceneFragment.rvSearchCj = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_search_cj, "field 'rvSearchCj'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        AddBgSceneFragment addBgSceneFragment = this.a;
        if (addBgSceneFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        addBgSceneFragment.viewPagerCenter = null;
        addBgSceneFragment.rvSceneType = null;
        addBgSceneFragment.llMaterialCenter = null;
        addBgSceneFragment.editSearchCj = null;
        addBgSceneFragment.rvSearchCj = null;
    }
}
