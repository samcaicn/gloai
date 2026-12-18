package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.HbCjBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.n.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HbCjListAdapter extends BaseRecyclerAdapter<HbCjBean> {
    public HbCjListAdapter(@Nullable List<HbCjBean> list) {
        super(R.layout.item_hb_cj_list, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, HbCjBean hbCjBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_hb_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_hb_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_hb_content);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_hb_cunt);
        if (!TextUtils.isEmpty(hbCjBean.getFengmiantu())) {
            b.u(getContext()).t(hbCjBean.getFengmiantu()).q0(new e().Z(2131232369).i(2131232369)).A0(imageView);
        }
        textView.setText(hbCjBean.getTitle());
        textView2.setText(hbCjBean.getContent());
        textView3.setText(hbCjBean.getWenzi());
    }
}
