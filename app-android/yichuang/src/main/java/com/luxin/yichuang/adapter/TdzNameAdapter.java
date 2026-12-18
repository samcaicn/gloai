package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TdScBuyTdzBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdzNameAdapter extends BaseRecyclerAdapter<TdScBuyTdzBean.SellerNameDTO> {
    public int a;

    public TdzNameAdapter(@Nullable List<TdScBuyTdzBean.SellerNameDTO> list) {
        super(R.layout.item_tdz_name, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TdScBuyTdzBean.SellerNameDTO sellerNameDTO) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tdz_name);
        View view = baseViewHolder.getView(R.id.view_interval);
        textView.setText(sellerNameDTO.getName());
        textView.setBackgroundResource(R.drawable.shape_tdz_name_sel_un);
        textView.setTextColor(Color.parseColor("#7D8BC2"));
        if (this.a == baseViewHolder.getAdapterPosition()) {
            textView.setBackgroundResource(R.drawable.shape_tdz_name_sel);
            textView.setTextColor(c.p(2131099969));
        }
        view.setVisibility(0);
        if (baseViewHolder.getAdapterPosition() == getData().size() - 1) {
            view.setVisibility(8);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }
}
