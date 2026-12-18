package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.OrderBean;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.bean.VipProductBean2;
import glide.g_.a.b;
import glide.w_.a.m.c;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GoodsAdapter extends BaseRecyclerAdapter<VipProductBean2> {
    public List<OrderBean> a;

    public GoodsAdapter(@Nullable List<VipProductBean2> list) {
        super(R.layout.item_goods, list);
        this.a = new ArrayList();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, VipProductBean2 vipProductBean2) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_goods_info_text);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_price);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_price_line);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_price_line);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_buy);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_yet_vip);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_look_order);
        b.u(getContext()).t(vipProductBean2.getIcon()).i(2131232369).Z(2131232369).A0(imageView);
        textView.setText(vipProductBean2.getGoods());
        textView2.setText(c.k(vipProductBean2.getPrice() - vipProductBean2.getReduction()));
        relativeLayout.setVisibility(8);
        if (vipProductBean2.getReduction() > 0) {
            textView3.setText(vipProductBean2.getPrice() + "");
            relativeLayout.setVisibility(0);
        }
        textView4.setVisibility(8);
        textView5.setVisibility(8);
        textView6.setVisibility(8);
        if (glide.w_.a.b.b.t()) {
            if (vipProductBean2.getId() == 2000 || vipProductBean2.getId() == 2002 || vipProductBean2.getId() == 138 || vipProductBean2.getId() == 2014) {
                textView5.setVisibility(0);
                textView5.setText("您已经是金牌VIP");
                vipProductBean2.setYetBuy(true);
            } else {
                textView4.setVisibility(0);
            }
        } else if (glide.w_.a.b.b.s()) {
            if (vipProductBean2.getId() == 138 || vipProductBean2.getId() == 2014) {
                textView5.setVisibility(0);
                textView5.setText("您已经是终身SVIP会员");
                vipProductBean2.setYetBuy(true);
            } else {
                textView4.setVisibility(0);
            }
        } else if (!glide.w_.a.b.b.o()) {
            textView4.setVisibility(0);
        } else if (vipProductBean2.getId() == 2014) {
            textView5.setVisibility(0);
            textView5.setText("您已经是普通VIP会员");
            vipProductBean2.setYetBuy(true);
        } else {
            textView4.setVisibility(0);
        }
        if (vipProductBean2.getId() == 2000 || vipProductBean2.getId() == 2002 || vipProductBean2.getId() == 138 || vipProductBean2.getId() == 2014) {
            return;
        }
        for (OrderBean orderBean : this.a) {
            if (orderBean.getStatus() >= 1 && orderBean.getItem_id() == vipProductBean2.getId()) {
                textView4.setVisibility(8);
                textView6.setVisibility(0);
                textView5.setVisibility(0);
                textView5.setText("已购买过");
                vipProductBean2.setOrderJson(glide.a(orderBean));
                return;
            }
        }
    }

    public void b(List<OrderBean> list) {
        this.a.clear();
        this.a.addAll(list);
    }
}
