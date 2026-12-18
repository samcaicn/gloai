package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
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
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplatePendantAdapter extends BaseRecyclerAdapter<BgBean.RelevancePendantBean> {
    public boolean a;
    public boolean b;
    public String c;

    public TemplatePendantAdapter(@Nullable List<BgBean.RelevancePendantBean> list) {
        super(R.layout.item_template_pendant, list);
        this.c = "已选中";
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.RelevancePendantBean relevancePendantBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_pendant_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_pendant_default_show);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order);
        textView2.setVisibility(0);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_pendant_name);
        View view = baseViewHolder.getView(R.id.view_sel);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_sel);
        textView2.setText((baseViewHolder.getAdapterPosition() + 1) + "");
        textView3.setText(relevancePendantBean.getPendantName());
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_template_pendant_edit);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_template_pendant_delete);
        textView5.setVisibility(0);
        textView6.setVisibility(0);
        view.setVisibility(8);
        textView4.setVisibility(8);
        baseViewHolder.getView(R.id.iv_sjx_sel).setVisibility(4);
        b(relevancePendantBean);
        if (relevancePendantBean.isSel()) {
            view.setVisibility(0);
            textView4.setVisibility(0);
            baseViewHolder.getView(R.id.iv_sjx_sel).setVisibility(0);
            textView5.setVisibility(8);
            textView6.setVisibility(8);
        }
        if (this.a) {
            textView6.setText("移除");
        }
        TextView textView7 = (TextView) baseViewHolder.getView(2131365518);
        TextView textView8 = (TextView) baseViewHolder.getView(R.id.tv_full_screen);
        textView7.setVisibility(8);
        textView8.setVisibility(8);
        textView2.setVisibility(8);
        textView5.setVisibility(0);
        if (relevancePendantBean.isSel()) {
            textView7.setText("图片");
            textView7.setVisibility(0);
            textView8.setVisibility(0);
            if (relevancePendantBean.isVideo()) {
                textView7.setText("视频");
            }
            if (relevancePendantBean.isSvga()) {
                textView7.setText("SVGA");
            }
        } else {
            textView2.setVisibility(0);
        }
        imageView.setVisibility(0);
        textView.setVisibility(8);
        if (baseViewHolder.getAdapterPosition() == 0) {
            textView.setVisibility(0);
        }
        String coverUrl = relevancePendantBean.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = relevancePendantBean.getPendantBgPath();
        }
        if (!relevancePendantBean.isSvga()) {
            b.u(getContext()).t(coverUrl).q0(new e().Z(2131232369).i(2131232369)).A0(imageView);
        } else if (TextUtils.isEmpty(relevancePendantBean.getThumbnailUrl())) {
            imageView.setImageResource(R.drawable.icon_svga_cover);
        } else {
            b.u(getContext()).t(relevancePendantBean.getThumbnailUrl()).q0(new e().Z(2131232369).i(2131232369)).A0(imageView);
        }
        if (this.b) {
            textView6.setVisibility(8);
            textView8.setVisibility(8);
            textView5.setVisibility(8);
            textView4.setText(this.c);
        }
    }

    public final void b(BgBean.RelevancePendantBean relevancePendantBean) {
        Iterator<PendantCustomEntity> it = d.g().iterator();
        while (it.hasNext()) {
            if (relevancePendantBean.getId() == it.next().getId().longValue()) {
                relevancePendantBean.setSel(true);
                return;
            }
        }
        relevancePendantBean.setSel(false);
    }

    public void c(boolean z) {
        this.b = z;
    }

    public void d(boolean z) {
        this.a = z;
    }

    public void e(String str) {
        this.c = str;
    }
}
