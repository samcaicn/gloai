package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.n.e;
import glide.r_.a.n.d;
import glide.w_.a.m.a;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusAnimPendantAdapter extends BaseRecyclerAdapter<BgBean.RelevancePendantBean> {
    public boolean a;

    public LocusAnimPendantAdapter(@Nullable List<BgBean.RelevancePendantBean> list) {
        super(R.layout.item_locus_pendant, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.RelevancePendantBean relevancePendantBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_pendant_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_pendant_default_show);
        View view = baseViewHolder.getView(R.id.view_sel);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sel);
        baseViewHolder.getView(R.id.fl_content);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_pendant_name);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_sjx_sel);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_have_locus);
        textView2.setText((baseViewHolder.getAdapterPosition() + 1) + "");
        textView3.setText(relevancePendantBean.getPendantName());
        view.setVisibility(8);
        imageView3.setVisibility(4);
        imageView2.setVisibility(8);
        if (!this.a) {
            b(relevancePendantBean);
        }
        if (relevancePendantBean.isSel()) {
            view.setVisibility(0);
            imageView2.setVisibility(0);
            imageView3.setVisibility(0);
        }
        linearLayout.setVisibility(8);
        if (relevancePendantBean.getLocusAnimBeanList().size() > 0) {
            linearLayout.setVisibility(0);
        }
        textView.setVisibility(8);
        e i = new e().Z(2131232369).i(2131232369);
        String coverUrl = relevancePendantBean.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = relevancePendantBean.getPendantBgPath();
            if (this.a) {
                coverUrl = relevancePendantBean.getThumbnailUrl();
            }
        }
        if (!relevancePendantBean.isSvga()) {
            b.u(getContext()).t(coverUrl).q0(i).A0(imageView);
        } else if (TextUtils.isEmpty(relevancePendantBean.getThumbnailUrl())) {
            imageView.setImageResource(R.drawable.icon_svga_cover);
        } else {
            b.u(getContext()).t(relevancePendantBean.getThumbnailUrl()).q0(i).A0(imageView);
        }
    }

    public final void b(BgBean.RelevancePendantBean relevancePendantBean) {
        for (PendantCustomEntity pendantCustomEntity : d.g()) {
            if (relevancePendantBean.getId() == pendantCustomEntity.getId().longValue()) {
                relevancePendantBean.setSel(true);
                a.b("aatt", "pendantCustomEntity.getPendantName:" + pendantCustomEntity.getPendantName());
                return;
            }
        }
        relevancePendantBean.setSel(false);
    }

    public void c(boolean z) {
        this.a = z;
    }
}
