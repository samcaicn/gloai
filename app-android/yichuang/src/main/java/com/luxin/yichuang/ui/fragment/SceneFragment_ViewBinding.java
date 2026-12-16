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
public class SceneFragment_ViewBinding implements Unbinder {
    public SceneFragment a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SceneFragment a;

        public a(SceneFragment_ViewBinding sceneFragment_ViewBinding, SceneFragment sceneFragment) {
            this.a = sceneFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public SceneFragment_ViewBinding(SceneFragment sceneFragment, View view) {
        this.a = sceneFragment;
        sceneFragment.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        sceneFragment.viewPager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'viewPager'", ViewPager.class);
        sceneFragment.llHome = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_home, "field 'llHome'", LinearLayout.class);
        sceneFragment.viewPagerCenter = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_center, "field 'viewPagerCenter'", ViewPager.class);
        sceneFragment.rvSceneType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_scene_type, "field 'rvSceneType'", RecyclerView.class);
        sceneFragment.llMaterialCenter = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_material_center, "field 'llMaterialCenter'", LinearLayout.class);
        sceneFragment.llSearchCj = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_search_cj, "field 'llSearchCj'", LinearLayout.class);
        sceneFragment.editSearchCj = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_cj, "field 'editSearchCj'", EditText.class);
        sceneFragment.rvSearchCj = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_search_cj, "field 'rvSearchCj'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_search, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, sceneFragment));
    }

    @CallSuper
    public void unbind() {
        SceneFragment sceneFragment = this.a;
        if (sceneFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        sceneFragment.tabLayout = null;
        sceneFragment.viewPager = null;
        sceneFragment.llHome = null;
        sceneFragment.viewPagerCenter = null;
        sceneFragment.rvSceneType = null;
        sceneFragment.llMaterialCenter = null;
        sceneFragment.llSearchCj = null;
        sceneFragment.editSearchCj = null;
        sceneFragment.rvSearchCj = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
