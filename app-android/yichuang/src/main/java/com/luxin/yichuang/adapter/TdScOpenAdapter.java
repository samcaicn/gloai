package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TdScPackBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.b.b;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScOpenAdapter extends BaseRecyclerAdapter<TdScPackBean> {
    public int a;
    public int b;

    public TdScOpenAdapter(@Nullable List<TdScPackBean> list) {
        super(R.layout.item_td_sc_open, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TdScPackBean tdScPackBean) {
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_root_view);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_type_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_state);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_zt_num);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_zt_size);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_cur_sel);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_type_price);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_free_get);
        TextView textView8 = (TextView) baseViewHolder.getView(2131365107);
        textView.setText(tdScPackBean.getName());
        textView3.setText(String.valueOf(tdScPackBean.getNumber()));
        textView4.setText(tdScPackBean.getSize() + "MB");
        textView6.setText(c.k(tdScPackBean.getPrice().doubleValue()));
        relativeLayout.setBackgroundResource(R.drawable.bg_td_sc_open_sel_un);
        textView5.setVisibility(8);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            relativeLayout.setBackgroundResource(R.drawable.bg_td_sc_open_sel);
            textView5.setVisibility(0);
        }
        textView8.setVisibility(8);
        textView2.setVisibility(8);
        textView7.setVisibility(8);
        if (tdScPackBean.getId() != 2006) {
            if (TextUtils.isEmpty(tdScPackBean.getPrice_remark())) {
                return;
            }
            textView8.setText(tdScPackBean.getPrice_remark());
            textView8.setVisibility(0);
            return;
        }
        if (this.b != 0) {
            if (TextUtils.isEmpty(tdScPackBean.getPrice_remark())) {
                return;
            }
            textView8.setText(tdScPackBean.getPrice_remark());
            textView8.setVisibility(0);
            return;
        }
        if (b.t()) {
            textView2.setVisibility(0);
            textView7.setVisibility(0);
        } else {
            if (TextUtils.isEmpty(tdScPackBean.getPrice_remark())) {
                return;
            }
            textView8.setText(tdScPackBean.getPrice_remark());
            textView8.setVisibility(0);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.b = i;
    }

    public void d(int i) {
        this.a = i;
    }
}
