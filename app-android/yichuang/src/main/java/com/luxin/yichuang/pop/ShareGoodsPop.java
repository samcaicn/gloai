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
import com.six.common.bean.UserBean;
import com.six.common.bean.VipProductBean2;
import glide.g_.a.b;
import glide.r_.a.p.c0;
import glide.w_.a.b.a;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShareGoodsPop extends BasePopupWindow {

    @BindView(R.id.iv_goods_cover)
    public ImageView ivGoodsCover;
    public final String k;

    @BindView(R.id.tv_buy_goods_price)
    public TextView tvBuyGoodsPrice;

    @BindView(R.id.tv_goods_introduce)
    public TextView tvGoodsIntroduce;

    public ShareGoodsPop(Context context, VipProductBean2 vipProductBean2) {
        super(context);
        String str;
        Q(context.getResources().getColor(2131099961));
        W(80);
        P(true);
        T(false);
        b.t(i()).t(vipProductBean2.getIcon()).i(2131232369).Z(2131232369).A0(this.ivGoodsCover);
        this.tvGoodsIntroduce.setText(vipProductBean2.getGoods());
        this.tvBuyGoodsPrice.setText((vipProductBean2.getPrice() - vipProductBean2.getReduction()) + "");
        UserBean j = glide.w_.a.b.b.j();
        if (TextUtils.isEmpty(j.getName())) {
            str = "尾号：" + e0(j.getPhone());
        } else {
            str = j.getName();
        }
        this.k = str + " 给您推荐了「" + vipProductBean2.getName() + "」\n请复制此消息  打开[易创相机APP] 查看\n#yichuang_shop#" + vipProductBean2.getId();
    }

    public View b() {
        View e = e(R.layout.pop_share_goods);
        ButterKnife.bind(this, e);
        return e;
    }

    public String e0(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 11) ? "" : str.substring(7, 11);
    }

    @OnClick({R.id.ll_share_wechat, R.id.ll_share_copy, 2131364579})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.ll_share_copy /* 2131363441 */:
                c.b(this.k);
                a.d = this.k;
                return;
            case R.id.ll_share_wechat /* 2131363442 */:
                a.d = this.k;
                c0.f(i(), this.k, "com.tencent.mm");
                return;
            case 2131364579:
                f();
                return;
            default:
                return;
        }
    }
}
