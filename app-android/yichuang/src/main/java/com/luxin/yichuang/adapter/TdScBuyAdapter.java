package com.luxin.yichuang.adapter;

import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TdScPackBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScBuyAdapter extends BaseRecyclerAdapter<TdScPackBean> {
    public int a;

    public TdScBuyAdapter(@Nullable List<TdScPackBean> list) {
        super(R.layout.item_td_sc_buy, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TdScPackBean tdScPackBean) {
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_root_view);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_type_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_cur_sel);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_type_price);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_sm);
        textView.setText(tdScPackBean.getName());
        textView3.setText(c.k(tdScPackBean.getPrice().doubleValue()));
        textView4.setText("可使用ta分享的所有素材（包含后续更新）");
        if (tdScPackBean.getId() == 2011) {
            textView4.setText("可使用" + tdScPackBean.getName() + "内的素材（包含后续更新）");
        }
        relativeLayout.setBackgroundResource(R.drawable.bg_td_sc_open_sel_un);
        textView2.setVisibility(8);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            relativeLayout.setBackgroundResource(R.drawable.bg_td_sc_open_sel);
            textView2.setVisibility(0);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }
}
