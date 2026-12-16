package com.luxin.yichuang.ui.fragment;

import android.view.View;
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
import com.luxin.yichuang.view.MyLL;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeYpFragment_ViewBinding implements Unbinder {
    public ThemeYpFragment a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ThemeYpFragment a;

        public a(ThemeYpFragment_ViewBinding themeYpFragment_ViewBinding, ThemeYpFragment themeYpFragment) {
            this.a = themeYpFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ThemeYpFragment a;

        public b(ThemeYpFragment_ViewBinding themeYpFragment_ViewBinding, ThemeYpFragment themeYpFragment) {
            this.a = themeYpFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ThemeYpFragment a;

        public c(ThemeYpFragment_ViewBinding themeYpFragment_ViewBinding, ThemeYpFragment themeYpFragment) {
            this.a = themeYpFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ThemeYpFragment_ViewBinding(ThemeYpFragment themeYpFragment, View view) {
        this.a = themeYpFragment;
        themeYpFragment.ivTopImgBg = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_top_img_bg, "field 'ivTopImgBg'", ImageView.class);
        themeYpFragment.ivTdzTx = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tdz_tx, "field 'ivTdzTx'", ImageView.class);
        themeYpFragment.tvYetBuy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yet_buy, "field 'tvYetBuy'", TextView.class);
        themeYpFragment.tvTdzName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_name, "field 'tvTdzName'", TextView.class);
        themeYpFragment.rvTdzName = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tdz_name, "field 'rvTdzName'", RecyclerView.class);
        themeYpFragment.tvTdzInfoSq = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_info_sq, "field 'tvTdzInfoSq'", TextView.class);
        themeYpFragment.tvTdzInfoZk = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_info_zk, "field 'tvTdzInfoZk'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_zk_sq, "field 'ivZkSq' and method 'onClick'");
        themeYpFragment.ivZkSq = (ImageView) Utils.castView(findRequiredView, R.id.iv_zk_sq, "field 'ivZkSq'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, themeYpFragment));
        themeYpFragment.tvTdzFcTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_fc_title, "field 'tvTdzFcTitle'", TextView.class);
        themeYpFragment.rvTdzFc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tdz_fc, "field 'rvTdzFc'", RecyclerView.class);
        themeYpFragment.myLL = (MyLL) Utils.findRequiredViewAsType(view, R.id.myLL, "field 'myLL'", MyLL.class);
        themeYpFragment.tvTdzZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_zt_num, "field 'tvTdzZtNum'", TextView.class);
        themeYpFragment.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        themeYpFragment.ivLoading = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_loading, "field 'ivLoading'", ImageView.class);
        themeYpFragment.rvZt = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_zt, "field 'rvZt'", RecyclerView.class);
        themeYpFragment.smartRefreshLayout = (SmartRefreshLayout) Utils.findRequiredViewAsType(view, R.id.smartRefreshLayout, "field 'smartRefreshLayout'", SmartRefreshLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_by_sc, "field 'tvBySc' and method 'onClick'");
        themeYpFragment.tvBySc = (TextView) Utils.castView(findRequiredView2, R.id.tv_by_sc, "field 'tvBySc'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, themeYpFragment));
        themeYpFragment.llNoData = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_no_data, "field 'llNoData'", LinearLayout.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_ts, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, themeYpFragment));
    }

    @CallSuper
    public void unbind() {
        ThemeYpFragment themeYpFragment = this.a;
        if (themeYpFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        themeYpFragment.ivTopImgBg = null;
        themeYpFragment.ivTdzTx = null;
        themeYpFragment.tvYetBuy = null;
        themeYpFragment.tvTdzName = null;
        themeYpFragment.rvTdzName = null;
        themeYpFragment.tvTdzInfoSq = null;
        themeYpFragment.tvTdzInfoZk = null;
        themeYpFragment.ivZkSq = null;
        themeYpFragment.tvTdzFcTitle = null;
        themeYpFragment.rvTdzFc = null;
        themeYpFragment.myLL = null;
        themeYpFragment.tvTdzZtNum = null;
        themeYpFragment.tabLayout = null;
        themeYpFragment.ivLoading = null;
        themeYpFragment.rvZt = null;
        themeYpFragment.smartRefreshLayout = null;
        themeYpFragment.tvBySc = null;
        themeYpFragment.llNoData = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
