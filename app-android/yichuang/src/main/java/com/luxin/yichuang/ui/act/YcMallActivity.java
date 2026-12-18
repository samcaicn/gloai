package com.luxin.yichuang.ui.act;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.alipay.sdk.app.PayTask;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.GoodsAdapter;
import com.luxin.yichuang.bean.AddressInfoBean;
import com.luxin.yichuang.bean.OrderBean;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.luxin.yichuang.pop.ShareGoodsPop;
import com.sgl.library.activity.LibH5PayActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import com.six.common.bean.HuifuMiniappOrderStatusBean;
import com.six.common.bean.PayVipBean;
import com.six.common.bean.PayVipBean2;
import com.six.common.bean.UserBean;
import com.six.common.bean.UserOneBean;
import com.six.common.bean.VipProductBean2;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import com.six.common.net.requestBean.paymentVipRequest;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YcMallActivity extends BaseActivity {
    public GoodsAdapter h;
    public VipProductBean2 i;

    @BindView(R.id.iv_goods_cover)
    public ImageView ivGoodsCover;

    @BindView(R.id.iv_goods_details)
    public ImageView ivGoodsDetails;

    @BindView(R.id.iv_pay_state)
    public ImageView ivPayState;

    @BindView(R.id.iv_sel_wx)
    public ImageView ivSelWx;

    @BindView(R.id.iv_sel_zfb)
    public ImageView ivSelZfb;

    @BindView(R.id.iv_vip_type)
    public ImageView ivVipType;
    public glide.v_.a.g.b.a j;
    public double k;

    @BindView(R.id.ll_goods_buy)
    public LinearLayout llGoodsBuy;

    @BindView(R.id.ll_goods_details)
    public LinearLayout llGoodsDetails;

    @BindView(R.id.ll_pay_state)
    public LinearLayout llPayState;

    @BindView(R.id.ll_sel_address)
    public LinearLayout llSelAddress;

    @BindView(R.id.ll_sel_wx_pay)
    public LinearLayout llSelWxPay;

    @BindView(R.id.ll_sel_zfb_pay)
    public LinearLayout llSelZfbPay;

    @BindView(R.id.ll_vip_type)
    public LinearLayout llVipType;

    @BindView(R.id.ll_zf)
    public LinearLayout llZf;
    public String m;
    public String n;

    @BindView(R.id.nestedScrollView)
    public NestedScrollView nestedScrollView;
    public int o;
    public String p;
    public int q;
    public boolean r;

    @BindView(R.id.rv_goods)
    public RecyclerView rvGods;
    public boolean s;
    public long t;

    @BindView(R.id.tv_address_info)
    public TextView tvAddressInfo;

    @BindView(R.id.tv_address_user)
    public TextView tvAddressUser;

    @BindView(R.id.tv_again_pay_or_look_order)
    public TextView tvAgainPayOrLookOrder;

    @BindView(R.id.tv_buy_goods)
    public TextView tvBuyGoods;

    @BindView(R.id.tv_buy_goods_price)
    public TextView tvBuyGoodsPrice;

    @BindView(R.id.tv_buy_goods_yet)
    public TextView tvBuyGoodsYet;

    @BindView(R.id.tv_goods_introduce)
    public TextView tvGoodsIntroduce;

    @BindView(R.id.tv_my_order)
    public TextView tvMyOrder;

    @BindView(R.id.tv_pay_goods_price)
    public TextView tvPayGoodsPrice;

    @BindView(R.id.tv_pay_state)
    public TextView tvPayState;

    @BindView(R.id.tv_share_goods)
    public TextView tvShareGoods;
    public boolean v;
    public AddressInfoBean w;
    public AddressInfoBean x;
    public String y;
    public final List<VipProductBean2> g = new ArrayList();
    public final List<glide.v_.a.g.a> l = new ArrayList();
    public String u = "shiwu";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.v_.a.f.c_.a {
        public a(YcMallActivity ycMallActivity) {
        }

        @Override // glide.v_.a.f.c_.a
        public void a(String str) {
        }

        @Override // glide.v_.a.f.c_.a
        public void onSuccess(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<UserOneBean>> {
        public b(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            YcMallActivity ycMallActivity = YcMallActivity.this;
            if (ycMallActivity.q < 20) {
                ycMallActivity.l0();
                YcMallActivity.this.q++;
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
            UserBean data = baseObjectResponse.getData().getData();
            if (glide.w_.a.b.b.j().equals(data)) {
                return;
            }
            glide.w_.a.b.b.N(data);
            YcMallActivity.this.m0(true);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<List<AddressInfoBean>>> {
        public final /* synthetic */ int d;

        public c(int i) {
            this.d = i;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<AddressInfoBean>> baseObjectResponse) {
            if (YcMallActivity.this.rvGods == null) {
                return;
            }
            int i = this.d;
            if (i != 0) {
                if (i == 1) {
                    glide.w_.a.m.b.f("地址添加成功");
                    return;
                } else {
                    if (i == 2) {
                        glide.w_.a.m.b.f("地址修改成功");
                        return;
                    }
                    return;
                }
            }
            for (AddressInfoBean addressInfoBean : baseObjectResponse.getData()) {
                if (addressInfoBean.getStatus() == 0) {
                    YcMallActivity.this.w = addressInfoBean;
                    YcMallActivity.this.x = addressInfoBean;
                    YcMallActivity.this.tvAddressUser.setText("收货人：" + YcMallActivity.this.w.getName() + "  " + YcMallActivity.this.w.getPhone());
                    TextView textView = YcMallActivity.this.tvAddressInfo;
                    StringBuilder sb = new StringBuilder();
                    sb.append(YcMallActivity.this.w.getPcc());
                    sb.append(YcMallActivity.this.w.getAddress());
                    textView.setText(sb.toString());
                    return;
                }
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.v_.a.f.c_.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public a(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a != 1) {
                    YcMallActivity.this.j0(this.b);
                    return;
                }
                YcMallActivity ycMallActivity = YcMallActivity.this;
                ycMallActivity.q = 0;
                ycMallActivity.l0();
            }
        }

        public d() {
        }

        @Override // glide.v_.a.f.c_.b
        public void a(int i, String str) {
            YcMallActivity.this.m().post(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.b {
        public e() {
        }

        /* JADX WARN: Type inference failed for: r3v8, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YcMallActivity] */
        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            YcMallActivity ycMallActivity = YcMallActivity.this;
            ycMallActivity.i = (VipProductBean2) ycMallActivity.h.getItem(i);
            int id = view.getId();
            if (id == 2131362195) {
                YcMallActivity ycMallActivity2 = YcMallActivity.this;
                ycMallActivity2.r0(ycMallActivity2.i);
            } else if (id == 2131365015 && !TextUtils.isEmpty(YcMallActivity.this.i.getOrderJson())) {
                OrderBean orderBean = (OrderBean) glide.w_.a.m.f.c().fromJson(YcMallActivity.this.i.getOrderJson(), OrderBean.class);
                YcMallActivity.this.v = true;
                var r3 = YcMallActivity.this;
                r3.l();
                OrderActivity.O(r3, orderBean.getOrder_no());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements glide.v_.a.g.b.b {
        public f() {
        }

        @Override // glide.v_.a.g.b.b
        public void g(List<glide.v_.a.g.a> list, int i) {
            YcMallActivity ycMallActivity = YcMallActivity.this;
            if (ycMallActivity.llSelWxPay == null) {
                return;
            }
            ycMallActivity.l.clear();
            YcMallActivity.this.l.addAll(list);
            boolean z = false;
            boolean z2 = false;
            for (glide.v_.a.g.a aVar : YcMallActivity.this.l) {
                if (aVar.a() == 0) {
                    YcMallActivity.this.llSelZfbPay.setVisibility(0);
                    z = true;
                }
                if (aVar.a() == 1) {
                    z2 = true;
                }
            }
            if (z && z2) {
                YcMallActivity.this.llSelZfbPay.setVisibility(0);
                YcMallActivity.this.llSelWxPay.setVisibility(0);
                YcMallActivity.this.llZf.getLayoutParams().height = glide.w_.a.m.c.i(158.0f);
                YcMallActivity.this.llZf.requestLayout();
            } else {
                if (z) {
                    YcMallActivity.this.llSelZfbPay.setVisibility(0);
                    YcMallActivity.this.llSelWxPay.setVisibility(8);
                }
                if (z2) {
                    YcMallActivity.this.llSelZfbPay.setVisibility(8);
                    YcMallActivity.this.llSelWxPay.setVisibility(0);
                    YcMallActivity.this.llSelWxPay.performClick();
                }
                YcMallActivity.this.llZf.getLayoutParams().height = glide.w_.a.m.c.i(115.0f);
                YcMallActivity.this.llZf.requestLayout();
            }
            if (YcMallActivity.this.o == 0) {
                String str = YcMallActivity.this.k + "";
                Iterator it = YcMallActivity.this.l.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    glide.v_.a.g.a aVar2 = (glide.v_.a.g.a) it.next();
                    if (aVar2.a() == 0) {
                        YcMallActivity.this.m = aVar2.b();
                        YcMallActivity.this.j.m(str, YcMallActivity.this.m);
                        break;
                    }
                }
            } else if (YcMallActivity.this.o == 1) {
                Iterator it2 = YcMallActivity.this.l.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    glide.v_.a.g.a aVar3 = (glide.v_.a.g.a) it2.next();
                    if (aVar3.a() == 1) {
                        String format = new DecimalFormat("0.00").format(((Double.parseDouble(aVar3.c()) / 100.0d) + 1.0d) * YcMallActivity.this.k);
                        YcMallActivity.this.m = aVar3.b();
                        YcMallActivity.this.j.m(format, YcMallActivity.this.m);
                        break;
                    }
                }
            }
            YcMallActivity.this.j.k();
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YcMallActivity] */
        @Override // glide.v_.a.g.b.b
        public void h(String str) {
            YcMallActivity.this.o();
            if (glide.v_.a.e.a.n.equals(YcMallActivity.this.m) && str != null) {
                YcMallActivity ycMallActivity = YcMallActivity.this;
                ycMallActivity.i0(str, ycMallActivity.j.i().toString());
            } else {
                if (!glide.v_.a.e.a.o.equals(YcMallActivity.this.m) || str == null) {
                    glide.v_.a.e.a.p.equals(YcMallActivity.this.m);
                    return;
                }
                var r1 = YcMallActivity.this;
                r1.l();
                Intent intent = new Intent((Context) r1, (Class<?>) LibH5PayActivity.class);
                intent.putExtra(glide.v_.a.e.a.c, str);
                YcMallActivity.this.startActivityForResult(intent, glide.v_.a.e.a.d);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YcMallActivity.this.nestedScrollView.fullScroll(33);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<List<VipProductBean2>>> {
        public h(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<VipProductBean2>> baseObjectResponse) {
            YcMallActivity ycMallActivity = YcMallActivity.this;
            if (ycMallActivity.rvGods == null) {
                return;
            }
            ycMallActivity.g.clear();
            YcMallActivity.this.g.addAll(baseObjectResponse.getData());
            YcMallActivity.this.o0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<List<OrderBean>>> {
        public i(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<OrderBean>> baseObjectResponse) {
            if (YcMallActivity.this.h == null) {
                return;
            }
            YcMallActivity.this.h.b(baseObjectResponse.getData());
            YcMallActivity.this.h.notifyDataSetChanged();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            if (YcMallActivity.this.h == null) {
                return;
            }
            YcMallActivity.this.h.b(new ArrayList());
            YcMallActivity.this.h.notifyDataSetChanged();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j extends BaseObserver<BaseObjectResponse<PayVipBean>> {
        public j(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean> baseObjectResponse) {
            YcMallActivity ycMallActivity = YcMallActivity.this;
            if (ycMallActivity.rvGods == null) {
                return;
            }
            ycMallActivity.v0(baseObjectResponse.getData(), "VIP充值");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k extends BaseObserver<BaseObjectResponse<PayVipBean2>> {
        public final /* synthetic */ VipProductBean2 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z, VipProductBean2 vipProductBean2) {
            super(z);
            this.d = vipProductBean2;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean2> baseObjectResponse) {
            YcMallActivity ycMallActivity = YcMallActivity.this;
            if (ycMallActivity.rvGods == null) {
                return;
            }
            if (ycMallActivity.o == 1) {
                YcMallActivity.this.o();
                YcMallActivity.this.g0(baseObjectResponse.getData().getOrderNo(), "shiwu");
                return;
            }
            YcMallActivity.this.u0(baseObjectResponse.getData(), this.d.getPipei() + "购买");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends BaseObserver<BaseObjectResponse<HuifuMiniappOrderStatusBean>> {
        public l(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            YcMallActivity.this.s = false;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<HuifuMiniappOrderStatusBean> baseObjectResponse) {
            YcMallActivity.this.s = false;
            HuifuMiniappOrderStatusBean data = baseObjectResponse.getData();
            if (data != null && data.isPaid() && TextUtils.equals(YcMallActivity.this.p, data.getOrderNo())) {
                YcMallActivity.this.r = false;
                YcMallActivity ycMallActivity = YcMallActivity.this;
                ycMallActivity.q = 0;
                ycMallActivity.l0();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            YcMallActivity.this.s = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements Runnable {
        public final /* synthetic */ String a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ Map a;

            public a(Map map) {
                this.a = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                glide.v_.a.d.a aVar = new glide.v_.a.d.a(this.a);
                aVar.a();
                String b = aVar.b();
                if (TextUtils.equals(b, "9000")) {
                    YcMallActivity ycMallActivity = YcMallActivity.this;
                    ycMallActivity.q = 0;
                    ycMallActivity.l0();
                } else if (!TextUtils.equals(b, "6001")) {
                    YcMallActivity.this.j0("支付失败");
                } else {
                    glide.w_.a.m.b.f("取消支付");
                    YcMallActivity.this.c0();
                }
            }
        }

        public m(String str) {
            this.a = str;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.YcMallActivity, android.app.Activity] */
        @Override // java.lang.Runnable
        public void run() {
            var r1 = YcMallActivity.this;
            r1.l();
            YcMallActivity.this.m().post(new a(new PayTask((Activity) r1).payV2(this.a, true)));
        }
    }

    public static void s0(Context context) {
        context.startActivity(new Intent(context, (Class<?>) YcMallActivity.class));
    }

    public static void t0(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) YcMallActivity.class);
        intent.putExtra("goodsJsonString", str);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        b0();
    }

    public final void b0() {
        if (this.llPayState.getVisibility() == 0) {
            this.llPayState.setVisibility(8);
            if (TextUtils.equals(this.tvAgainPayOrLookOrder.getText().toString(), "重新购买")) {
                q0();
                return;
            }
            this.llGoodsBuy.setVisibility(8);
            this.llGoodsDetails.setVisibility(8);
            this.tvMyOrder.setVisibility(0);
            this.tvShareGoods.setVisibility(8);
            this.rvGods.setVisibility(0);
            this.e.setTitle("易创商店");
            h0();
            return;
        }
        if (this.llGoodsBuy.getVisibility() == 0) {
            this.llGoodsBuy.setVisibility(8);
            this.llGoodsDetails.setVisibility(0);
            this.tvMyOrder.setVisibility(8);
            this.tvShareGoods.setVisibility(0);
            this.rvGods.setVisibility(8);
            this.e.setTitle("购买商品");
            return;
        }
        if (this.llGoodsDetails.getVisibility() != 0) {
            if (this.rvGods.getVisibility() == 0) {
                finish();
                return;
            } else {
                finish();
                return;
            }
        }
        this.llGoodsDetails.setVisibility(8);
        this.tvMyOrder.setVisibility(0);
        this.tvShareGoods.setVisibility(8);
        this.rvGods.setVisibility(0);
        this.e.setTitle("易创商店");
        h0();
    }

    public final void c0() {
        glide.v_.a.f.b_.b(this.n, new a(this));
    }

    public final void d0() {
        if (!this.r || this.s || TextUtils.isEmpty(this.p) || System.currentTimeMillis() - this.t < 1000) {
            return;
        }
        this.s = true;
        HashMap hashMap = new HashMap();
        hashMap.put("orderNo", this.p);
        hashMap.put("orderType", this.u);
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).k(hashMap).f(j()), new l(false));
    }

    public final void e0(int i2) {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q0().f(k()), new c(i2));
    }

    public final void f0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).D2().f(j()), new h(false));
    }

    public final void g0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            glide.w_.a.m.b.f("业务订单号为空，请重新下单");
            return;
        }
        IWXAPI g2 = CommonApp.g();
        if (g2 == null || !g2.isWXAppInstalled()) {
            glide.w_.a.m.b.f("请先安装微信");
            return;
        }
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = glide.w_.a.b.a.m;
        req.path = "pages/huifu-entry/index?orderNo=" + Uri.encode(str) + "&orderType=" + Uri.encode(str2) + "&launchId=" + System.currentTimeMillis();
        req.miniprogramType = 0;
        if (!g2.sendReq(req)) {
            glide.w_.a.m.b.f("打开微信支付小程序失败，请稍后重试");
            return;
        }
        this.p = str;
        this.u = str2;
        this.r = true;
        this.t = System.currentTimeMillis();
    }

    public final void h0() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).x1().f(j()), new i(false));
    }

    public void i0(String str, String str2) {
        this.n = str2;
        new Thread(new m(str)).start();
    }

    public void j0(String str) {
        glide.w_.a.m.b.f(str);
        this.ivPayState.setImageResource(R.drawable.icon_shopping_pay_fail);
        this.tvPayState.setText("支付失败");
        this.tvAgainPayOrLookOrder.setText("重新购买");
        this.llVipType.setVisibility(8);
        this.e.setTitle("支付失败");
        this.llPayState.setVisibility(0);
    }

    public final void k0(VipProductBean2 vipProductBean2, int i2) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setItemId(vipProductBean2.getId());
        linkPromotionRequest.setAddId(i2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).d1(linkPromotionRequest).f(k()), new k(false, vipProductBean2));
    }

    public void l0() {
        VipProductBean2 vipProductBean2 = this.i;
        if (vipProductBean2 == null) {
            return;
        }
        if (vipProductBean2.getId() == 2000 || this.i.getId() == 2002 || this.i.getId() == 138 || this.i.getId() == 2014) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).i2().f(j()), new b(false));
        } else {
            m0(false);
        }
    }

    public void m0(boolean z) {
        glide.w_.a.m.b.f("支付成功");
        this.ivPayState.setImageResource(R.drawable.icon_shopping_pay_success);
        this.tvPayState.setText("支付成功");
        this.tvAgainPayOrLookOrder.setText("查看订单");
        this.tvAgainPayOrLookOrder.setVisibility(8);
        this.llVipType.setVisibility(8);
        if (z) {
            this.llVipType.setVisibility(0);
            this.ivVipType.setImageResource(R.drawable.icon_vip_no);
            p0();
        } else {
            this.tvAgainPayOrLookOrder.setVisibility(0);
        }
        this.e.setTitle("支付完成");
        this.llPayState.setVisibility(0);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_yc_mall;
    }

    public final void n0(VipProductBean2 vipProductBean2) {
        if (vipProductBean2 == null) {
            return;
        }
        if (vipProductBean2.getId() == 2000 || vipProductBean2.getId() == 2002 || vipProductBean2.getId() == 138 || vipProductBean2.getId() == 2014) {
            C("正在支付请稍等...");
            paymentVipRequest paymentviprequest = new paymentVipRequest();
            paymentviprequest.setVipItemId(vipProductBean2.getId());
            glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).g(paymentviprequest).f(k()), new j(false));
            return;
        }
        if (this.w == null) {
            glide.w_.a.m.b.f("请先选择收货地址");
        } else {
            C("正在支付请稍等...");
            k0(vipProductBean2, this.w.getId());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x000c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void o0() {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L49
            r0.<init>()     // Catch: java.lang.Throwable -> L49
            java.util.List<com.six.common.bean.VipProductBean2> r1 = r5.g     // Catch: java.lang.Throwable -> L49
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L49
        Lc:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L42
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L49
            com.six.common.bean.VipProductBean2 r2 = (com.six.common.bean.VipProductBean2) r2     // Catch: java.lang.Throwable -> L49
            int r3 = r2.getId()     // Catch: java.lang.Throwable -> L49
            r4 = 2000(0x7d0, float:2.803E-42)
            if (r3 == r4) goto L3b
            int r3 = r2.getId()     // Catch: java.lang.Throwable -> L49
            r4 = 2002(0x7d2, float:2.805E-42)
            if (r3 == r4) goto L3b
            int r3 = r2.getId()     // Catch: java.lang.Throwable -> L49
            r4 = 138(0x8a, float:1.93E-43)
            if (r3 == r4) goto L3b
            int r3 = r2.getId()     // Catch: java.lang.Throwable -> L49
            r4 = 2014(0x7de, float:2.822E-42)
            if (r3 != r4) goto L39
            goto L3b
        L39:
            r3 = 0
            goto L3c
        L3b:
            r3 = 1
        L3c:
            if (r3 != 0) goto Lc
            r0.add(r2)     // Catch: java.lang.Throwable -> L49
            goto Lc
        L42:
            com.luxin.yichuang.adapter.GoodsAdapter r1 = r5.h     // Catch: java.lang.Throwable -> L49
            r1.setList(r0)     // Catch: java.lang.Throwable -> L49
            monitor-exit(r5)
            return
        L49:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.act.YcMallActivity.o0():void");
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == glide.v_.a.e.a.d) {
            o();
            if (i3 == glide.v_.a.e.a.e || i3 == glide.v_.a.e.a.f413f) {
                glide.v_.a.a.f().d(this.j.i().toString(), new d());
                return;
            }
            return;
        }
        if (i2 == 123 && i3 == 124 && intent != null) {
            String stringExtra = intent.getStringExtra("selAddressInfoBeanJson");
            String stringExtra2 = intent.getStringExtra("defaultAddressInfoBeanJson");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            this.w = (AddressInfoBean) glide.w_.a.m.f.c().fromJson(stringExtra, AddressInfoBean.class);
            if (!TextUtils.isEmpty(stringExtra2)) {
                this.x = (AddressInfoBean) glide.w_.a.m.f.c().fromJson(stringExtra2, AddressInfoBean.class);
            }
            q0();
        }
    }

    public void onBackPressed() {
        b0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_my_order, R.id.tv_share_goods, R.id.tv_again_pay_or_look_order, R.id.tv_buy_goods, R.id.ll_sel_address, R.id.ll_sel_zfb_pay, R.id.ll_sel_wx_pay, R.id.tv_pay_goods})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_sel_address /* 2131363413 */:
                l();
                SettingActivity.f0(this, true, 123);
                return;
            case R.id.ll_sel_wx_pay /* 2131363430 */:
                this.ivSelZfb.setImageResource(2131231241);
                this.ivSelWx.setImageResource(2131231240);
                this.o = 1;
                return;
            case R.id.ll_sel_zfb_pay /* 2131363432 */:
                this.ivSelZfb.setImageResource(2131231240);
                this.ivSelWx.setImageResource(2131231241);
                this.o = 0;
                return;
            case R.id.tv_again_pay_or_look_order /* 2131364305 */:
                this.llPayState.setVisibility(8);
                if (TextUtils.equals(this.tvAgainPayOrLookOrder.getText().toString(), "重新购买")) {
                    q0();
                    return;
                }
                this.v = true;
                l();
                OrderActivity.O(this, this.p);
                this.rvGods.setVisibility(0);
                this.llGoodsBuy.setVisibility(8);
                this.llGoodsDetails.setVisibility(8);
                this.tvMyOrder.setVisibility(0);
                this.tvShareGoods.setVisibility(8);
                this.e.setTitle("易创商店");
                return;
            case R.id.tv_buy_goods /* 2131364562 */:
                this.w = this.x;
                q0();
                return;
            case R.id.tv_my_order /* 2131365056 */:
                this.v = true;
                l();
                OrderActivity.N(this);
                return;
            case R.id.tv_pay_goods /* 2131365129 */:
                n0(this.i);
                return;
            case R.id.tv_share_goods /* 2131365364 */:
                if (this.i != null) {
                    l();
                    new ShareGoodsPop(this, this.i).a0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        if (this.v) {
            this.v = false;
            h0();
        }
        d0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void p() {
        e0(0);
        f0();
        h0();
        this.llSelZfbPay.setVisibility(4);
        this.llSelWxPay.setVisibility(4);
        l();
        glide.v_.a.g.b.a aVar = new glide.v_.a.g.b.a(this, new f());
        this.j = aVar;
        aVar.h();
    }

    public void p0() {
        UserBean j2 = glide.w_.a.b.b.j();
        this.ivVipType.setImageResource(R.drawable.icon_vip_no);
        if (j2.getVipStatus() != 1) {
            if (j2.getVipType2() == 1) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_th);
            }
            if (j2.getVipType2() == 3) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_ty);
            }
            if (j2.getVipType2() == 5) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_tg);
            }
            if (j2.getVipType2() == 6) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_pt);
                return;
            }
            return;
        }
        if (j2.getVipType2() == 4) {
            this.ivVipType.setImageResource(R.drawable.icon_jp_hur);
            return;
        }
        if (j2.getVipId() == 138 || j2.getVipId() == 141) {
            this.ivVipType.setImageResource(R.drawable.icon_vip_yj);
            return;
        }
        this.ivVipType.setImageResource(R.drawable.icon_vip_yd);
        if (j2.getVipId() == 1000) {
            this.ivVipType.setImageResource(R.drawable.icon_ti_yan_vip);
        }
        if (j2.getVipId() == 139 || j2.getVipId() == 142) {
            this.ivVipType.setImageResource(R.drawable.icon_vip_nd);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.e.setTitle("易创商店");
        this.llPayState.setVisibility(8);
        this.rvGods.setVisibility(0);
        this.llGoodsDetails.setVisibility(8);
        this.llGoodsBuy.setVisibility(8);
        this.tvMyOrder.setVisibility(0);
        this.tvShareGoods.setVisibility(8);
        if (!TextUtils.isEmpty(this.y)) {
            this.tvMyOrder.setVisibility(8);
            this.tvShareGoods.setVisibility(0);
            r0(this.i);
        }
        RecyclerView recyclerView = this.rvGods;
        l();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        GoodsAdapter goodsAdapter = new GoodsAdapter(new ArrayList());
        this.h = goodsAdapter;
        goodsAdapter.addChildClickViewIds(new int[]{R.id.fl_goods_root_view, R.id.tv_look_order});
        this.h.setOnItemChildClickListener(new e());
        this.rvGods.setAdapter(this.h);
    }

    public final void q0() {
        if (this.w != null) {
            this.tvAddressUser.setText("收货人：" + this.w.getName() + "  " + this.w.getPhone());
            TextView textView = this.tvAddressInfo;
            StringBuilder sb = new StringBuilder();
            sb.append(this.w.getPcc());
            sb.append(this.w.getAddress());
            textView.setText(sb.toString());
        }
        VipProductBean2 vipProductBean2 = this.i;
        if (vipProductBean2 != null) {
            if (vipProductBean2.getId() == 2000 || this.i.getId() == 2002 || this.i.getId() == 138 || this.i.getId() == 2014) {
                this.llSelAddress.setVisibility(8);
            } else {
                this.llSelAddress.setVisibility(0);
            }
        }
        this.e.setTitle("确认订单");
        this.llGoodsDetails.setVisibility(8);
        this.tvMyOrder.setVisibility(0);
        this.tvShareGoods.setVisibility(8);
        this.llGoodsBuy.setVisibility(0);
    }

    public void r0(VipProductBean2 vipProductBean2) {
        if (vipProductBean2 == null) {
            return;
        }
        if (glide.w_.a.b.b.t()) {
            if (vipProductBean2.getId() == 2000 || vipProductBean2.getId() == 2002 || vipProductBean2.getId() == 138 || vipProductBean2.getId() == 2014) {
                vipProductBean2.setYetBuy(true);
            }
        } else if (glide.w_.a.b.b.s()) {
            if (vipProductBean2.getId() == 138 || vipProductBean2.getId() == 2014) {
                vipProductBean2.setYetBuy(true);
            }
        } else if (glide.w_.a.b.b.o() && vipProductBean2.getId() == 2014) {
            vipProductBean2.setYetBuy(true);
        }
        this.i = vipProductBean2;
        String k2 = glide.w_.a.m.c.k(vipProductBean2.getPrice() - vipProductBean2.getReduction());
        this.tvBuyGoodsPrice.setText(k2);
        this.tvPayGoodsPrice.setText(k2);
        this.tvGoodsIntroduce.setText(vipProductBean2.getGoods());
        l();
        glide.g_.a.b.w(this).t(vipProductBean2.getIcon()).i(2131232369).Z(2131232369).A0(this.ivGoodsCover);
        l();
        glide.g_.a.b.w(this).t(vipProductBean2.getLaber5()).i(2131232369).Z(2131232369).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(this.ivGoodsDetails);
        this.tvBuyGoods.setVisibility(8);
        this.tvBuyGoodsYet.setVisibility(8);
        if (vipProductBean2.isYetBuy() || !TextUtils.isEmpty(vipProductBean2.getOrderJson())) {
            this.tvBuyGoodsYet.setVisibility(0);
        } else {
            this.tvBuyGoods.setVisibility(0);
        }
        this.nestedScrollView.post(new g());
        this.e.setTitle("购买商品");
        this.rvGods.setVisibility(8);
        this.llGoodsDetails.setVisibility(0);
        this.tvMyOrder.setVisibility(8);
        this.tvShareGoods.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0(PayVipBean2 payVipBean2, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", glide.w_.a.b.a.p);
            jSONObject.put("body", str);
            jSONObject.put("total_fee", payVipBean2.getPrice());
            glide.w_.a.m.a.e("充值金额 vipMoney = " + payVipBean2.getPrice());
            jSONObject.put("out_trade_no", payVipBean2.getOrderNo());
            this.p = payVipBean2.getOrderNo();
            jSONObject.put("notify_url", payVipBean2.getNotifyurl());
            glide.w_.a.m.a.e("notify_url" + payVipBean2.getNotifyurl());
            jSONObject.put("package_name", getPackageName());
            jSONObject.put("publickey", glide.w_.a.b.a.q);
            jSONObject.put("privatekey", glide.w_.a.b.a.r);
            glide.w_.a.m.a.e("pay_json:" + jSONObject.toString());
            this.k = Double.parseDouble(this.j.j(jSONObject.toString()).getString("total_fee"));
            this.j.h();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        String stringExtra = intent.getStringExtra("goodsJsonString");
        this.y = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.i = (VipProductBean2) glide.w_.a.m.f.c().fromJson(this.y, VipProductBean2.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0(PayVipBean payVipBean, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", glide.w_.a.b.a.p);
            jSONObject.put("body", str);
            jSONObject.put("total_fee", payVipBean.getSumPrice());
            glide.w_.a.m.a.e("充值金额 vipMoney = " + payVipBean.getSumPrice());
            jSONObject.put("out_trade_no", payVipBean.getOrderNo());
            this.p = payVipBean.getOrderNo();
            jSONObject.put("notify_url", payVipBean.getNotifyurl());
            glide.w_.a.m.a.e("notify_url" + payVipBean.getNotifyurl());
            jSONObject.put("package_name", getPackageName());
            jSONObject.put("publickey", glide.w_.a.b.a.q);
            jSONObject.put("privatekey", glide.w_.a.b.a.r);
            glide.w_.a.m.a.e("pay_json:" + jSONObject.toString());
            this.k = Double.parseDouble(this.j.j(jSONObject.toString()).getString("total_fee"));
            this.j.h();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
