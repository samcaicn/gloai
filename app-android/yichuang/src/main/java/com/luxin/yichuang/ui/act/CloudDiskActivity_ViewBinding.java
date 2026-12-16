package com.luxin.yichuang.ui.act;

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
public class CloudDiskActivity_ViewBinding implements Unbinder {
    public CloudDiskActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f103f;
    public View g;
    public View h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ CloudDiskActivity a;

        public a(CloudDiskActivity_ViewBinding cloudDiskActivity_ViewBinding, CloudDiskActivity cloudDiskActivity) {
            this.a = cloudDiskActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ CloudDiskActivity a;

        public b(CloudDiskActivity_ViewBinding cloudDiskActivity_ViewBinding, CloudDiskActivity cloudDiskActivity) {
            this.a = cloudDiskActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ CloudDiskActivity a;

        public c(CloudDiskActivity_ViewBinding cloudDiskActivity_ViewBinding, CloudDiskActivity cloudDiskActivity) {
            this.a = cloudDiskActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ CloudDiskActivity a;

        public d(CloudDiskActivity_ViewBinding cloudDiskActivity_ViewBinding, CloudDiskActivity cloudDiskActivity) {
            this.a = cloudDiskActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ CloudDiskActivity a;

        public e(CloudDiskActivity_ViewBinding cloudDiskActivity_ViewBinding, CloudDiskActivity cloudDiskActivity) {
            this.a = cloudDiskActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ CloudDiskActivity a;

        public f(CloudDiskActivity_ViewBinding cloudDiskActivity_ViewBinding, CloudDiskActivity cloudDiskActivity) {
            this.a = cloudDiskActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ CloudDiskActivity a;

        public g(CloudDiskActivity_ViewBinding cloudDiskActivity_ViewBinding, CloudDiskActivity cloudDiskActivity) {
            this.a = cloudDiskActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public CloudDiskActivity_ViewBinding(CloudDiskActivity cloudDiskActivity, View view) {
        this.a = cloudDiskActivity;
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_time_end_xf, "field 'llTimeEndXf' and method 'onClick'");
        cloudDiskActivity.llTimeEndXf = (LinearLayout) Utils.castView(findRequiredView, R.id.ll_time_end_xf, "field 'llTimeEndXf'", LinearLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, cloudDiskActivity));
        cloudDiskActivity.tvTimeEndXf = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_time_end_xf, "field 'tvTimeEndXf'", TextView.class);
        cloudDiskActivity.flOpenOtherType = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_open_other_type, "field 'flOpenOtherType'", FrameLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_more_type, "field 'tvMoreType' and method 'onClick'");
        cloudDiskActivity.tvMoreType = (TextView) Utils.castView(findRequiredView2, R.id.tv_more_type, "field 'tvMoreType'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, cloudDiskActivity));
        cloudDiskActivity.tvTdScType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_type, "field 'tvTdScType'", TextView.class);
        cloudDiskActivity.tvCanUpZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_can_up_zt_num, "field 'tvCanUpZtNum'", TextView.class);
        cloudDiskActivity.tvCanUpZtSize = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_can_up_zt_size, "field 'tvCanUpZtSize'", TextView.class);
        cloudDiskActivity.ivTdzTx = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tdz_tx, "field 'ivTdzTx'", ImageView.class);
        cloudDiskActivity.tvTdzName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_name, "field 'tvTdzName'", TextView.class);
        cloudDiskActivity.tvTdScTimeOut = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_time_out, "field 'tvTdScTimeOut'", TextView.class);
        cloudDiskActivity.tvTdScSizeSurplus = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_td_sc_size_surplus, "field 'tvTdScSizeSurplus'", TextView.class);
        cloudDiskActivity.tvTdzInfoSq = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_info_sq, "field 'tvTdzInfoSq'", TextView.class);
        cloudDiskActivity.tvTdzInfoZk = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_info_zk, "field 'tvTdzInfoZk'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.iv_zk_sq, "field 'ivZkSq' and method 'onClick'");
        cloudDiskActivity.ivZkSq = (ImageView) Utils.castView(findRequiredView3, R.id.iv_zk_sq, "field 'ivZkSq'", ImageView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, cloudDiskActivity));
        cloudDiskActivity.rvTdzFc = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_tdz_fc, "field 'rvTdzFc'", RecyclerView.class);
        cloudDiskActivity.myLL = (MyLL) Utils.findRequiredViewAsType(view, R.id.myLL, "field 'myLL'", MyLL.class);
        cloudDiskActivity.tvTdzZtNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tdz_zt_num, "field 'tvTdzZtNum'", TextView.class);
        cloudDiskActivity.tvUpZtNumSurplus = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_up_zt_num_surplus, "field 'tvUpZtNumSurplus'", TextView.class);
        cloudDiskActivity.tabLayout = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab_layout, "field 'tabLayout'", TabLayout.class);
        cloudDiskActivity.rvZt = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_zt, "field 'rvZt'", RecyclerView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_tdz_info_no_text_show, "field 'tvTdzInfoNoTextShow' and method 'onClick'");
        cloudDiskActivity.tvTdzInfoNoTextShow = (TextView) Utils.castView(findRequiredView4, R.id.tv_tdz_info_no_text_show, "field 'tvTdzInfoNoTextShow'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, cloudDiskActivity));
        cloudDiskActivity.tvUpNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_up_num, "field 'tvUpNum'", TextView.class);
        cloudDiskActivity.llNoData = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_no_data, "field 'llNoData'", LinearLayout.class);
        View findRequiredView5 = Utils.findRequiredView(view, R.id.iv_edit_info, "method 'onClick'");
        this.f103f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, cloudDiskActivity));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.ll_add_fc, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, cloudDiskActivity));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.tv_shou_quan, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, cloudDiskActivity));
    }

    @CallSuper
    public void unbind() {
        CloudDiskActivity cloudDiskActivity = this.a;
        if (cloudDiskActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        cloudDiskActivity.llTimeEndXf = null;
        cloudDiskActivity.tvTimeEndXf = null;
        cloudDiskActivity.flOpenOtherType = null;
        cloudDiskActivity.tvMoreType = null;
        cloudDiskActivity.tvTdScType = null;
        cloudDiskActivity.tvCanUpZtNum = null;
        cloudDiskActivity.tvCanUpZtSize = null;
        cloudDiskActivity.ivTdzTx = null;
        cloudDiskActivity.tvTdzName = null;
        cloudDiskActivity.tvTdScTimeOut = null;
        cloudDiskActivity.tvTdScSizeSurplus = null;
        cloudDiskActivity.tvTdzInfoSq = null;
        cloudDiskActivity.tvTdzInfoZk = null;
        cloudDiskActivity.ivZkSq = null;
        cloudDiskActivity.rvTdzFc = null;
        cloudDiskActivity.myLL = null;
        cloudDiskActivity.tvTdzZtNum = null;
        cloudDiskActivity.tvUpZtNumSurplus = null;
        cloudDiskActivity.tabLayout = null;
        cloudDiskActivity.rvZt = null;
        cloudDiskActivity.tvTdzInfoNoTextShow = null;
        cloudDiskActivity.tvUpNum = null;
        cloudDiskActivity.llNoData = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f103f.setOnClickListener(null);
        this.f103f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
    }
}
