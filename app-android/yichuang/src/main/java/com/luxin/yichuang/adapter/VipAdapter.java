package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.bean.VipProductBean2;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipAdapter extends BaseRecyclerAdapter<VipProductBean2> {
    public VipAdapter(@Nullable List<VipProductBean2> list) {
        super(R.layout.item_vip_set_meal, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, VipProductBean2 vipProductBean2) {
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_is_sel);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_vip_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_vip_price);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_vip_price_describe);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_is_recommend);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_daily_price);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_is_sel);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_vip_j300);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_vip_type);
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
        textView.setText(vipProductBean2.getName());
        if (vipProductBean2.getId() == 138) {
            textView6.setText("/终身");
        } else if (vipProductBean2.getId() == 139) {
            textView6.setText("/1年");
        } else if (vipProductBean2.getId() == 140) {
            textView6.setText("/1个月");
        }
        textView2.setText(c.k(vipProductBean2.getPrice() - vipProductBean2.getReduction()) + "元");
        textView3.setVisibility(4);
        if (vipProductBean2.getReduction() > 0) {
            textView3.setText("原价" + c.k(vipProductBean2.getPrice()) + "元");
            textView3.setPaintFlags(textView3.getPaintFlags() | 16);
            textView3.setVisibility(0);
            imageView2.setVisibility(0);
        }
        textView5.setText(vipProductBean2.getPriceRemark());
        if (TextUtils.isEmpty(vipProductBean2.getRemark())) {
            textView4.setVisibility(8);
        } else {
            textView4.setVisibility(0);
            textView4.setText(vipProductBean2.getRemark());
        }
        if (vipProductBean2.getIsSelect() == 1) {
            linearLayout.setBackgroundResource(R.drawable.bg_vip_set_meal_item_1);
            textView5.setTextColor(-1);
            textView4.setTextColor(Color.parseColor("#29325A"));
        } else {
            linearLayout.setBackgroundResource(R.drawable.bg_vip_set_meal_item_0);
            textView5.setTextColor(Color.parseColor("#F2679D"));
            textView4.setTextColor(Color.parseColor("#CBD4E5"));
        }
    }
}
