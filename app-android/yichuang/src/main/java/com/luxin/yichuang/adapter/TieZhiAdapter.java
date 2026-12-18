package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.n.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TieZhiAdapter extends BaseRecyclerAdapter<BgBean.RelevancePendantBean> {
    public TieZhiAdapter(@Nullable List<BgBean.RelevancePendantBean> list) {
        super(R.layout.item_tie_zhi, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.RelevancePendantBean relevancePendantBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tie_zhi_cover);
        View view = baseViewHolder.getView(R.id.view_use);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_use);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_tz_name);
        view.setVisibility(8);
        textView.setVisibility(8);
        textView2.setText(relevancePendantBean.getPendantName());
        String thumbnailUrl = relevancePendantBean.getThumbnailUrl();
        if (!TextUtils.isEmpty(thumbnailUrl)) {
            b.u(getContext()).t(thumbnailUrl).q0(new e().Z(2131232369).i(2131232369)).A0(imageView);
        } else if (relevancePendantBean.isSvga()) {
            imageView.setImageResource(R.drawable.icon_svga_cover);
        }
        if (relevancePendantBean.isSel()) {
            view.setVisibility(0);
            textView.setVisibility(0);
        }
    }
}
