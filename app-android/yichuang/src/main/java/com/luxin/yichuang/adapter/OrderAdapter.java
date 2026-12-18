package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.OrderBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.w_.a.m.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class OrderAdapter extends BaseRecyclerAdapter<OrderBean> {
    public OrderAdapter(@Nullable List<OrderBean> list) {
        super(R.layout.item_order, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, OrderBean orderBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_order_state);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_goods_info_text);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_price);
        TextView textView4 = (TextView) baseViewHolder.getView(2131365518);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_price_actual);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_look_material_flow);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_after_sale);
        b.u(getContext()).t(orderBean.getIcon()).i(2131232369).Z(2131232369).A0(imageView);
        textView2.setText(orderBean.getGoods());
        String str = orderBean.getPrice() + "";
        textView3.setText(str);
        textView5.setText(str);
        textView4.setText(j.b(orderBean.getCall_date()));
        textView6.setVisibility(8);
        textView7.setVisibility(0);
        textView.setTextColor(Color.parseColor("#349EFD"));
        int status = orderBean.getStatus();
        if (status == -1) {
            textView.setText("已退货");
            textView.setTextColor(Color.parseColor("#FC2B55"));
            textView7.setVisibility(8);
        } else {
            if (status == 1) {
                textView.setText("已下单");
                return;
            }
            if (status == 2) {
                textView.setText("已发货");
                return;
            }
            if (status == 3) {
                textView.setText("完成交易");
            } else {
                if (status != 4) {
                    return;
                }
                textView.setTextColor(Color.parseColor("#FC2B55"));
                textView.setText("售后处理中");
            }
        }
    }
}
