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
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class OrderActivity_ViewBinding implements Unbinder {
    public OrderActivity a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f119f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ OrderActivity a;

        public a(OrderActivity_ViewBinding orderActivity_ViewBinding, OrderActivity orderActivity) {
            this.a = orderActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ OrderActivity a;

        public b(OrderActivity_ViewBinding orderActivity_ViewBinding, OrderActivity orderActivity) {
            this.a = orderActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ OrderActivity a;

        public c(OrderActivity_ViewBinding orderActivity_ViewBinding, OrderActivity orderActivity) {
            this.a = orderActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ OrderActivity a;

        public d(OrderActivity_ViewBinding orderActivity_ViewBinding, OrderActivity orderActivity) {
            this.a = orderActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ OrderActivity a;

        public e(OrderActivity_ViewBinding orderActivity_ViewBinding, OrderActivity orderActivity) {
            this.a = orderActivity;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public OrderActivity_ViewBinding(OrderActivity orderActivity, View view) {
        this.a = orderActivity;
        orderActivity.ivUserHead = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_user_head, "field 'ivUserHead'", ImageView.class);
        orderActivity.ivVipType = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_vip_type, "field 'ivVipType'", ImageView.class);
        orderActivity.rvOrder = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_order, "field 'rvOrder'", RecyclerView.class);
        orderActivity.llOrderInfo = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_order_info, "field 'llOrderInfo'", LinearLayout.class);
        orderActivity.flKdInfo = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_kd_info, "field 'flKdInfo'", FrameLayout.class);
        orderActivity.tvKdName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_kd_name, "field 'tvKdName'", TextView.class);
        orderActivity.tvKdNumber = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_kd_number, "field 'tvKdNumber'", TextView.class);
        orderActivity.ivCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_cover, "field 'ivCover'", ImageView.class);
        orderActivity.tvGoodsInfoText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_goods_info_text, "field 'tvGoodsInfoText'", TextView.class);
        orderActivity.tvGoodsPrice = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_goods_price, "field 'tvGoodsPrice'", TextView.class);
        orderActivity.tvGoodsPrice2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_goods_price2, "field 'tvGoodsPrice2'", TextView.class);
        orderActivity.tvPriceKd = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_price_kd, "field 'tvPriceKd'", TextView.class);
        orderActivity.tvPriceAll = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_price_all, "field 'tvPriceAll'", TextView.class);
        orderActivity.tvOrderNumber = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_order_number, "field 'tvOrderNumber'", TextView.class);
        orderActivity.llKdInfo = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_kd_info, "field 'llKdInfo'", LinearLayout.class);
        orderActivity.tvKdNumber2 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_kd_number2, "field 'tvKdNumber2'", TextView.class);
        orderActivity.viewKdNumberLine = Utils.findRequiredView(view, R.id.view_kd_number_line, "field 'viewKdNumberLine'");
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_kd_number_copy, "field 'tvKdNumberCopy' and method 'onClick'");
        orderActivity.tvKdNumberCopy = (TextView) Utils.castView(findRequiredView, R.id.tv_kd_number_copy, "field 'tvKdNumberCopy'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, orderActivity));
        orderActivity.tvPayType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pay_type, "field 'tvPayType'", TextView.class);
        orderActivity.tvPayTypeTransaction = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pay_type_transaction, "field 'tvPayTypeTransaction'", TextView.class);
        orderActivity.tvPayTypeTransactionNumber = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pay_type_transaction_number, "field 'tvPayTypeTransactionNumber'", TextView.class);
        orderActivity.tvOrderTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_order_time, "field 'tvOrderTime'", TextView.class);
        orderActivity.tvPayTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_pay_time, "field 'tvPayTime'", TextView.class);
        orderActivity.flSendTime = (FrameLayout) Utils.findRequiredViewAsType(view, R.id.fl_send_time, "field 'flSendTime'", FrameLayout.class);
        orderActivity.tvSendTime = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_send_time, "field 'tvSendTime'", TextView.class);
        orderActivity.tvBuyUserInfo = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_buy_user_info, "field 'tvBuyUserInfo'", TextView.class);
        orderActivity.tvBuyUserAddress = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_buy_user_address, "field 'tvBuyUserAddress'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_look_material_flow, "field 'tvLookMaterialFlow' and method 'onClick'");
        orderActivity.tvLookMaterialFlow = (TextView) Utils.castView(findRequiredView2, R.id.tv_look_material_flow, "field 'tvLookMaterialFlow'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, orderActivity));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_after_sale, "field 'tvAfterSale' and method 'onClick'");
        orderActivity.tvAfterSale = (TextView) Utils.castView(findRequiredView3, R.id.tv_after_sale, "field 'tvAfterSale'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, orderActivity));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_skip_wl, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, orderActivity));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_pay_type_transaction_number_copy, "method 'onClick'");
        this.f119f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, orderActivity));
    }

    @CallSuper
    public void unbind() {
        OrderActivity orderActivity = this.a;
        if (orderActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        orderActivity.ivUserHead = null;
        orderActivity.ivVipType = null;
        orderActivity.rvOrder = null;
        orderActivity.llOrderInfo = null;
        orderActivity.flKdInfo = null;
        orderActivity.tvKdName = null;
        orderActivity.tvKdNumber = null;
        orderActivity.ivCover = null;
        orderActivity.tvGoodsInfoText = null;
        orderActivity.tvGoodsPrice = null;
        orderActivity.tvGoodsPrice2 = null;
        orderActivity.tvPriceKd = null;
        orderActivity.tvPriceAll = null;
        orderActivity.tvOrderNumber = null;
        orderActivity.llKdInfo = null;
        orderActivity.tvKdNumber2 = null;
        orderActivity.viewKdNumberLine = null;
        orderActivity.tvKdNumberCopy = null;
        orderActivity.tvPayType = null;
        orderActivity.tvPayTypeTransaction = null;
        orderActivity.tvPayTypeTransactionNumber = null;
        orderActivity.tvOrderTime = null;
        orderActivity.tvPayTime = null;
        orderActivity.flSendTime = null;
        orderActivity.tvSendTime = null;
        orderActivity.tvBuyUserInfo = null;
        orderActivity.tvBuyUserAddress = null;
        orderActivity.tvLookMaterialFlow = null;
        orderActivity.tvAfterSale = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f119f.setOnClickListener(null);
        this.f119f = null;
    }
}
