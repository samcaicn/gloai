package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.HomeVideoBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.r_.a.n.d;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeHelpVideoAdapter extends BaseRecyclerAdapter<HomeVideoBean> {
    public HomeHelpVideoAdapter(int i, @Nullable List<HomeVideoBean> list) {
        super(i, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, HomeVideoBean homeVideoBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_video_cover);
        TextView textView = (TextView) baseViewHolder.getView(2131365531);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(2131362847);
        textView.setText(homeVideoBean.getTitle());
        int type = homeVideoBean.getType();
        if (type == 1) {
            imageView2.setImageResource(R.drawable.icon_home_video_ls);
        } else if (type == 2) {
            imageView2.setImageResource(R.drawable.icon_home_video_td);
        } else if (type == 3) {
            imageView2.setImageResource(R.drawable.icon_home_video_gf);
        }
        imageView2.setVisibility(0);
        if (d.t) {
            imageView2.setVisibility(8);
        }
        b.u(getContext()).t(homeVideoBean.getCover()).i(2131232369).Z(2131232369).A0(imageView);
    }
}
