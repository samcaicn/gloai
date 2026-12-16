package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.MyScrollView;
import com.six.common.view.NiceImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipActivity_ViewBinding implements Unbinder {
    public VipActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f147f;
    public View g;
    public View h;
    public View i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ VipActivity a;

        public a(VipActivity_ViewBinding vipActivity_ViewBinding, VipActivity vipActivity) {
            this.a = vipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ VipActivity a;

        public b(VipActivity_ViewBinding vipActivity_ViewBinding, VipActivity vipActivity) {
            this.a = vipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ VipActivity a;

        public c(VipActivity_ViewBinding vipActivity_ViewBinding, VipActivity vipActivity) {
            this.a = vipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ VipActivity a;

        public d(VipActivity_ViewBinding vipActivity_ViewBinding, VipActivity vipActivity) {
            this.a = vipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ VipActivity a;

        public e(VipActivity_ViewBinding vipActivity_ViewBinding, VipActivity vipActivity) {
            this.a = vipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ VipActivity a;

        public f(VipActivity_ViewBinding vipActivity_ViewBinding, VipActivity vipActivity) {
            this.a = vipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ VipActivity a;

        public g(VipActivity_ViewBinding vipActivity_ViewBinding, VipActivity vipActivity) {
            this.a = vipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ VipActivity a;

        public h(VipActivity_ViewBinding vipActivity_ViewBinding, VipActivity vipActivity) {
            this.a = vipActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public VipActivity_ViewBinding(VipActivity vipActivity, View view) {
        this.a = vipActivity;
        vipActivity.mGridView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.member_grad_view, "field 'mGridView'", RecyclerView.class);
        vipActivity.flJpVip = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_jp_vip, "field 'flJpVip'", FrameLayout.class);
        vipActivity.tvJpYhj = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jp_yhj, "field 'tvJpYhj'", TextView.class);
        vipActivity.tvJpHxj = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jp_hxj, "field 'tvJpHxj'", TextView.class);
        vipActivity.tvJpTgJl = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jp_tg_jl, "field 'tvJpTgJl'", TextView.class);
        vipActivity.myScrollView = (MyScrollView) Utils.findRequiredViewAsType(view, R.id.my_ScrollView, "field 'myScrollView'", MyScrollView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_buy2, "field 'tvBuy2' and method 'onClick'");
        vipActivity.tvBuy2 = (TextView) Utils.castView(findRequiredView, R.id.tv_buy2, "field 'tvBuy2'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, vipActivity));
        vipActivity.ivUserHead = (NiceImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head, "field 'ivUserHead'", NiceImageView.class);
        vipActivity.tvUserPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_phone, "field 'tvUserPhone'", TextView.class);
        vipActivity.tvUserVipType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_user_vip_type, "field 'tvUserVipType'", TextView.class);
        vipActivity.tvUpdateFl = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_update_fl, "field 'tvUpdateFl'", TextView.class);
        vipActivity.tvHour = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_hour, "field 'tvHour'", TextView.class);
        vipActivity.tvMinute = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_minute, "field 'tvMinute'", TextView.class);
        vipActivity.tvS = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_s, "field 'tvS'", TextView.class);
        vipActivity.tvMs = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ms, "field 'tvMs'", TextView.class);
        vipActivity.ivTip = (ImageView) Utils.findRequiredViewAsType(view, 2131362802, "field 'ivTip'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.iv_svip_qy, "field 'ivSvipQy' and method 'onClick'");
        vipActivity.ivSvipQy = (ImageView) Utils.castView(findRequiredView2, R.id.iv_svip_qy, "field 'ivSvipQy'", ImageView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, vipActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_pt_vip_tab, "field 'tvPtVipTab' and method 'onClick'");
        vipActivity.tvPtVipTab = (TextView) Utils.castView(findRequiredView3, R.id.tv_pt_vip_tab, "field 'tvPtVipTab'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, vipActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_vip_tab, "field 'tvVipTab' and method 'onClick'");
        vipActivity.tvVipTab = (TextView) Utils.castView(findRequiredView4, R.id.tv_vip_tab, "field 'tvVipTab'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, vipActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_jp_vip_tab, "field 'tvJpVipTab' and method 'onClick'");
        vipActivity.tvJpVipTab = (TextView) Utils.castView(findRequiredView5, R.id.tv_jp_vip_tab, "field 'tvJpVipTab'", TextView.class);
        this.f147f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, vipActivity));
        vipActivity.tvXy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xy, "field 'tvXy'", TextView.class);
        vipActivity.tvQyTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_qy_title, "field 'tvQyTitle'", TextView.class);
        View findRequiredView6 = Utils.findRequiredView(view, R.id.ll_activation, "field 'llActivation' and method 'onClick'");
        vipActivity.llActivation = (ImageView) Utils.castView(findRequiredView6, R.id.ll_activation, "field 'llActivation'", ImageView.class);
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, vipActivity));
        vipActivity.tvJpBcj = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_jp_bcj, "field 'tvJpBcj'", TextView.class);
        vipActivity.llDjsTitle = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_djs_title, "field 'llDjsTitle'", LinearLayout.class);
        vipActivity.llDjs = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_djs, "field 'llDjs'", LinearLayout.class);
        vipActivity.ivDjsYhj = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_djs_yhj, "field 'ivDjsYhj'", ImageView.class);
        vipActivity.rlPtVip = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_pt_vip, "field 'rlPtVip'", RelativeLayout.class);
        vipActivity.tvPtYhj = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pt_yhj, "field 'tvPtYhj'", TextView.class);
        vipActivity.rvQy = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_qy, "field 'rvQy'", RecyclerView.class);
        vipActivity.ivVipType = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_vip_type, "field 'ivVipType'", ImageView.class);
        vipActivity.llTopZdView = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_top_zd_view, "field 'llTopZdView'", LinearLayout.class);
        vipActivity.rlTopView = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_top_view, "field 'rlTopView'", RelativeLayout.class);
        vipActivity.llVipQyBtn = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_vip_qy_btn, "field 'llVipQyBtn'", LinearLayout.class);
        vipActivity.tvQyName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_qy_name, "field 'tvQyName'", TextView.class);
        vipActivity.tvQyContent = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_qy_content, "field 'tvQyContent'", TextView.class);
        vipActivity.rvQyBtn = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_qy_btn, "field 'rvQyBtn'", RecyclerView.class);
        View findRequiredView7 = Utils.findRequiredView(view, 2131362368, "field 'ivBack' and method 'onClick'");
        vipActivity.ivBack = (ImageView) Utils.castView(findRequiredView7, 2131362368, "field 'ivBack'", ImageView.class);
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, vipActivity));
        vipActivity.viewPager = (ViewPager2) Utils.findRequiredViewAsType(view, R.id.viewPager2, "field 'viewPager'", ViewPager2.class);
        View findRequiredView8 = Utils.findRequiredView(view, R.id.tv_qx_db2, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, vipActivity));
    }

    @CallSuper
    public void unbind() {
        VipActivity vipActivity = this.a;
        if (vipActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        vipActivity.mGridView = null;
        vipActivity.flJpVip = null;
        vipActivity.tvJpYhj = null;
        vipActivity.tvJpHxj = null;
        vipActivity.tvJpTgJl = null;
        vipActivity.myScrollView = null;
        vipActivity.tvBuy2 = null;
        vipActivity.ivUserHead = null;
        vipActivity.tvUserPhone = null;
        vipActivity.tvUserVipType = null;
        vipActivity.tvUpdateFl = null;
        vipActivity.tvHour = null;
        vipActivity.tvMinute = null;
        vipActivity.tvS = null;
        vipActivity.tvMs = null;
        vipActivity.ivTip = null;
        vipActivity.ivSvipQy = null;
        vipActivity.tvPtVipTab = null;
        vipActivity.tvVipTab = null;
        vipActivity.tvJpVipTab = null;
        vipActivity.tvXy = null;
        vipActivity.tvQyTitle = null;
        vipActivity.llActivation = null;
        vipActivity.tvJpBcj = null;
        vipActivity.llDjsTitle = null;
        vipActivity.llDjs = null;
        vipActivity.ivDjsYhj = null;
        vipActivity.rlPtVip = null;
        vipActivity.tvPtYhj = null;
        vipActivity.rvQy = null;
        vipActivity.ivVipType = null;
        vipActivity.llTopZdView = null;
        vipActivity.rlTopView = null;
        vipActivity.llVipQyBtn = null;
        vipActivity.tvQyName = null;
        vipActivity.tvQyContent = null;
        vipActivity.rvQyBtn = null;
        vipActivity.ivBack = null;
        vipActivity.viewPager = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f147f.setOnClickListener(null);
        this.f147f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
    }
}
