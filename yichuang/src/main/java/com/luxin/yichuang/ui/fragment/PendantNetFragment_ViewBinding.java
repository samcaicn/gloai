package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantNetFragment_ViewBinding implements Unbinder {
    public PendantNetFragment a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ PendantNetFragment a;

        public a(PendantNetFragment_ViewBinding pendantNetFragment_ViewBinding, PendantNetFragment pendantNetFragment) {
            this.a = pendantNetFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public PendantNetFragment_ViewBinding(PendantNetFragment pendantNetFragment, View view) {
        this.a = pendantNetFragment;
        pendantNetFragment.editSearchGj = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_gj, "field 'editSearchGj'", EditText.class);
        pendantNetFragment.flAddFragment = (FrameLayout) Utils.findRequiredViewAsType(view, 2131362137, "field 'flAddFragment'", FrameLayout.class);
        pendantNetFragment.rvType = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_type, "field 'rvType'", RecyclerView.class);
        pendantNetFragment.viewPagerSon = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager_son, "field 'viewPagerSon'", ViewPager.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_search, "method 'onClick'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, pendantNetFragment));
    }

    @CallSuper
    public void unbind() {
        PendantNetFragment pendantNetFragment = this.a;
        if (pendantNetFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        pendantNetFragment.editSearchGj = null;
        pendantNetFragment.flAddFragment = null;
        pendantNetFragment.rvType = null;
        pendantNetFragment.viewPagerSon = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
