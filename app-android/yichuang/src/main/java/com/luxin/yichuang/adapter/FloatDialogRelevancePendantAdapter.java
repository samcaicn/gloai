package com.luxin.yichuang.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatDialogRelevancePendantAdapter extends BaseQuickAdapter<BgBean.RelevancePendantBean, BaseViewHolder> {
    public Context a;

    public FloatDialogRelevancePendantAdapter(List<BgBean.RelevancePendantBean> list, Context context) {
        super(R.layout.item_float_dialog_relevance_pendant, list);
        this.a = context;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.RelevancePendantBean relevancePendantBean) {
        baseViewHolder.setText(R.id.tv_bottom_name, relevancePendantBean.getPendantName());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        if (relevancePendantBean.isSvga()) {
            if (!TextUtils.isEmpty(relevancePendantBean.getThumbnailUrl())) {
                b.u(this.a).t(relevancePendantBean.getThumbnailUrl()).A0(imageView);
            } else {
                imageView.setImageResource(R.drawable.icon_svga_cover);
            }
        } else {
            b.u(this.a).t(relevancePendantBean.getThumbnailUrl()).A0(imageView);
        }
        if (relevancePendantBean.isSel()) {
            baseViewHolder.getView(2131362730).setVisibility(0);
        } else {
            baseViewHolder.getView(2131362730).setVisibility(8);
        }
    }
}
