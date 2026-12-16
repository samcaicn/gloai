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
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeZbExampleFragment_ViewBinding implements Unbinder {
    public HomeZbExampleFragment a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ HomeZbExampleFragment a;

        public a(HomeZbExampleFragment_ViewBinding homeZbExampleFragment_ViewBinding, HomeZbExampleFragment homeZbExampleFragment) {
            this.a = homeZbExampleFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public HomeZbExampleFragment_ViewBinding(HomeZbExampleFragment homeZbExampleFragment, View view) {
        this.a = homeZbExampleFragment;
        homeZbExampleFragment.editSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search, "field 'editSearch'", EditText.class);
        homeZbExampleFragment.rvSearch = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_search, "field 'rvSearch'", RecyclerView.class);
        homeZbExampleFragment.rvZbExampleType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_zb_example_type, "field 'rvZbExampleType'", RecyclerView.class);
        homeZbExampleFragment.viewPagerZbExample = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_zb_example, "field 'viewPagerZbExample'", ViewPager.class);
        homeZbExampleFragment.llContent = (LinearLayout) Utils.findRequiredViewAsType(view, 2131363080, "field 'llContent'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_search, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, homeZbExampleFragment));
    }

    @CallSuper
    public void unbind() {
        HomeZbExampleFragment homeZbExampleFragment = this.a;
        if (homeZbExampleFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        homeZbExampleFragment.editSearch = null;
        homeZbExampleFragment.rvSearch = null;
        homeZbExampleFragment.rvZbExampleType = null;
        homeZbExampleFragment.viewPagerZbExample = null;
        homeZbExampleFragment.llContent = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
