package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.UseCjBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseCjAdapter extends BaseRecyclerAdapter<UseCjBean> {
    public UseCjAdapter(@Nullable List<UseCjBean> list) {
        super(R.layout.item_use_cj, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, UseCjBean useCjBean) {
        TextView textView = (TextView) baseViewHolder.getView(2131365531);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        textView.setText(useCjBean.getTitle());
        b.u(getContext()).t(useCjBean.getFengmian()).i(2131232369).A0(imageView);
    }
}
