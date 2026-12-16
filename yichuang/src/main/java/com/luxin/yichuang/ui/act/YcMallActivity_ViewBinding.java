package com.luxin.yichuang.ui.act;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YcMallActivity_ViewBinding implements Unbinder {
    public YcMallActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f148f;
    public View g;
    public View h;
    public View i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ YcMallActivity a;

        public a(YcMallActivity_ViewBinding ycMallActivity_ViewBinding, YcMallActivity ycMallActivity) {
            this.a = ycMallActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ YcMallActivity a;

        public b(YcMallActivity_ViewBinding ycMallActivity_ViewBinding, YcMallActivity ycMallActivity) {
            this.a = ycMallActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ YcMallActivity a;

        public c(YcMallActivity_ViewBinding ycMallActivity_ViewBinding, YcMallActivity ycMallActivity) {
            this.a = ycMallActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ YcMallActivity a;

        public d(YcMallActivity_ViewBinding ycMallActivity_ViewBinding, YcMallActivity ycMallActivity) {
            this.a = ycMallActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ YcMallActivity a;

        public e(YcMallActivity_ViewBinding ycMallActivity_ViewBinding, YcMallActivity ycMallActivity) {
            this.a = ycMallActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ YcMallActivity a;

        public f(YcMallActivity_ViewBinding ycMallActivity_ViewBinding, YcMallActivity ycMallActivity) {
            this.a = ycMallActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ YcMallActivity a;

        public g(YcMallActivity_ViewBinding ycMallActivity_ViewBinding, YcMallActivity ycMallActivity) {
            this.a = ycMallActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends DebouncingOnClickListener {
        public final /* synthetic */ YcMallActivity a;

        public h(YcMallActivity_ViewBinding ycMallActivity_ViewBinding, YcMallActivity ycMallActivity) {
            this.a = ycMallActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public YcMallActivity_ViewBinding(YcMallActivity ycMallActivity, View view) {
        this.a = ycMallActivity;
        ycMallActivity.llPayState = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_pay_state, "field 'llPayState'", LinearLayout.class);
        ycMallActivity.ivPayState = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_pay_state, "field 'ivPayState'", ImageView.class);
        ycMallActivity.tvPayState = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pay_state, "field 'tvPayState'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_again_pay_or_look_order, "field 'tvAgainPayOrLookOrder' and method 'onClick'");
        ycMallActivity.tvAgainPayOrLookOrder = (TextView) Utils.castView(findRequiredView, R.id.tv_again_pay_or_look_order, "field 'tvAgainPayOrLookOrder'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, ycMallActivity));
        ycMallActivity.llVipType = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_vip_type, "field 'llVipType'", LinearLayout.class);
        ycMallActivity.ivVipType = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_vip_type, "field 'ivVipType'", ImageView.class);
        ycMallActivity.rvGods = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_goods, "field 'rvGods'", RecyclerView.class);
        ycMallActivity.llGoodsDetails = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_goods_details, "field 'llGoodsDetails'", LinearLayout.class);
        ycMallActivity.nestedScrollView = (NestedScrollView) Utils.findRequiredViewAsType(view, R.id.nestedScrollView, "field 'nestedScrollView'", NestedScrollView.class);
        ycMallActivity.ivGoodsDetails = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_goods_details, "field 'ivGoodsDetails'", ImageView.class);
        ycMallActivity.tvBuyGoodsPrice = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_buy_goods_price, "field 'tvBuyGoodsPrice'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_buy_goods, "field 'tvBuyGoods' and method 'onClick'");
        ycMallActivity.tvBuyGoods = (TextView) Utils.castView(findRequiredView2, R.id.tv_buy_goods, "field 'tvBuyGoods'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, ycMallActivity));
        ycMallActivity.tvBuyGoodsYet = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_buy_goods_yet, "field 'tvBuyGoodsYet'", TextView.class);
        ycMallActivity.llGoodsBuy = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_goods_buy, "field 'llGoodsBuy'", LinearLayout.class);
        ycMallActivity.ivGoodsCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_goods_cover, "field 'ivGoodsCover'", ImageView.class);
        ycMallActivity.tvGoodsIntroduce = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_goods_introduce, "field 'tvGoodsIntroduce'", TextView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_sel_address, "field 'llSelAddress' and method 'onClick'");
        ycMallActivity.llSelAddress = (LinearLayout) Utils.castView(findRequiredView3, R.id.ll_sel_address, "field 'llSelAddress'", LinearLayout.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, ycMallActivity));
        ycMallActivity.tvAddressUser = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_address_user, "field 'tvAddressUser'", TextView.class);
        ycMallActivity.tvAddressInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_address_info, "field 'tvAddressInfo'", TextView.class);
        ycMallActivity.ivSelZfb = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sel_zfb, "field 'ivSelZfb'", ImageView.class);
        ycMallActivity.ivSelWx = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_sel_wx, "field 'ivSelWx'", ImageView.class);
        ycMallActivity.tvPayGoodsPrice = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pay_goods_price, "field 'tvPayGoodsPrice'", TextView.class);
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_my_order, "field 'tvMyOrder' and method 'onClick'");
        ycMallActivity.tvMyOrder = (TextView) Utils.castView(findRequiredView4, R.id.tv_my_order, "field 'tvMyOrder'", TextView.class);
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, ycMallActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_share_goods, "field 'tvShareGoods' and method 'onClick'");
        ycMallActivity.tvShareGoods = (TextView) Utils.castView(findRequiredView5, R.id.tv_share_goods, "field 'tvShareGoods'", TextView.class);
        this.f148f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, ycMallActivity));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.ll_sel_zfb_pay, "field 'llSelZfbPay' and method 'onClick'");
        ycMallActivity.llSelZfbPay = (LinearLayout) Utils.castView(findRequiredView6, R.id.ll_sel_zfb_pay, "field 'llSelZfbPay'", LinearLayout.class);
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, ycMallActivity));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.ll_sel_wx_pay, "field 'llSelWxPay' and method 'onClick'");
        ycMallActivity.llSelWxPay = (LinearLayout) Utils.castView(findRequiredView7, R.id.ll_sel_wx_pay, "field 'llSelWxPay'", LinearLayout.class);
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, ycMallActivity));
        ycMallActivity.llZf = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_zf, "field 'llZf'", LinearLayout.class);
        View findRequiredView8 = Utils.findRequiredView(view, R.id.tv_pay_goods, "method 'onClick'");
        this.i = findRequiredView8;
        findRequiredView8.setOnClickListener(new h(this, ycMallActivity));
    }

    @CallSuper
    public void unbind() {
        YcMallActivity ycMallActivity = this.a;
        if (ycMallActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        ycMallActivity.llPayState = null;
        ycMallActivity.ivPayState = null;
        ycMallActivity.tvPayState = null;
        ycMallActivity.tvAgainPayOrLookOrder = null;
        ycMallActivity.llVipType = null;
        ycMallActivity.ivVipType = null;
        ycMallActivity.rvGods = null;
        ycMallActivity.llGoodsDetails = null;
        ycMallActivity.nestedScrollView = null;
        ycMallActivity.ivGoodsDetails = null;
        ycMallActivity.tvBuyGoodsPrice = null;
        ycMallActivity.tvBuyGoods = null;
        ycMallActivity.tvBuyGoodsYet = null;
        ycMallActivity.llGoodsBuy = null;
        ycMallActivity.ivGoodsCover = null;
        ycMallActivity.tvGoodsIntroduce = null;
        ycMallActivity.llSelAddress = null;
        ycMallActivity.tvAddressUser = null;
        ycMallActivity.tvAddressInfo = null;
        ycMallActivity.ivSelZfb = null;
        ycMallActivity.ivSelWx = null;
        ycMallActivity.tvPayGoodsPrice = null;
        ycMallActivity.tvMyOrder = null;
        ycMallActivity.tvShareGoods = null;
        ycMallActivity.llSelZfbPay = null;
        ycMallActivity.llSelWxPay = null;
        ycMallActivity.llZf = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f148f.setOnClickListener(null);
        this.f148f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
        this.i.setOnClickListener(null);
        this.i = null;
    }
}
