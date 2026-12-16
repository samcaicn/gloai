package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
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
public class TdzTdScActivity_ViewBinding implements Unbinder {
    public TdzTdScActivity a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TdzTdScActivity a;

        public a(TdzTdScActivity_ViewBinding tdzTdScActivity_ViewBinding, TdzTdScActivity tdzTdScActivity) {
            this.a = tdzTdScActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ TdzTdScActivity a;

        public b(TdzTdScActivity_ViewBinding tdzTdScActivity_ViewBinding, TdzTdScActivity tdzTdScActivity) {
            this.a = tdzTdScActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ TdzTdScActivity a;

        public c(TdzTdScActivity_ViewBinding tdzTdScActivity_ViewBinding, TdzTdScActivity tdzTdScActivity) {
            this.a = tdzTdScActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public TdzTdScActivity_ViewBinding(TdzTdScActivity tdzTdScActivity, View view) {
        this.a = tdzTdScActivity;
        tdzTdScActivity.ivTdzTx = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tdz_tx, "field 'ivTdzTx'", ImageView.class);
        tdzTdScActivity.tvTdzName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_name, "field 'tvTdzName'", TextView.class);
        tdzTdScActivity.tvZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_zt_num, "field 'tvZtNum'", TextView.class);
        tdzTdScActivity.tvYetBuy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_yet_buy, "field 'tvYetBuy'", TextView.class);
        tdzTdScActivity.tvTdzInfoSq = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_info_sq, "field 'tvTdzInfoSq'", TextView.class);
        tdzTdScActivity.tvTdzInfoZk = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_info_zk, "field 'tvTdzInfoZk'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.iv_zk_sq, "field 'ivZkSq' and method 'onClick'");
        tdzTdScActivity.ivZkSq = (ImageView) Utils.castView(findRequiredView, R.id.iv_zk_sq, "field 'ivZkSq'", ImageView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tdzTdScActivity));
        tdzTdScActivity.tvTdzFcTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_fc_title, "field 'tvTdzFcTitle'", TextView.class);
        tdzTdScActivity.rvTdzFc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tdz_fc, "field 'rvTdzFc'", RecyclerView.class);
        tdzTdScActivity.tvTdzZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_zt_num, "field 'tvTdzZtNum'", TextView.class);
        tdzTdScActivity.myLL = (MyLL) Utils.findRequiredViewAsType(view, R.id.myLL, "field 'myLL'", MyLL.class);
        tdzTdScActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        tdzTdScActivity.rvZt = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_zt, "field 'rvZt'", RecyclerView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_by_sc, "field 'tvBySc' and method 'onClick'");
        tdzTdScActivity.tvBySc = (TextView) Utils.castView(findRequiredView2, R.id.tv_by_sc, "field 'tvBySc'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, tdzTdScActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_ts, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, tdzTdScActivity));
    }

    @CallSuper
    public void unbind() {
        TdzTdScActivity tdzTdScActivity = this.a;
        if (tdzTdScActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tdzTdScActivity.ivTdzTx = null;
        tdzTdScActivity.tvTdzName = null;
        tdzTdScActivity.tvZtNum = null;
        tdzTdScActivity.tvYetBuy = null;
        tdzTdScActivity.tvTdzInfoSq = null;
        tdzTdScActivity.tvTdzInfoZk = null;
        tdzTdScActivity.ivZkSq = null;
        tdzTdScActivity.tvTdzFcTitle = null;
        tdzTdScActivity.rvTdzFc = null;
        tdzTdScActivity.tvTdzZtNum = null;
        tdzTdScActivity.myLL = null;
        tdzTdScActivity.tabLayout = null;
        tdzTdScActivity.rvZt = null;
        tdzTdScActivity.tvBySc = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
