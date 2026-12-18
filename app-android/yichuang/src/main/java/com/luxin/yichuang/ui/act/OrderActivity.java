package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.OrderAdapter;
import com.luxin.yichuang.bean.OrderBean;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.six.common.base.BaseActivity;
import com.six.common.bean.UserBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.view.NoDataView;
import glide.g_.a.e;
import glide.w_.a.f.f_;
import glide.w_.a.m.j;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class OrderActivity extends BaseActivity {

    @BindView(R.id.fl_kd_info)
    public FrameLayout flKdInfo;

    @BindView(R.id.fl_send_time)
    public FrameLayout flSendTime;
    public OrderAdapter g;
    public OrderBean h;
    public String i;

    @BindView(R.id.iv_cover)
    public ImageView ivCover;

    @BindView(R.id.iv_user_head)
    public ImageView ivUserHead;

    @BindView(R.id.iv_vip_type)
    public ImageView ivVipType;

    @BindView(R.id.ll_kd_info)
    public LinearLayout llKdInfo;

    @BindView(R.id.ll_order_info)
    public LinearLayout llOrderInfo;

    @BindView(R.id.rv_order)
    public RecyclerView rvOrder;

    @BindView(R.id.tv_after_sale)
    public TextView tvAfterSale;

    @BindView(R.id.tv_buy_user_address)
    public TextView tvBuyUserAddress;

    @BindView(R.id.tv_buy_user_info)
    public TextView tvBuyUserInfo;

    @BindView(R.id.tv_goods_info_text)
    public TextView tvGoodsInfoText;

    @BindView(R.id.tv_goods_price)
    public TextView tvGoodsPrice;

    @BindView(R.id.tv_goods_price2)
    public TextView tvGoodsPrice2;

    @BindView(R.id.tv_kd_name)
    public TextView tvKdName;

    @BindView(R.id.tv_kd_number)
    public TextView tvKdNumber;

    @BindView(R.id.tv_kd_number2)
    public TextView tvKdNumber2;

    @BindView(R.id.tv_kd_number_copy)
    public TextView tvKdNumberCopy;

    @BindView(R.id.tv_look_material_flow)
    public TextView tvLookMaterialFlow;

    @BindView(R.id.tv_order_number)
    public TextView tvOrderNumber;

    @BindView(R.id.tv_order_time)
    public TextView tvOrderTime;

    @BindView(R.id.tv_pay_time)
    public TextView tvPayTime;

    @BindView(R.id.tv_pay_type)
    public TextView tvPayType;

    @BindView(R.id.tv_pay_type_transaction)
    public TextView tvPayTypeTransaction;

    @BindView(R.id.tv_pay_type_transaction_number)
    public TextView tvPayTypeTransactionNumber;

    @BindView(R.id.tv_price_all)
    public TextView tvPriceAll;

    @BindView(R.id.tv_price_kd)
    public TextView tvPriceKd;

    @BindView(R.id.tv_send_time)
    public TextView tvSendTime;

    @BindView(R.id.view_kd_number_line)
    public View viewKdNumberLine;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r2v6, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.OrderActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            OrderActivity orderActivity = OrderActivity.this;
            orderActivity.h = (OrderBean) orderActivity.g.getItem(i);
            OrderActivity.this.tvAfterSale.setVisibility(0);
            int id = view.getId();
            if (id == 2131363271) {
                OrderActivity orderActivity2 = OrderActivity.this;
                orderActivity2.M(orderActivity2.h);
                return;
            }
            if (id == 2131364302) {
                var r2 = OrderActivity.this;
                r2.l();
                ContactServiceActivity.e0(r2, true);
            } else {
                if (id != 2131365013) {
                    return;
                }
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse("https://www.baidu.com/s?wd=" + OrderActivity.this.h.getExpress_name() + OrderActivity.this.h.getExpress_bill()));
                OrderActivity.this.startActivity(intent);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<List<OrderBean>>> {
        public b(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.OrderActivity] */
        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<OrderBean>> baseObjectResponse) {
            OrderActivity orderActivity = OrderActivity.this;
            if (orderActivity.rvOrder == null) {
                return;
            }
            orderActivity.g.setList(baseObjectResponse.getData());
            if (OrderActivity.this.g.getEmptyLayout() == null) {
                var r3 = OrderActivity.this;
                r3.l();
                NoDataView noDataView = new NoDataView(r3);
                noDataView.setHint("暂未发现订单~");
                noDataView.setMarginTop(150);
                noDataView.setIvNoDataImg(R.drawable.img_no_order);
                OrderActivity.this.g.setEmptyView(noDataView);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<OrderBean>> {
        public c(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<OrderBean> baseObjectResponse) {
            OrderActivity orderActivity = OrderActivity.this;
            if (orderActivity.rvOrder == null) {
                return;
            }
            orderActivity.M(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public static void N(Context context) {
        context.startActivity(new Intent(context, (Class<?>) OrderActivity.class));
    }

    public static void O(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) OrderActivity.class);
        intent.putExtra("orderNo", str);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        J();
    }

    public final void J() {
        if (!TextUtils.isEmpty(this.i)) {
            finish();
            return;
        }
        if (this.llOrderInfo.getVisibility() == 0) {
            this.llOrderInfo.setVisibility(8);
            this.rvOrder.setVisibility(0);
            this.e.setTitle("我的订单");
        } else if (this.llOrderInfo.getVisibility() == 8) {
            finish();
        }
    }

    public final void K(String str) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setOrderNo(str);
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).d2(linkPromotionRequest).f(k()), new c(false));
    }

    public final void L() {
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).x1().f(j()), new b(false));
    }

    public final void M(OrderBean orderBean) {
        int status = orderBean.getStatus();
        if (status == -1) {
            this.e.setTitle("已退货");
            this.tvAfterSale.setVisibility(8);
        } else if (status == 1) {
            this.e.setTitle("已下单");
        } else if (status == 2) {
            this.e.setTitle("已发货");
        } else if (status == 3) {
            this.e.setTitle("完成交易");
        } else if (status == 4) {
            this.e.setTitle("售后处理中");
        }
        if (TextUtils.isEmpty(orderBean.getExpress_bill())) {
            this.flKdInfo.setVisibility(8);
            this.tvKdNumber2.setText("备货中");
            this.tvLookMaterialFlow.setVisibility(8);
            this.flSendTime.setVisibility(8);
            this.viewKdNumberLine.setVisibility(8);
            this.tvKdNumberCopy.setVisibility(8);
        } else {
            this.flKdInfo.setVisibility(0);
            this.tvKdName.setText(orderBean.getExpress_name());
            this.tvKdNumber.setText(orderBean.getExpress_bill());
            this.tvKdNumber2.setText(orderBean.getExpress_bill());
            this.tvLookMaterialFlow.setVisibility(0);
            this.tvSendTime.setText(j.b(orderBean.getFahuo_date()));
            this.flSendTime.setVisibility(0);
            this.viewKdNumberLine.setVisibility(0);
            this.tvKdNumberCopy.setVisibility(0);
        }
        l();
        glide.g_.a.b.w(this).t(orderBean.getIcon()).i(2131232369).Z(2131232369).A0(this.ivCover);
        this.tvGoodsInfoText.setText(orderBean.getGoods());
        String str = orderBean.getPrice() + "";
        this.tvGoodsPrice.setText(str);
        this.tvGoodsPrice2.setText(str);
        this.tvPriceAll.setText(str);
        this.tvOrderNumber.setText(orderBean.getOrder_no());
        this.tvPayType.setText("支付宝");
        this.tvPayTypeTransaction.setText("支付宝交易号");
        if (orderBean.getPay_type() == 2) {
            this.tvPayType.setText("微信");
            this.tvPayTypeTransaction.setText("微信交易号");
        }
        this.tvPayTypeTransactionNumber.setText(orderBean.getTran_no());
        this.rvOrder.setVisibility(8);
        this.llOrderInfo.setVisibility(0);
        this.tvOrderTime.setText(j.b(orderBean.getCreate_date()));
        this.tvPayTime.setText(j.b(orderBean.getCall_date()));
        this.tvBuyUserInfo.setText(orderBean.getUser_name() + " " + orderBean.getPhone());
        this.tvBuyUserAddress.setText(orderBean.getAddress());
        this.rvOrder.setVisibility(8);
        this.llOrderInfo.setVisibility(0);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_order;
    }

    public void onBackPressed() {
        J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_skip_wl, R.id.tv_kd_number_copy, R.id.tv_pay_type_transaction_number_copy, R.id.tv_look_material_flow, R.id.tv_after_sale})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_after_sale /* 2131364302 */:
                l();
                ContactServiceActivity.e0(this, true);
                return;
            case R.id.tv_kd_number_copy /* 2131364936 */:
                String charSequence = this.tvKdNumber.getText().toString();
                if (TextUtils.isEmpty(charSequence)) {
                    return;
                }
                glide.w_.a.m.c.b(charSequence);
                return;
            case R.id.tv_look_material_flow /* 2131365013 */:
            case R.id.tv_skip_wl /* 2131365400 */:
                if (this.h != null) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse("https://www.baidu.com/s?wd=" + this.h.getExpress_name() + this.h.getExpress_bill()));
                    startActivity(intent);
                    return;
                }
                return;
            case R.id.tv_pay_type_transaction_number_copy /* 2131365137 */:
                String charSequence2 = this.tvPayTypeTransactionNumber.getText().toString();
                if (TextUtils.isEmpty(charSequence2)) {
                    return;
                }
                glide.w_.a.m.c.b(charSequence2);
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.f(8);
        this.e.setIvBg(2131099961);
        if (TextUtils.isEmpty(this.i)) {
            this.e.setTitle("我的订单");
            this.rvOrder.setVisibility(0);
            this.llOrderInfo.setVisibility(8);
        } else {
            this.e.setTitle("订单详情");
            this.rvOrder.setVisibility(8);
            this.llOrderInfo.setVisibility(8);
            K(this.i);
        }
        this.ivVipType.setImageResource(R.drawable.icon_vip_no);
        UserBean j = glide.w_.a.b.b.j();
        if (j.getVipStatus() != 1) {
            if (j.getVipType2() == 1) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_th);
            }
            if (j.getVipType2() == 3) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_ty);
            }
            if (j.getVipType2() == 5) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_tg);
            }
            if (j.getVipType2() == 6) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_pt);
            }
        } else if (j.getVipType2() == 4) {
            this.ivVipType.setImageResource(R.drawable.icon_jp_hur);
        } else if (j.getVipId() == 138 || j.getVipId() == 141) {
            this.ivVipType.setImageResource(R.drawable.icon_vip_yj);
        } else {
            this.ivVipType.setImageResource(R.drawable.icon_vip_yd);
            if (j.getVipId() == 1000) {
                this.ivVipType.setImageResource(R.drawable.icon_ti_yan_vip);
            }
            if (j.getVipId() == 139 || j.getVipId() == 142) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_nd);
            }
        }
        l();
        e i = glide.g_.a.b.w(this).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i.G0(j.getHeadImage());
        i.A0(this.ivUserHead);
        RecyclerView recyclerView = this.rvOrder;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        OrderAdapter orderAdapter = new OrderAdapter(new ArrayList());
        this.g = orderAdapter;
        orderAdapter.addChildClickViewIds(new int[]{R.id.ll_order_root_view, R.id.tv_look_material_flow, R.id.tv_after_sale});
        this.g.setOnItemChildClickListener(new a());
        this.rvOrder.setAdapter(this.g);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.i = intent.getStringExtra("orderNo");
    }
}
