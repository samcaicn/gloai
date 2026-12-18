package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierRelevancePendantAdapter extends BaseRecyclerAdapter<BgBean.RelevancePendantBean> {
    public TierRelevancePendantAdapter(@Nullable List<BgBean.RelevancePendantBean> list) {
        super(R.layout.item_tier_relevance_pendant, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.RelevancePendantBean relevancePendantBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_pendant_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_pendant_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tier_pendant_default_show);
        textView.setText(relevancePendantBean.getPendantName());
        imageView.setVisibility(8);
        textView3.setVisibility(8);
        textView2.setText((baseViewHolder.getAdapterPosition() + 1) + "");
        String coverUrl = relevancePendantBean.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = relevancePendantBean.getPendantBgPath();
        }
        b.u(getContext()).t(coverUrl).A0(imageView);
        imageView.setVisibility(0);
        if (baseViewHolder.getAdapterPosition() == 0) {
            textView3.setVisibility(0);
        }
    }
}
