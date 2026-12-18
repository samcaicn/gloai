package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.UpUserBean;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.luxin.yichuang.ui.act.YcMallActivity;
import com.six.common.base.BaseActivity;
import com.six.common.bean.VipProductBean2;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import glide.w_.a.m.g;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GoodsShowSharePop extends BasePopupWindow {

    @BindView(R.id.iv_goods_cover)
    public ImageView ivGoodsCover;

    @BindView(R.id.iv_ls_head)
    public ImageView ivLsHead;
    public int k;
    public VipProductBean2 l;

    @BindView(R.id.tv_buy_goods_price)
    public TextView tvBuyGoodsPrice;

    @BindView(R.id.tv_goods_introduce)
    public TextView tvGoodsIntroduce;

    @BindView(R.id.tv_look)
    public TextView tvLook;

    @BindView(R.id.tv_ls_name)
    public TextView tvLsName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<UpUserBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<UpUserBean> baseObjectResponse) {
            UpUserBean.UpUserDTO upUser;
            if (GoodsShowSharePop.this.tvGoodsIntroduce == null || (upUser = baseObjectResponse.getData().getUpUser()) == null) {
                return;
            }
            if (!TextUtils.isEmpty(upUser.getHeadImage())) {
                glide.g_.a.b.t(GoodsShowSharePop.this.i()).t(upUser.getHeadImage()).i(R.drawable.icon_default_user_head).Z(R.drawable.icon_default_user_head).A0(GoodsShowSharePop.this.ivLsHead);
            }
            if (TextUtils.isEmpty(upUser.getName())) {
                return;
            }
            GoodsShowSharePop.this.tvLsName.setText(upUser.getName());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends BaseObserver<BaseObjectResponse<VipProductBean2>> {
        public b() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<VipProductBean2> baseObjectResponse) {
            GoodsShowSharePop goodsShowSharePop = GoodsShowSharePop.this;
            if (goodsShowSharePop.tvGoodsIntroduce == null) {
                return;
            }
            goodsShowSharePop.l = baseObjectResponse.getData();
            glide.g_.a.b.t(GoodsShowSharePop.this.i()).t(GoodsShowSharePop.this.l.getIcon()).i(2131232369).Z(2131232369).A0(GoodsShowSharePop.this.ivGoodsCover);
            GoodsShowSharePop goodsShowSharePop2 = GoodsShowSharePop.this;
            goodsShowSharePop2.tvGoodsIntroduce.setText(goodsShowSharePop2.l.getGoods());
            GoodsShowSharePop.this.tvBuyGoodsPrice.setText((GoodsShowSharePop.this.l.getPrice() - GoodsShowSharePop.this.l.getReduction()) + "");
            g.a(GoodsShowSharePop.this.i());
            GoodsShowSharePop.this.a0();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public GoodsShowSharePop(Context context) {
        super(context);
        Q(context.getResources().getColor(2131099698));
        W(17);
        P(true);
        T(false);
        glide.r_.a.p.g.b(this.tvLook);
        this.tvGoodsIntroduce.setText("--");
        this.tvBuyGoodsPrice.setText("--");
    }

    public View b() {
        View e = e(R.layout.pop_goods_show_share);
        ButterKnife.bind(this, e);
        return e;
    }

    public void f() {
        super.f();
    }

    public void g0(String str) {
        this.tvLsName.setText("--");
        BaseActivity baseActivity = (BaseActivity) i();
        if (TextUtils.isEmpty(glide.w_.a.b.b.j().getUpUserId())) {
            this.tvLsName.setText("易创官方");
        } else {
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).X1().f(baseActivity.k()), new a());
        }
        try {
            if (TextUtils.isEmpty(str) || !str.contains("#yichuang_shop#")) {
                return;
            }
            this.k = Integer.parseInt(str.split("#yichuang_shop#")[r6.length - 1]);
            LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
            linkPromotionRequest.setId(this.k);
            glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).V2(linkPromotionRequest).f(baseActivity.k()), new b());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @OnClick({R.id.tv_look, 2131362658})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362658) {
            f();
        } else {
            if (id != 2131365008) {
                return;
            }
            YcMallActivity.t0(i(), glide.w_.a.m.f.a(this.l));
            f();
        }
    }
}
