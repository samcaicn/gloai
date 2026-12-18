package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.HomeZbExampleBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeZbExampleAdapter extends BaseRecyclerAdapter<HomeZbExampleBean> {
    public boolean a;

    public HomeZbExampleAdapter(@Nullable List<HomeZbExampleBean> list) {
        super(R.layout.item_home_zb_example, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, HomeZbExampleBean homeZbExampleBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_home_video_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_order);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_hot_cunt);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_video_title);
        textView.setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        textView3.setText(homeZbExampleBean.getTitle());
        textView2.setVisibility(8);
        if (this.a) {
            b.u(getContext()).t(homeZbExampleBean.getCover()).i(2131232369).Z(2131232369).A0(imageView);
            return;
        }
        if (homeZbExampleBean.getHeatDegree() > 0) {
            textView2.setText("热度 " + homeZbExampleBean.getHeatDegree());
            textView2.setVisibility(0);
        }
        b.u(getContext()).t(homeZbExampleBean.getFengmian()).i(2131232369).Z(2131232369).A0(imageView);
    }

    public void b(boolean z) {
        this.a = z;
    }
}
