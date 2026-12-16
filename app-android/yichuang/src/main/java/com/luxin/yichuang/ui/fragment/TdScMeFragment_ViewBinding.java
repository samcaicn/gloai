package com.luxin.yichuang.ui.fragment;

import android.view.View;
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
import com.luxin.yichuang.view.MyLL;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScMeFragment_ViewBinding implements Unbinder {
    public TdScMeFragment a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f160f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TdScMeFragment a;

        public a(TdScMeFragment_ViewBinding tdScMeFragment_ViewBinding, TdScMeFragment tdScMeFragment) {
            this.a = tdScMeFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TdScMeFragment a;

        public b(TdScMeFragment_ViewBinding tdScMeFragment_ViewBinding, TdScMeFragment tdScMeFragment) {
            this.a = tdScMeFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TdScMeFragment a;

        public c(TdScMeFragment_ViewBinding tdScMeFragment_ViewBinding, TdScMeFragment tdScMeFragment) {
            this.a = tdScMeFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ TdScMeFragment a;

        public d(TdScMeFragment_ViewBinding tdScMeFragment_ViewBinding, TdScMeFragment tdScMeFragment) {
            this.a = tdScMeFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ TdScMeFragment a;

        public e(TdScMeFragment_ViewBinding tdScMeFragment_ViewBinding, TdScMeFragment tdScMeFragment) {
            this.a = tdScMeFragment;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TdScMeFragment_ViewBinding(TdScMeFragment tdScMeFragment, View view) {
        this.a = tdScMeFragment;
        tdScMeFragment.flOpenOtherType = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_open_other_type, "field 'flOpenOtherType'", FrameLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_more_type, "field 'tvMoreType' and method 'onClick'");
        tdScMeFragment.tvMoreType = (TextView) Utils.castView(findRequiredView, R.id.tv_more_type, "field 'tvMoreType'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tdScMeFragment));
        tdScMeFragment.tvTdScType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_type, "field 'tvTdScType'", TextView.class);
        tdScMeFragment.tvCanUpZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_can_up_zt_num, "field 'tvCanUpZtNum'", TextView.class);
        tdScMeFragment.tvCanUpZtSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_can_up_zt_size, "field 'tvCanUpZtSize'", TextView.class);
        tdScMeFragment.ivTdzTx = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tdz_tx, "field 'ivTdzTx'", ImageView.class);
        tdScMeFragment.tvTdzName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_name, "field 'tvTdzName'", TextView.class);
        tdScMeFragment.tvTdScTimeOut = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_time_out, "field 'tvTdScTimeOut'", TextView.class);
        tdScMeFragment.tvTdScSizeSurplus = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_size_surplus, "field 'tvTdScSizeSurplus'", TextView.class);
        tdScMeFragment.tvTdzInfoSq = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_info_sq, "field 'tvTdzInfoSq'", TextView.class);
        tdScMeFragment.tvTdzInfoZk = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_info_zk, "field 'tvTdzInfoZk'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_zk_sq, "field 'ivZkSq' and method 'onClick'");
        tdScMeFragment.ivZkSq = (ImageView) Utils.castView(findRequiredView2, R.id.iv_zk_sq, "field 'ivZkSq'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tdScMeFragment));
        tdScMeFragment.rvTdzFc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tdz_fc, "field 'rvTdzFc'", RecyclerView.class);
        tdScMeFragment.myLL = (MyLL) Utils.findRequiredViewAsType(view, R.id.myLL, "field 'myLL'", MyLL.class);
        tdScMeFragment.tvTdzZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_zt_num, "field 'tvTdzZtNum'", TextView.class);
        tdScMeFragment.tvUpZtNumSurplus = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_up_zt_num_surplus, "field 'tvUpZtNumSurplus'", TextView.class);
        tdScMeFragment.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        tdScMeFragment.rvZt = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_zt, "field 'rvZt'", RecyclerView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_tdz_info_no_text_show, "field 'tvTdzInfoNoTextShow' and method 'onClick'");
        tdScMeFragment.tvTdzInfoNoTextShow = (TextView) Utils.castView(findRequiredView3, R.id.tv_tdz_info_no_text_show, "field 'tvTdzInfoNoTextShow'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, tdScMeFragment));
        tdScMeFragment.tvUpNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_up_num, "field 'tvUpNum'", TextView.class);
        tdScMeFragment.llNoData = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_no_data, "field 'llNoData'", LinearLayout.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.iv_edit_info, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, tdScMeFragment));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.ll_add_fc, "method 'onClick'");
        this.f160f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, tdScMeFragment));
    }

    @CallSuper
    public void unbind() {
        TdScMeFragment tdScMeFragment = this.a;
        if (tdScMeFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tdScMeFragment.flOpenOtherType = null;
        tdScMeFragment.tvMoreType = null;
        tdScMeFragment.tvTdScType = null;
        tdScMeFragment.tvCanUpZtNum = null;
        tdScMeFragment.tvCanUpZtSize = null;
        tdScMeFragment.ivTdzTx = null;
        tdScMeFragment.tvTdzName = null;
        tdScMeFragment.tvTdScTimeOut = null;
        tdScMeFragment.tvTdScSizeSurplus = null;
        tdScMeFragment.tvTdzInfoSq = null;
        tdScMeFragment.tvTdzInfoZk = null;
        tdScMeFragment.ivZkSq = null;
        tdScMeFragment.rvTdzFc = null;
        tdScMeFragment.myLL = null;
        tdScMeFragment.tvTdzZtNum = null;
        tdScMeFragment.tvUpZtNumSurplus = null;
        tdScMeFragment.tabLayout = null;
        tdScMeFragment.rvZt = null;
        tdScMeFragment.tvTdzInfoNoTextShow = null;
        tdScMeFragment.tvUpNum = null;
        tdScMeFragment.llNoData = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f160f.setOnClickListener(null);
        this.f160f = null;
    }
}
