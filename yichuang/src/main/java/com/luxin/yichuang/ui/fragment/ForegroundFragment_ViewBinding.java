package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ForegroundFragment_ViewBinding implements Unbinder {
    public ForegroundFragment a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ForegroundFragment a;

        public a(ForegroundFragment_ViewBinding foregroundFragment_ViewBinding, ForegroundFragment foregroundFragment) {
            this.a = foregroundFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ForegroundFragment_ViewBinding(ForegroundFragment foregroundFragment, View view) {
        this.a = foregroundFragment;
        foregroundFragment.viewPagerCenter = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_center, "field 'viewPagerCenter'", ViewPager.class);
        foregroundFragment.rvSceneType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_scene_type, "field 'rvSceneType'", RecyclerView.class);
        foregroundFragment.llMaterialCenter = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_material_center, "field 'llMaterialCenter'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_search, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, foregroundFragment));
    }

    @CallSuper
    public void unbind() {
        ForegroundFragment foregroundFragment = this.a;
        if (foregroundFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        foregroundFragment.viewPagerCenter = null;
        foregroundFragment.rvSceneType = null;
        foregroundFragment.llMaterialCenter = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
