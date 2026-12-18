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
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.n.e;
import glide.w_.a.m.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TieZhiLoopAdapter extends BaseRecyclerAdapter<BgBean.RelevancePendantBean> {
    public int a;

    public TieZhiLoopAdapter(@Nullable List<BgBean.RelevancePendantBean> list) {
        super(R.layout.item_tie_zhi_loop, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.RelevancePendantBean relevancePendantBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_pendant_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_pendant_default_show);
        TextView textView2 = (TextView) baseViewHolder.getView(2131365518);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_order);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_pendant_type);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_pendant_name);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_loop_time);
        View view = baseViewHolder.getView(2131365774);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_set_time);
        linearLayout.setVisibility(0);
        if (this.a == 0) {
            linearLayout.setVisibility(4);
        }
        textView3.setText((baseViewHolder.getAdapterPosition() + 1) + "");
        textView5.setText(relevancePendantBean.getPendantName());
        view.setVisibility(0);
        if (baseViewHolder.getAdapterPosition() == getData().size() - 1) {
            view.setVisibility(8);
        }
        textView2.setText("图片");
        textView4.setText("图片");
        textView2.setVisibility(0);
        if (relevancePendantBean.isVideo()) {
            textView4.setText("视频");
            textView2.setText("时长：" + j.n(relevancePendantBean.getVideoTime()));
        }
        if (relevancePendantBean.isSvga()) {
            textView4.setText("SVGA");
        }
        textView6.setText(j.n(relevancePendantBean.getLoopTime()));
        textView.setVisibility(8);
        e i = new e().Z(2131232369).i(2131232369);
        String coverUrl = relevancePendantBean.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = relevancePendantBean.getPendantBgPath();
        }
        if (!relevancePendantBean.isSvga()) {
            b.u(getContext()).t(coverUrl).q0(i).A0(imageView);
        } else if (TextUtils.isEmpty(relevancePendantBean.getThumbnailUrl())) {
            imageView.setImageResource(R.drawable.icon_svga_cover);
        } else {
            b.u(getContext()).t(relevancePendantBean.getThumbnailUrl()).q0(i).A0(imageView);
        }
    }

    public void b(int i) {
        this.a = i;
        notifyDataSetChanged();
    }
}
