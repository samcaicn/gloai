package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import glide.w_.a.m.i;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CjSelAdapter4 extends BaseRecyclerAdapter<BgBean> {
    public boolean a;
    public int b;

    public CjSelAdapter4(@Nullable List<BgBean> list) {
        super(R.layout.item_ykq_cjz_sel_cj, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cj_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_cj_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order_num);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_use_ing);
        View view = baseViewHolder.getView(R.id.v_select);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_go_sel_cj);
        textView.setText(bgBean.getBgName());
        e i = b.u(CommonApp.e()).i();
        i.G0(bgBean.getBgThumbnailUrl());
        i.Z(2131232369).i(2131232369).A0(imageView);
        textView2.setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        textView3.setVisibility(8);
        view.setVisibility(8);
        textView4.setVisibility(0);
        if (this.a && baseViewHolder.getAdapterPosition() == this.b) {
            textView3.setVisibility(0);
            view.setVisibility(0);
            textView4.setVisibility(8);
        }
        if (i.d("ykq_sel_cj_cunt", 0) >= 5) {
            textView4.setVisibility(8);
        }
    }

    public void b(int i) {
        this.b = i;
    }

    public void c(boolean z) {
        this.a = z;
    }
}
