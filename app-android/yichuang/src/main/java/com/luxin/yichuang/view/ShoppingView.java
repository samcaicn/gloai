package com.luxin.yichuang.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.alipay.sdk.app.PayTask;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.AddressAdapter;
import com.luxin.yichuang.adapter.GoodsAdapter;
import com.luxin.yichuang.bean.AddressInfoBean;
import com.luxin.yichuang.bean.OrderBean;
import com.luxin.yichuang.bean.ProviceBean;
import com.luxin.yichuang.bean.PtVipBean;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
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
import glide.r_.a.p.m;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShoppingView extends LinearLayout {
    public long A;
    public String B;
    public int C;
    public final List<String> a;
    public final List<List<String>> b;
    public final List<List<List<String>>> c;
    public final BaseActivity d;
    public final List<VipProductBean2> e;

    @BindView(R.id.edit_detailed_address)
    public EditText editDetailedAddress;

    @BindView(R.id.edit_name)
    public EditText editName;

    @BindView(R.id.edit_phone)
    public EditText editPhone;

    /* renamed from: f, reason: collision with root package name */
    public final GoodsAdapter f195f;

    @BindView(R.id.fl_send_time)
    public FrameLayout flSendTime;
    public VipProductBean2 g;
    public final glide.v_.a.g.b.a h;
    public double i;

    @BindView(R.id.iv_cover)
    public ImageView ivCover;

    @BindView(R.id.iv_goods_cover)
    public ImageView ivGoodsCover;

    @BindView(R.id.iv_goods_details)
    public ImageView ivGoodsDetails;

    @BindView(R.id.iv_pay_state)
    public ImageView ivPayState;

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;

    @BindView(R.id.iv_sel_wx)
    public ImageView ivSelWx;

    @BindView(R.id.iv_sel_zfb)
    public ImageView ivSelZfb;

    @BindView(R.id.iv_user_head)
    public ImageView ivUserHead;

    @BindView(R.id.iv_vip_type)
    public ImageView ivVipType;

    @BindView(R.id.iv_vip_type3)
    public ImageView ivVipType3;
    public final List<glide.v_.a.g.a> j;
    public String k;
    public String l;

    @BindView(R.id.ll_add_address_root_view)
    public LinearLayout llAddAddressRootView;

    @BindView(R.id.ll_address_list)
    public LinearLayout llAddressList;

    @BindView(R.id.ll_goods_buy)
    public LinearLayout llGoodsBuy;

    @BindView(R.id.ll_goods_details)
    public LinearLayout llGoodsDetails;

    @BindView(R.id.ll_kd_info)
    public LinearLayout llKdInfo;

    @BindView(R.id.ll_kf_view)
    public LinearLayout llKfView;

    @BindView(R.id.ll_order_info)
    public LinearLayout llOrderInfo;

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
    public int m;
    public final AddressAdapter n;

    @BindView(R.id.nestedScrollView)
    public NestedScrollView nestedScrollView;
    public AddressInfoBean o;
    public AddressInfoBean p;
    public u q;
    public String r;

    @BindView(R.id.rv_address)
    public RecyclerView rvAddress;

    @BindView(R.id.rv_goods)
    public RecyclerView rvGods;
    public final List<String> s;
    public boolean t;

    @BindView(R.id.tv_address_info)
    public TextView tvAddressInfo;

    @BindView(R.id.tv_address_user)
    public TextView tvAddressUser;

    @BindView(R.id.tv_after_sale)
    public TextView tvAfterSale;

    @BindView(R.id.tv_again_pay_or_look_order)
    public TextView tvAgainPayOrLookOrder;

    @BindView(R.id.tv_area)
    public TextView tvArea;

    @BindView(R.id.tv_back_zbj)
    public TextView tvBackZbj;

    @BindView(R.id.tv_buy_goods)
    public TextView tvBuyGoods;

    @BindView(R.id.tv_buy_goods_price)
    public TextView tvBuyGoodsPrice;

    @BindView(R.id.tv_buy_goods_yet)
    public TextView tvBuyGoodsYet;

    @BindView(R.id.tv_buy_user_address)
    public TextView tvBuyUserAddress;

    @BindView(R.id.tv_buy_user_info)
    public TextView tvBuyUserInfo;

    @BindView(R.id.tv_goods_info_text)
    public TextView tvGoodsInfoText;

    @BindView(R.id.tv_goods_introduce)
    public TextView tvGoodsIntroduce;

    @BindView(R.id.tv_goods_price)
    public TextView tvGoodsPrice;

    @BindView(R.id.tv_goods_price2)
    public TextView tvGoodsPrice2;

    @BindView(R.id.tv_kd_number2)
    public TextView tvKdNumber2;

    @BindView(R.id.tv_kd_number_copy)
    public TextView tvKdNumberCopy;

    @BindView(R.id.tv_order_number)
    public TextView tvOrderNumber;

    @BindView(R.id.tv_order_time)
    public TextView tvOrderTime;

    @BindView(R.id.tv_pay_goods_price)
    public TextView tvPayGoodsPrice;

    @BindView(R.id.tv_pay_state)
    public TextView tvPayState;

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

    @BindView(R.id.tv_save_address)
    public TextView tvSaveAddress;

    @BindView(R.id.tv_send_time)
    public TextView tvSendTime;

    @BindView(R.id.tv_shopping_title)
    public TextView tvShoppingTitle;
    public String u;
    public final List<OrderBean> v;

    @BindView(R.id.view_kd_number_line)
    public View viewKdNumberLine;
    public String w;
    public String x;
    public boolean y;
    public boolean z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.f_.a_.d.d {
        public a() {
        }

        public void a(int i, int i2, int i3, View view) {
            String str;
            String str2 = (String) ShoppingView.this.a.get(i);
            String str3 = (String) ((List) ShoppingView.this.b.get(i)).get(i2);
            String str4 = (String) ((List) ((List) ShoppingView.this.c.get(i)).get(i2)).get(i3);
            if (TextUtils.equals(str2, str3)) {
                str = str3 + " " + str4 + " ";
            } else {
                str = str2 + " " + str3 + " " + str4 + " ";
            }
            String replace = str.replace("其他", "");
            ShoppingView.this.tvArea.setText(replace);
            glide.w_.a.m.a.b("aaat", replace);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<PayVipBean>> {
        public b(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean> baseObjectResponse) {
            ShoppingView shoppingView = ShoppingView.this;
            if (shoppingView.tvShoppingTitle == null) {
                return;
            }
            if (shoppingView.m != 1) {
                ShoppingView.this.i0(baseObjectResponse.getData(), "VIP充值");
            } else {
                ShoppingView.this.d.o();
                ShoppingView.this.Q(baseObjectResponse.getData().getOrderNo(), "member");
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends BaseObserver<BaseObjectResponse<HuifuMiniappOrderStatusBean>> {
        public c(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ShoppingView.this.z = false;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<HuifuMiniappOrderStatusBean> baseObjectResponse) {
            ShoppingView.this.z = false;
            HuifuMiniappOrderStatusBean data = baseObjectResponse.getData();
            if (data != null && data.isPaid() && TextUtils.equals(ShoppingView.this.r, data.getOrderNo())) {
                ShoppingView.this.y = false;
                ShoppingView shoppingView = ShoppingView.this;
                shoppingView.C = 0;
                shoppingView.X();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            ShoppingView.this.z = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends BaseObserver<BaseObjectResponse<PayVipBean2>> {
        public final /* synthetic */ VipProductBean2 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, VipProductBean2 vipProductBean2) {
            super(z);
            this.d = vipProductBean2;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PayVipBean2> baseObjectResponse) {
            ShoppingView shoppingView = ShoppingView.this;
            if (shoppingView.tvShoppingTitle == null) {
                return;
            }
            if (shoppingView.m == 1) {
                ShoppingView.this.d.o();
                ShoppingView.this.Q(baseObjectResponse.getData().getOrderNo(), "shiwu");
                return;
            }
            ShoppingView.this.h0(baseObjectResponse.getData(), this.d.getPipei() + "购买");
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.v_.a.f.c_.a {
        public e(ShoppingView shoppingView) {
        }

        @Override // glide.v_.a.f.c_.a
        public void a(String str) {
        }

        @Override // glide.v_.a.f.c_.a
        public void onSuccess(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends BaseObserver<BaseObjectResponse<UserOneBean>> {
        public f(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            ShoppingView shoppingView = ShoppingView.this;
            if (shoppingView.C < 20) {
                shoppingView.X();
                ShoppingView.this.C++;
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UserOneBean> baseObjectResponse) {
            UserBean data = baseObjectResponse.getData().getData();
            if (glide.w_.a.b.b.j().equals(data)) {
                return;
            }
            glide.w_.a.b.b.N(data);
            ShoppingView.this.Y(true);
            if (ShoppingView.this.q != null) {
                ShoppingView.this.q.c();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements glide.v_.a.f.c_.b {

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
                    ShoppingView.this.V(this.b);
                    return;
                }
                ShoppingView shoppingView = ShoppingView.this;
                shoppingView.C = 0;
                shoppingView.X();
            }
        }

        public g() {
        }

        @Override // glide.v_.a.f.c_.b
        public void a(int i, String str) {
            ShoppingView.this.getHandler().post(new a(i, str));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends BaseObserver<BaseObjectResponse<AddressInfoBean>> {
        public h() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<AddressInfoBean> baseObjectResponse) {
            ShoppingView shoppingView = ShoppingView.this;
            if (shoppingView.tvArea == null) {
                return;
            }
            shoppingView.o = baseObjectResponse.getData();
            ShoppingView.this.llAddAddressRootView.setVisibility(8);
            ShoppingView.this.c0();
            ShoppingView.this.M(1);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i extends BaseObserver<BaseObjectResponse<List<AddressInfoBean>>> {
        public final /* synthetic */ int d;

        public i(int i) {
            this.d = i;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<AddressInfoBean>> baseObjectResponse) {
            ShoppingView shoppingView = ShoppingView.this;
            if (shoppingView.tvArea == null) {
                return;
            }
            shoppingView.n.setList(baseObjectResponse.getData());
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
            for (AddressInfoBean addressInfoBean : ShoppingView.this.n.getData()) {
                if (addressInfoBean.getStatus() == 0) {
                    ShoppingView.this.o = addressInfoBean;
                    ShoppingView.this.p = addressInfoBean;
                    ShoppingView.this.tvAddressUser.setText("收货人：" + ShoppingView.this.o.getName() + "  " + ShoppingView.this.o.getPhone());
                    TextView textView = ShoppingView.this.tvAddressInfo;
                    StringBuilder sb = new StringBuilder();
                    sb.append(ShoppingView.this.o.getPcc());
                    sb.append(ShoppingView.this.o.getAddress());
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
    public class j extends BaseObserver<BaseObjectResponse<List<OrderBean>>> {
        public j(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<OrderBean>> baseObjectResponse) {
            ShoppingView shoppingView = ShoppingView.this;
            if (shoppingView.tvShoppingTitle == null) {
                return;
            }
            shoppingView.v.clear();
            ShoppingView.this.v.addAll(baseObjectResponse.getData());
            if (ShoppingView.this.f195f != null) {
                ShoppingView.this.f195f.b(ShoppingView.this.v);
                ShoppingView.this.f195f.notifyDataSetChanged();
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements glide.i_.a.a.a.g.b {
        public k() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            ShoppingView shoppingView = ShoppingView.this;
            shoppingView.g = (VipProductBean2) shoppingView.f195f.getItem(i);
            int id = view.getId();
            if (id == 2131362195) {
                ShoppingView shoppingView2 = ShoppingView.this;
                shoppingView2.d0(shoppingView2.g, false);
            } else if (id == 2131365015 && !TextUtils.isEmpty(ShoppingView.this.g.getOrderJson())) {
                ShoppingView.this.f0((OrderBean) glide.w_.a.m.f.c().fromJson(ShoppingView.this.g.getOrderJson(), OrderBean.class));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l extends BaseObserver<BaseObjectResponse<OrderBean>> {
        public l(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<OrderBean> baseObjectResponse) {
            ShoppingView shoppingView = ShoppingView.this;
            if (shoppingView.tvShoppingTitle == null) {
                return;
            }
            shoppingView.f0(baseObjectResponse.getData());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.i_.a.a.a.g.b {
        public m() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            AddressInfoBean addressInfoBean = (AddressInfoBean) ShoppingView.this.n.getItem(i);
            if (view.getId() != 2131362953) {
                return;
            }
            ShoppingView.this.o = addressInfoBean;
            ShoppingView.this.c0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements glide.v_.a.g.b.b {
        public final /* synthetic */ Context a;

        public n(Context context) {
            this.a = context;
        }

        @Override // glide.v_.a.g.b.b
        public void g(List<glide.v_.a.g.a> list, int i) {
            ShoppingView shoppingView = ShoppingView.this;
            if (shoppingView.llSelWxPay == null) {
                return;
            }
            shoppingView.j.clear();
            ShoppingView.this.j.addAll(list);
            boolean z = false;
            boolean z2 = false;
            for (glide.v_.a.g.a aVar : ShoppingView.this.j) {
                if (aVar.a() == 0) {
                    ShoppingView.this.llSelZfbPay.setVisibility(0);
                    z = true;
                }
                if (aVar.a() == 1) {
                    z2 = true;
                }
            }
            if (z && z2) {
                ShoppingView.this.llSelZfbPay.setVisibility(0);
                ShoppingView.this.llSelWxPay.setVisibility(0);
                ShoppingView.this.llZf.getLayoutParams().height = glide.w_.a.m.c.i(158.0f);
                ShoppingView.this.llZf.requestLayout();
            } else {
                if (z) {
                    ShoppingView.this.llSelZfbPay.setVisibility(0);
                    ShoppingView.this.llSelWxPay.setVisibility(8);
                }
                if (z2) {
                    ShoppingView.this.llSelZfbPay.setVisibility(8);
                    ShoppingView.this.llSelWxPay.setVisibility(0);
                    ShoppingView.this.llSelWxPay.performClick();
                }
                ShoppingView.this.llZf.getLayoutParams().height = glide.w_.a.m.c.i(115.0f);
                ShoppingView.this.llZf.requestLayout();
            }
            if (ShoppingView.this.m == 0) {
                String str = ShoppingView.this.i + "";
                Iterator it = ShoppingView.this.j.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    glide.v_.a.g.a aVar2 = (glide.v_.a.g.a) it.next();
                    if (aVar2.a() == 0) {
                        ShoppingView.this.k = aVar2.b();
                        ShoppingView.this.h.m(str, ShoppingView.this.k);
                        break;
                    }
                }
            } else if (ShoppingView.this.m == 1) {
                Iterator it2 = ShoppingView.this.j.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    glide.v_.a.g.a aVar3 = (glide.v_.a.g.a) it2.next();
                    if (aVar3.a() == 1) {
                        String format = new DecimalFormat("0.00").format(((Double.parseDouble(aVar3.c()) / 100.0d) + 1.0d) * ShoppingView.this.i);
                        ShoppingView.this.k = aVar3.b();
                        ShoppingView.this.h.m(format, ShoppingView.this.k);
                        break;
                    }
                }
            }
            ShoppingView.this.h.k();
        }

        @Override // glide.v_.a.g.b.b
        public void h(String str) {
            ShoppingView.this.d.o();
            if (glide.v_.a.e.a.n.equals(ShoppingView.this.k) && str != null) {
                ShoppingView shoppingView = ShoppingView.this;
                shoppingView.U(str, shoppingView.h.i().toString());
            } else {
                if (!glide.v_.a.e.a.o.equals(ShoppingView.this.k) || str == null) {
                    glide.v_.a.e.a.p.equals(ShoppingView.this.k);
                    return;
                }
                Intent intent = new Intent(this.a, (Class<?>) LibH5PayActivity.class);
                intent.putExtra(glide.v_.a.e.a.c, str);
                ShoppingView.this.d.startActivityForResult(intent, glide.v_.a.e.a.d);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShoppingView.this.nestedScrollView.fullScroll(33);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements Runnable {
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
                    ShoppingView shoppingView = ShoppingView.this;
                    shoppingView.C = 0;
                    shoppingView.X();
                } else if (!TextUtils.equals(b, "6001")) {
                    ShoppingView.this.V("支付失败");
                } else {
                    glide.w_.a.m.b.f("取消支付");
                    ShoppingView.this.J();
                }
            }
        }

        public p(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ShoppingView.this.getHandler().post(new a(new PayTask(ShoppingView.this.d).payV2(this.a, true)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class q extends BaseObserver<BaseObjectResponse<List<VipProductBean2>>> {
        public q(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<VipProductBean2>> baseObjectResponse) {
            ShoppingView shoppingView = ShoppingView.this;
            if (shoppingView.tvShoppingTitle == null) {
                return;
            }
            shoppingView.e.clear();
            ShoppingView.this.e.addAll(baseObjectResponse.getData());
            ShoppingView.this.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r extends TypeToken<List<ProviceBean>> {
        public r(ShoppingView shoppingView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class s extends glide.w_.a.g.e {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements m.b {
            public a(s sVar) {
            }

            @Override // glide.r_.a.p.m.b
            public void a(boolean z) {
                if (z) {
                    glide.w_.a.m.b.f("二维码保存成功！");
                } else {
                    glide.w_.a.m.b.f("二维码保存失败！");
                }
            }
        }

        public s() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            glide.r_.a.p.m.c(ShoppingView.this.d, ShoppingView.this.w, glide.r_.a.p.m.a() + "客服二维码.png", new a(this));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class t extends BaseObserver<BaseObjectResponse<PtVipBean>> {
        public t(boolean z) {
            super(z);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<PtVipBean> baseObjectResponse) {
            if (ShoppingView.this.tvShoppingTitle == null) {
                return;
            }
            String value123 = baseObjectResponse.getData().getValue123();
            glide.w_.a.m.a.b("getConfigNew", "客服_内容：" + value123);
            ShoppingView.this.x = value123;
            ShoppingView shoppingView = ShoppingView.this;
            shoppingView.e0(shoppingView.x, true);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface u {
        void a();

        void b(VipProductBean2 vipProductBean2);

        void c();
    }

    public ShoppingView(@NonNull Context context) {
        this(context, null);
    }

    public ShoppingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r5v12, types: [com.six.common.base.BaseActivity, android.app.Activity] */
    public ShoppingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.e = new ArrayList();
        this.j = new ArrayList();
        this.s = new ArrayList();
        this.v = new ArrayList();
        this.B = "member";
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_shopping, (ViewGroup) this, true));
        var r5 = (BaseActivity) getContext();
        this.d = r5;
        P();
        this.rvGods.setLayoutManager(new LinearLayoutManager(getContext()));
        GoodsAdapter goodsAdapter = new GoodsAdapter(new ArrayList());
        this.f195f = goodsAdapter;
        goodsAdapter.addChildClickViewIds(new int[]{R.id.fl_goods_root_view, R.id.tv_look_order});
        goodsAdapter.setOnItemChildClickListener(new k());
        this.rvGods.setAdapter(goodsAdapter);
        this.rvAddress.setLayoutManager(new LinearLayoutManager(getContext()));
        AddressAdapter addressAdapter = new AddressAdapter(new ArrayList());
        this.n = addressAdapter;
        addressAdapter.b(true);
        addressAdapter.addChildClickViewIds(new int[]{R.id.ll_address_root});
        addressAdapter.setOnItemChildClickListener(new m());
        this.rvAddress.setAdapter(addressAdapter);
        M(0);
        this.llSelZfbPay.setVisibility(4);
        this.llSelWxPay.setVisibility(4);
        glide.v_.a.g.b.a aVar = new glide.v_.a.g.b.a(r5, new n(context));
        this.h = aVar;
        aVar.h();
        N();
        b0();
        T();
    }

    public final void I(String str, String str2, String str3, String str4) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setName(str);
        linkPromotionRequest.setPhone(str2);
        linkPromotionRequest.setPcc(str3);
        linkPromotionRequest.setAddress(str4);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).z0(linkPromotionRequest).f(this.d.k()), new h());
    }

    public final void J() {
        glide.v_.a.f.b_.b(this.l, new e(this));
    }

    public void K() {
        if (!this.y || this.z || TextUtils.isEmpty(this.r) || System.currentTimeMillis() - this.A < 1000) {
            return;
        }
        this.z = true;
        HashMap hashMap = new HashMap();
        hashMap.put("orderNo", this.r);
        hashMap.put("orderType", this.B);
        glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).k(hashMap).f(this.d.j()), new c(false));
    }

    public String L(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return sb.toString();
    }

    public final void M(int i2) {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q0().f(this.d.k()), new i(i2));
    }

    public final void N() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).D2().f(this.d.j()), new q(false));
    }

    public void O() {
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.editPhone.getWindowToken(), 0);
    }

    public final void P() {
        for (ProviceBean proviceBean : (List) new Gson().fromJson(L(getContext(), "province.json"), new r(this).getType())) {
            this.a.add(proviceBean.getName());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (ProviceBean.CityBean cityBean : proviceBean.getCity()) {
                arrayList.add(cityBean.getName());
                arrayList2.add(cityBean.getArea());
            }
            this.b.add(arrayList);
            this.c.add(arrayList2);
        }
    }

    public final void Q(String str, String str2) {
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
        this.r = str;
        this.B = str2;
        this.y = true;
        this.A = System.currentTimeMillis();
    }

    public void R(int i2, int i3, @Nullable Intent intent) {
        Log.e("aaat", "onActivityResult:" + i2);
        if (i2 == glide.v_.a.e.a.d) {
            this.d.o();
            if (i3 == glide.v_.a.e.a.e || i3 == glide.v_.a.e.a.f413f) {
                glide.v_.a.a.f().d(this.h.i().toString(), new g());
            }
        }
    }

    public final void S(String str) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setOrderNo(str);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).d2(linkPromotionRequest).f(this.d.k()), new l(false));
    }

    public final void T() {
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).x1().f(this.d.j()), new j(false));
    }

    public void U(String str, String str2) {
        this.l = str2;
        new Thread(new p(str)).start();
    }

    public void V(String str) {
        this.tvShoppingTitle.setText("支付失败");
        this.ivPayState.setImageResource(R.drawable.icon_shopping_pay_fail);
        this.tvPayState.setText("支付失败");
        this.tvBackZbj.setVisibility(8);
        this.tvAgainPayOrLookOrder.setText("重新购买");
        this.llVipType.setVisibility(8);
        this.llPayState.setVisibility(0);
        glide.w_.a.m.b.f(str);
    }

    public final void W(VipProductBean2 vipProductBean2, int i2) {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        linkPromotionRequest.setItemId(vipProductBean2.getId());
        linkPromotionRequest.setAddId(i2);
        glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).d1(linkPromotionRequest).f(this.d.k()), new d(false, vipProductBean2));
    }

    public void X() {
        VipProductBean2 vipProductBean2 = this.g;
        if (vipProductBean2 == null) {
            return;
        }
        if (vipProductBean2.getId() == 2000 || this.g.getId() == 2002 || this.g.getId() == 138 || this.g.getId() == 2014) {
            glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).i2().f(this.d.j()), new f(false));
        } else {
            Y(false);
        }
    }

    public void Y(boolean z) {
        this.tvShoppingTitle.setText("支付完成");
        glide.w_.a.m.b.f("支付成功");
        this.ivPayState.setImageResource(R.drawable.icon_shopping_pay_success);
        this.tvPayState.setText("支付成功");
        this.tvBackZbj.setVisibility(0);
        this.tvAgainPayOrLookOrder.setText("查看订单");
        this.tvAgainPayOrLookOrder.setVisibility(8);
        this.llVipType.setVisibility(8);
        if (z) {
            this.llVipType.setVisibility(0);
            this.ivVipType.setImageResource(R.drawable.icon_vip_no);
            b0();
        } else {
            T();
            this.tvAgainPayOrLookOrder.setVisibility(0);
        }
        this.llPayState.setVisibility(0);
    }

    public final void Z(VipProductBean2 vipProductBean2) {
        if (vipProductBean2 == null) {
            return;
        }
        if (vipProductBean2.getId() == 2000 || vipProductBean2.getId() == 2002 || vipProductBean2.getId() == 138 || vipProductBean2.getId() == 2014) {
            this.d.C("正在支付请稍等...");
            paymentVipRequest paymentviprequest = new paymentVipRequest();
            paymentviprequest.setVipItemId(vipProductBean2.getId());
            glide.w_.a.f.f_.a(((glide.w_.a.f.g_.a) glide.w_.a.f.e_.a().b(glide.w_.a.f.g_.a.class)).g(paymentviprequest).f(this.d.k()), new b(false));
            return;
        }
        if (this.o == null) {
            glide.w_.a.m.b.f("请先选择收货地址");
        } else {
            this.d.C("正在支付请稍等...");
            W(vipProductBean2, this.o.getId());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void a0() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L69
            r0.<init>()     // Catch: java.lang.Throwable -> L69
            java.util.List<com.six.common.bean.VipProductBean2> r1 = r6.e     // Catch: java.lang.Throwable -> L69
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L69
        Lc:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L62
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L69
            com.six.common.bean.VipProductBean2 r2 = (com.six.common.bean.VipProductBean2) r2     // Catch: java.lang.Throwable -> L69
            int r3 = r2.getId()     // Catch: java.lang.Throwable -> L69
            r4 = 2000(0x7d0, float:2.803E-42)
            if (r3 == r4) goto L3b
            int r3 = r2.getId()     // Catch: java.lang.Throwable -> L69
            r4 = 2002(0x7d2, float:2.805E-42)
            if (r3 == r4) goto L3b
            int r3 = r2.getId()     // Catch: java.lang.Throwable -> L69
            r4 = 138(0x8a, float:1.93E-43)
            if (r3 == r4) goto L3b
            int r3 = r2.getId()     // Catch: java.lang.Throwable -> L69
            r4 = 2014(0x7de, float:2.822E-42)
            if (r3 != r4) goto L39
            goto L3b
        L39:
            r3 = 0
            goto L3c
        L3b:
            r3 = 1
        L3c:
            if (r3 == 0) goto L5e
            java.util.List<java.lang.String> r3 = r6.s     // Catch: java.lang.Throwable -> L69
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L69
        L44:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L69
            if (r4 == 0) goto Lc
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L69
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = r2.getPipei()     // Catch: java.lang.Throwable -> L69
            boolean r4 = android.text.TextUtils.equals(r4, r5)     // Catch: java.lang.Throwable -> L69
            if (r4 == 0) goto L44
            r0.add(r2)     // Catch: java.lang.Throwable -> L69
            goto Lc
        L5e:
            r0.add(r2)     // Catch: java.lang.Throwable -> L69
            goto Lc
        L62:
            com.luxin.yichuang.adapter.GoodsAdapter r1 = r6.f195f     // Catch: java.lang.Throwable -> L69
            r1.setList(r0)     // Catch: java.lang.Throwable -> L69
            monitor-exit(r6)
            return
        L69:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.ShoppingView.a0():void");
    }

    public void b0() {
        UserBean j2 = glide.w_.a.b.b.j();
        glide.g_.a.e i2 = glide.g_.a.b.u(getContext()).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i2.G0(j2.getHeadImage());
        i2.A0(this.ivUserHead);
        this.ivVipType.setImageResource(R.drawable.icon_vip_no);
        this.ivVipType3.setImageResource(R.drawable.icon_vip_no);
        if (j2.getVipStatus() != 1) {
            if (j2.getVipType2() == 1) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_th);
                this.ivVipType3.setImageResource(R.drawable.icon_vip_th);
            }
            if (j2.getVipType2() == 3) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_ty);
                this.ivVipType3.setImageResource(R.drawable.icon_vip_ty);
            }
            if (j2.getVipType2() == 5) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_tg);
                this.ivVipType3.setImageResource(R.drawable.icon_vip_tg);
            }
            if (j2.getVipType2() == 6) {
                this.ivVipType.setImageResource(R.drawable.icon_vip_pt);
                this.ivVipType3.setImageResource(R.drawable.icon_vip_pt);
                return;
            }
            return;
        }
        if (j2.getVipType2() == 4) {
            this.ivVipType.setImageResource(R.drawable.icon_jp_hur);
            this.ivVipType3.setImageResource(R.drawable.icon_jp_hur);
            return;
        }
        if (j2.getVipId() == 138 || j2.getVipId() == 141) {
            this.ivVipType.setImageResource(R.drawable.icon_vip_yj);
            this.ivVipType3.setImageResource(R.drawable.icon_vip_yj);
            return;
        }
        this.ivVipType.setImageResource(R.drawable.icon_vip_yd);
        this.ivVipType3.setImageResource(R.drawable.icon_vip_yd);
        if (j2.getVipId() == 1000) {
            this.ivVipType.setImageResource(R.drawable.icon_ti_yan_vip);
            this.ivVipType3.setImageResource(R.drawable.icon_ti_yan_vip);
        }
        if (j2.getVipId() == 139 || j2.getVipId() == 142) {
            this.ivVipType.setImageResource(R.drawable.icon_vip_nd);
            this.ivVipType3.setImageResource(R.drawable.icon_vip_nd);
        }
    }

    public final void c0() {
        if (this.o != null) {
            this.tvAddressUser.setText("收货人：" + this.o.getName() + "  " + this.o.getPhone());
            TextView textView = this.tvAddressInfo;
            StringBuilder sb = new StringBuilder();
            sb.append(this.o.getPcc());
            sb.append(this.o.getAddress());
            textView.setText(sb.toString());
        }
        this.llGoodsDetails.setVisibility(8);
        this.llAddressList.setVisibility(8);
        this.tvShoppingTitle.setText("确认订单");
        this.llGoodsBuy.setVisibility(0);
        this.llSelAddress.setVisibility(8);
        VipProductBean2 vipProductBean2 = this.g;
        if (vipProductBean2 != null) {
            if (vipProductBean2.getId() == 2000 || this.g.getId() == 2002 || this.g.getId() == 138 || this.g.getId() == 2014) {
                this.llSelAddress.setVisibility(8);
            } else {
                this.llSelAddress.setVisibility(0);
            }
        }
    }

    public void d0(VipProductBean2 vipProductBean2, boolean z) {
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
        Iterator<OrderBean> it = this.v.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            OrderBean next = it.next();
            if (next.getStatus() != -1 && next.getItem_id() == vipProductBean2.getId()) {
                vipProductBean2.setOrderJson(glide.w_.a.m.f.a(next));
                break;
            }
        }
        this.g = vipProductBean2;
        this.t = z;
        this.rvGods.setVisibility(8);
        this.tvShoppingTitle.setText("购买商品");
        this.llGoodsDetails.setVisibility(0);
        String k2 = glide.w_.a.m.c.k(vipProductBean2.getPrice() - vipProductBean2.getReduction());
        this.tvBuyGoodsPrice.setText(k2);
        this.tvPayGoodsPrice.setText(k2);
        this.tvGoodsIntroduce.setText(vipProductBean2.getGoods());
        glide.g_.a.b.u(getContext()).t(vipProductBean2.getIcon()).i(2131232369).Z(2131232369).A0(this.ivGoodsCover);
        glide.g_.a.b.u(getContext()).t(vipProductBean2.getLaber5()).i(2131232369).Z(2131232369).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(this.ivGoodsDetails);
        this.tvBuyGoods.setVisibility(8);
        this.tvBuyGoodsYet.setVisibility(8);
        if (vipProductBean2.isYetBuy() || !TextUtils.isEmpty(vipProductBean2.getOrderJson())) {
            this.tvBuyGoodsYet.setVisibility(0);
        } else {
            this.tvBuyGoods.setVisibility(0);
        }
        this.nestedScrollView.post(new o());
    }

    public void e0(String str, boolean z) {
        this.w = str;
        glide.g_.a.b.u(getContext()).t(str).A0(this.ivQrCode);
        if (z) {
            this.tvShoppingTitle.setText("订单客服");
        } else {
            this.tvShoppingTitle.setText("联系客服");
        }
        this.llKfView.setVisibility(0);
    }

    public final void f0(OrderBean orderBean) {
        int status = orderBean.getStatus();
        if (status == -1) {
            this.u = "已退货";
            this.tvAfterSale.setVisibility(8);
        } else if (status == 1) {
            this.u = "已下单";
        } else if (status == 2) {
            this.u = "已发货";
        } else if (status == 3) {
            this.u = "完成交易";
        } else if (status == 4) {
            this.u = "售后处理中";
        }
        this.tvShoppingTitle.setText(this.u);
        if (TextUtils.isEmpty(orderBean.getExpress_bill())) {
            this.tvKdNumber2.setText("备货中");
            this.flSendTime.setVisibility(8);
            this.viewKdNumberLine.setVisibility(8);
            this.tvKdNumberCopy.setVisibility(8);
        } else {
            this.tvKdNumber2.setText(orderBean.getExpress_bill());
            this.tvSendTime.setText(glide.w_.a.m.j.b(orderBean.getFahuo_date()));
            this.flSendTime.setVisibility(0);
            this.viewKdNumberLine.setVisibility(0);
            this.tvKdNumberCopy.setVisibility(0);
        }
        glide.g_.a.b.u(getContext()).t(orderBean.getIcon()).i(2131232369).Z(2131232369).A0(this.ivCover);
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
        this.tvOrderTime.setText(glide.w_.a.m.j.b(orderBean.getCreate_date()));
        this.tvPayTime.setText(glide.w_.a.m.j.b(orderBean.getCall_date()));
        this.tvBuyUserInfo.setText(orderBean.getUser_name() + " " + orderBean.getPhone());
        this.tvBuyUserAddress.setText(orderBean.getAddress());
        this.llOrderInfo.setVisibility(0);
    }

    public void g0() {
        this.tvShoppingTitle.setText("商品列表");
        this.rvGods.setVisibility(0);
    }

    public final void h0(PayVipBean2 payVipBean2, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", glide.w_.a.b.a.p);
            jSONObject.put("body", str);
            jSONObject.put("total_fee", payVipBean2.getPrice());
            glide.w_.a.m.a.e("充值金额 vipMoney = " + payVipBean2.getPrice());
            jSONObject.put("out_trade_no", payVipBean2.getOrderNo());
            this.r = payVipBean2.getOrderNo();
            jSONObject.put("notify_url", payVipBean2.getNotifyurl());
            glide.w_.a.m.a.e("notify_url" + payVipBean2.getNotifyurl());
            jSONObject.put("package_name", this.d.getPackageName());
            jSONObject.put("publickey", glide.w_.a.b.a.q);
            jSONObject.put("privatekey", glide.w_.a.b.a.r);
            glide.w_.a.m.a.e("pay_json:" + jSONObject.toString());
            this.i = Double.parseDouble(this.h.j(jSONObject.toString()).getString("total_fee"));
            this.h.h();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void i0(PayVipBean payVipBean, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appid", glide.w_.a.b.a.p);
            jSONObject.put("body", str);
            jSONObject.put("total_fee", payVipBean.getSumPrice());
            glide.w_.a.m.a.e("充值金额 vipMoney = " + payVipBean.getSumPrice());
            jSONObject.put("out_trade_no", payVipBean.getOrderNo());
            this.r = payVipBean.getOrderNo();
            jSONObject.put("notify_url", payVipBean.getNotifyurl());
            glide.w_.a.m.a.e("notify_url" + payVipBean.getNotifyurl());
            jSONObject.put("package_name", this.d.getPackageName());
            jSONObject.put("publickey", glide.w_.a.b.a.q);
            jSONObject.put("privatekey", glide.w_.a.b.a.r);
            glide.w_.a.m.a.e("pay_json:" + jSONObject.toString());
            this.i = Double.parseDouble(this.h.j(jSONObject.toString()).getString("total_fee"));
            this.h.h();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @OnClick({R.id.tv_shopping_close, R.id.tv_back_zbj, R.id.tv_again_pay_or_look_order, R.id.tv_buy_goods, R.id.ll_sel_address, R.id.ll_sel_zfb_pay, R.id.ll_sel_wx_pay, R.id.tv_pay_goods, R.id.ll_add_address, R.id.tv_save_address, R.id.tv_area, R.id.tv_kd_number_copy, R.id.tv_pay_type_transaction_number_copy, R.id.tv_after_sale, R.id.tv_save_qr_code})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.ll_add_address /* 2131362936 */:
                if (this.n.getItemCount() > 0) {
                    this.editName.setText(((AddressInfoBean) this.n.getItem(0)).getName());
                    this.editPhone.setText(((AddressInfoBean) this.n.getItem(0)).getPhone());
                } else {
                    this.editName.setText("");
                    this.editPhone.setText("");
                }
                this.tvSaveAddress.setText("保存并使用");
                this.tvArea.setText("");
                this.editDetailedAddress.setText("");
                this.llAddressList.setVisibility(8);
                this.tvShoppingTitle.setText("新增收货地址");
                this.llAddAddressRootView.setVisibility(0);
                return;
            case R.id.ll_sel_address /* 2131363413 */:
                this.llGoodsBuy.setVisibility(8);
                this.tvShoppingTitle.setText("选择地址");
                this.llAddressList.setVisibility(0);
                return;
            case R.id.ll_sel_wx_pay /* 2131363430 */:
                this.ivSelZfb.setImageResource(2131231241);
                this.ivSelWx.setImageResource(2131231240);
                this.m = 1;
                return;
            case R.id.ll_sel_zfb_pay /* 2131363432 */:
                this.ivSelZfb.setImageResource(2131231240);
                this.ivSelWx.setImageResource(2131231241);
                this.m = 0;
                return;
            case R.id.tv_after_sale /* 2131364302 */:
                if (!TextUtils.isEmpty(this.x)) {
                    e0(this.x, true);
                    return;
                }
                PtVipBean ptVipBean = new PtVipBean();
                ptVipBean.setKey123("vip_kf");
                glide.w_.a.f.f_.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).h1(ptVipBean).f(this.d.j()), new t(false));
                return;
            case R.id.tv_again_pay_or_look_order /* 2131364305 */:
                if (!TextUtils.equals(this.tvAgainPayOrLookOrder.getText().toString(), "重新购买")) {
                    S(this.r);
                    return;
                } else {
                    this.llPayState.setVisibility(8);
                    c0();
                    return;
                }
            case R.id.tv_area /* 2131364347 */:
                O();
                glide.f_.a_.b_.a aVar = new glide.f_.a_.b_.a(getContext(), new a());
                aVar.h("城市选择");
                aVar.c(-16777216);
                aVar.g(-16777216);
                aVar.b(16);
                aVar.e(2.5f);
                aVar.d(9);
                aVar.f(false);
                glide.f_.a_.f.b a2 = aVar.a();
                a2.z(this.a, this.b, this.c);
                a2.u();
                return;
            case R.id.tv_back_zbj /* 2131364358 */:
                setVisibility(8);
                return;
            case R.id.tv_buy_goods /* 2131364562 */:
                this.o = this.p;
                c0();
                return;
            case R.id.tv_kd_number_copy /* 2131364936 */:
                String charSequence = this.tvKdNumber2.getText().toString();
                if (TextUtils.isEmpty(charSequence)) {
                    return;
                }
                glide.w_.a.m.c.b(charSequence);
                return;
            case R.id.tv_pay_goods /* 2131365129 */:
                Z(this.g);
                return;
            case R.id.tv_pay_type_transaction_number_copy /* 2131365137 */:
                String charSequence2 = this.tvPayTypeTransactionNumber.getText().toString();
                if (TextUtils.isEmpty(charSequence2)) {
                    return;
                }
                glide.w_.a.m.c.b(charSequence2);
                return;
            case R.id.tv_save_address /* 2131365281 */:
                String obj = this.editName.getText().toString();
                if (TextUtils.isEmpty(obj)) {
                    glide.w_.a.m.b.f("请输入收货人名称");
                    return;
                }
                String obj2 = this.editPhone.getText().toString();
                if (TextUtils.isEmpty(obj2)) {
                    glide.w_.a.m.b.f("请输入收货人手机号码");
                    return;
                }
                if (obj2.length() != 11) {
                    glide.w_.a.m.b.f("请输入正确的手机号！");
                    return;
                }
                String charSequence3 = this.tvArea.getText().toString();
                if (TextUtils.isEmpty(charSequence3)) {
                    glide.w_.a.m.b.f("请选择收货人区域");
                    return;
                }
                String obj3 = this.editDetailedAddress.getText().toString();
                if (TextUtils.isEmpty(charSequence3)) {
                    glide.w_.a.m.b.f("请输入收货人详细地址");
                    return;
                } else {
                    I(obj, obj2, charSequence3, obj3);
                    return;
                }
            case R.id.tv_save_qr_code /* 2131365289 */:
                if (TextUtils.isEmpty(this.w)) {
                    return;
                }
                new glide.w_.a.g.c(this.d).b(new s(), "android.permission.WRITE_EXTERNAL_STORAGE");
                return;
            case R.id.tv_shopping_close /* 2131365367 */:
                if (this.llKfView.getVisibility() == 0) {
                    if (this.llOrderInfo.getVisibility() != 0) {
                        setVisibility(8);
                        return;
                    } else {
                        this.llKfView.setVisibility(8);
                        this.tvShoppingTitle.setText(this.u);
                        return;
                    }
                }
                if (this.llOrderInfo.getVisibility() == 0) {
                    if (this.rvGods.getVisibility() == 0) {
                        this.tvShoppingTitle.setText("商品列表");
                        this.llOrderInfo.setVisibility(8);
                        return;
                    } else if (this.llPayState.getVisibility() == 0) {
                        setVisibility(8);
                        return;
                    }
                }
                if (this.llPayState.getVisibility() == 0) {
                    setVisibility(8);
                    return;
                }
                if (this.llAddAddressRootView.getVisibility() == 0) {
                    this.llAddAddressRootView.setVisibility(8);
                    this.tvShoppingTitle.setText("选择地址");
                    this.llAddressList.setVisibility(0);
                    return;
                }
                if (this.llAddressList.getVisibility() == 0) {
                    c0();
                    return;
                }
                if (this.llGoodsBuy.getVisibility() == 0) {
                    this.llGoodsBuy.setVisibility(8);
                    this.tvShoppingTitle.setText("购买商品");
                    this.llGoodsDetails.setVisibility(0);
                    return;
                } else if (this.llGoodsDetails.getVisibility() != 0) {
                    setVisibility(8);
                    return;
                } else {
                    if (this.t) {
                        setVisibility(8);
                        return;
                    }
                    this.llGoodsDetails.setVisibility(8);
                    this.tvShoppingTitle.setText("商品列表");
                    this.rvGods.setVisibility(0);
                    return;
                }
            default:
                return;
        }
    }

    public void setGoodsJiangJieName(String str) {
        for (VipProductBean2 vipProductBean2 : this.e) {
            if (TextUtils.equals(str, vipProductBean2.getPipei())) {
                u uVar = this.q;
                if (uVar != null) {
                    uVar.b(vipProductBean2);
                    return;
                }
                return;
            }
        }
    }

    public void setOnGoneCallback(u uVar) {
        this.q = uVar;
    }

    public void setShangJiaList(List<String> list) {
        this.s.clear();
        this.s.addAll(list);
        a0();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        u uVar;
        super.setVisibility(i2);
        this.t = false;
        this.llKfView.setVisibility(8);
        this.llOrderInfo.setVisibility(8);
        this.llPayState.setVisibility(8);
        this.rvGods.setVisibility(8);
        this.llGoodsDetails.setVisibility(8);
        this.llGoodsBuy.setVisibility(8);
        this.llAddressList.setVisibility(8);
        this.llAddAddressRootView.setVisibility(8);
        this.g = null;
        if (i2 == 8 && (uVar = this.q) != null) {
            uVar.a();
        }
        if (i2 == 0) {
            N();
        }
    }
}
