package com.luxin.yichuang.ui.fragment;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.MyLL2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialTdScFragment_ViewBinding implements Unbinder {
    public MaterialTdScFragment a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialTdScFragment a;

        public a(MaterialTdScFragment_ViewBinding materialTdScFragment_ViewBinding, MaterialTdScFragment materialTdScFragment) {
            this.a = materialTdScFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialTdScFragment a;

        public b(MaterialTdScFragment_ViewBinding materialTdScFragment_ViewBinding, MaterialTdScFragment materialTdScFragment) {
            this.a = materialTdScFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialTdScFragment a;

        public c(MaterialTdScFragment_ViewBinding materialTdScFragment_ViewBinding, MaterialTdScFragment materialTdScFragment) {
            this.a = materialTdScFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ MaterialTdScFragment a;

        public d(MaterialTdScFragment_ViewBinding materialTdScFragment_ViewBinding, MaterialTdScFragment materialTdScFragment) {
            this.a = materialTdScFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public MaterialTdScFragment_ViewBinding(MaterialTdScFragment materialTdScFragment, View view) {
        this.a = materialTdScFragment;
        materialTdScFragment.ivTdzTx = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tdz_tx, "field 'ivTdzTx'", ImageView.class);
        materialTdScFragment.tvShowName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_show_name, "field 'tvShowName'", TextView.class);
        materialTdScFragment.tvShowNameInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_show_name_info, "field 'tvShowNameInfo'", TextView.class);
        materialTdScFragment.tvManageTd = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_manage_td, "field 'tvManageTd'", TextView.class);
        materialTdScFragment.llSelScType = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_sel_sc_type, "field 'llSelScType'", LinearLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_sel_td_sc, "field 'tvSelTdSc' and method 'onClick'");
        materialTdScFragment.tvSelTdSc = (TextView) Utils.castView(findRequiredView, R.id.tv_sel_td_sc, "field 'tvSelTdSc'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, materialTdScFragment));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_sel_yun_yin_sc, "field 'tvSelYunYinSc' and method 'onClick'");
        materialTdScFragment.tvSelYunYinSc = (TextView) Utils.castView(findRequiredView2, R.id.tv_sel_yun_yin_sc, "field 'tvSelYunYinSc'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, materialTdScFragment));
        materialTdScFragment.editSearchTdz = (EditText) Utils.findRequiredViewAsType(view, R.id.edit_search_tdz, "field 'editSearchTdz'", EditText.class);
        materialTdScFragment.rvTdz = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tdz, "field 'rvTdz'", RecyclerView.class);
        materialTdScFragment.llTip = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_tip, "field 'llTip'", LinearLayout.class);
        materialTdScFragment.tvTip = (TextView) Utils.findRequiredViewAsType(view, 2131365523, "field 'tvTip'", TextView.class);
        materialTdScFragment.flAddFragmentUp = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_add_fragment_up, "field 'flAddFragmentUp'", FrameLayout.class);
        materialTdScFragment.flAddFragmentMe = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_add_fragment_me, "field 'flAddFragmentMe'", FrameLayout.class);
        materialTdScFragment.myLL2 = (MyLL2) Utils.findRequiredViewAsType(view, R.id.myLL2, "field 'myLL2'", MyLL2.class);
        materialTdScFragment.tabLayoutDls = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout_dls, "field 'tabLayoutDls'", TabLayout.class);
        materialTdScFragment.rvDlsZt = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_dls_zt, "field 'rvDlsZt'", RecyclerView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.fl_info, "field 'flInfo' and method 'onClick'");
        materialTdScFragment.flInfo = (FrameLayout) Utils.castView(findRequiredView3, R.id.fl_info, "field 'flInfo'", FrameLayout.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, materialTdScFragment));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_search_tdz, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, materialTdScFragment));
    }

    @CallSuper
    public void unbind() {
        MaterialTdScFragment materialTdScFragment = this.a;
        if (materialTdScFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        materialTdScFragment.ivTdzTx = null;
        materialTdScFragment.tvShowName = null;
        materialTdScFragment.tvShowNameInfo = null;
        materialTdScFragment.tvManageTd = null;
        materialTdScFragment.llSelScType = null;
        materialTdScFragment.tvSelTdSc = null;
        materialTdScFragment.tvSelYunYinSc = null;
        materialTdScFragment.editSearchTdz = null;
        materialTdScFragment.rvTdz = null;
        materialTdScFragment.llTip = null;
        materialTdScFragment.tvTip = null;
        materialTdScFragment.flAddFragmentUp = null;
        materialTdScFragment.flAddFragmentMe = null;
        materialTdScFragment.myLL2 = null;
        materialTdScFragment.tabLayoutDls = null;
        materialTdScFragment.rvDlsZt = null;
        materialTdScFragment.flInfo = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
    }
}
