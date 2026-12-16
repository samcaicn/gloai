package com.luxin.yichuang.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.view.NiceImageView;
import f.g.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantSetLocationSonAdapter extends BaseRecyclerAdapter<BgBean.RelevancePendantBean> {
    public BgBean.RelevancePendantBean a;
    public BgBean.RelevancePendantBean b;

    public PendantSetLocationSonAdapter(@Nullable List<BgBean.RelevancePendantBean> list) {
        super(R.layout.item_pendant_set_location_son, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.RelevancePendantBean relevancePendantBean) {
        AppCompatImageView appCompatImageView = (NiceImageView) baseViewHolder.getView(R.id.iv_pendant_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_adjust_status);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_preview_status);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_pendant_preview);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_pendant_adjust);
        b.u(getContext()).t(relevancePendantBean.getPendantBgPath()).A0(appCompatImageView);
        textView3.setVisibility(8);
        textView4.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        if (this.a != null && relevancePendantBean.getId() == this.a.getId()) {
            textView.setVisibility(0);
            return;
        }
        textView4.setVisibility(0);
        textView3.setVisibility(0);
        if (this.b == null || relevancePendantBean.getId() != this.b.getId()) {
            return;
        }
        textView2.setVisibility(0);
        textView3.setVisibility(8);
    }

    public void b(BgBean.RelevancePendantBean relevancePendantBean) {
        this.a = relevancePendantBean;
    }

    public void c(BgBean.RelevancePendantBean relevancePendantBean) {
        this.b = relevancePendantBean;
    }
}
