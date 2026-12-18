package com.luxin.yichuang.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import glide.g_.a.b;
import glide.r_.a.p.d0;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatDialogAllPendantAdapter extends BaseQuickAdapter<PendantCustomEntity, BaseViewHolder> {
    public Context a;
    public String b;
    public List<BgBean.RelevancePendantBean> c;
    public TemplateEntity d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a(FloatDialogAllPendantAdapter floatDialogAllPendantAdapter) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    public FloatDialogAllPendantAdapter(List<PendantCustomEntity> list, Context context) {
        super(R.layout.item_float_dialog_relevance_pendant, list);
        this.a = context;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantCustomEntity pendantCustomEntity) {
        List<BgBean.RelevancePendantBean> list;
        baseViewHolder.setText(R.id.tv_bottom_name, pendantCustomEntity.getPendantName());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_yet_add);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_tier);
        if (pendantCustomEntity.isSvga()) {
            if (!TextUtils.isEmpty(pendantCustomEntity.getThumbnailUrl())) {
                b.u(this.a).t(pendantCustomEntity.getThumbnailUrl()).A0(imageView);
            } else {
                imageView.setImageResource(R.drawable.icon_svga_cover);
            }
        } else {
            b.u(this.a).t(pendantCustomEntity.getThumbnailUrl()).A0(imageView);
        }
        if (pendantCustomEntity.isSel()) {
            baseViewHolder.getView(2131362730).setVisibility(0);
        } else {
            baseViewHolder.getView(2131362730).setVisibility(8);
        }
        textView.setVisibility(8);
        textView2.setVisibility(8);
        TemplateEntity templateEntity = this.d;
        if (templateEntity == null || !templateEntity.getIsYanBo() || (list = this.c) == null || list.size() <= 0) {
            return;
        }
        for (BgBean.RelevancePendantBean relevancePendantBean : this.c) {
            if (relevancePendantBean.getId() == pendantCustomEntity.getId().longValue()) {
                if (!TextUtils.equals(this.b, relevancePendantBean.getTier())) {
                    textView.setText("已关联到\n第" + d0.a(relevancePendantBean.getTier()));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new a(this));
                    return;
                }
                String tier = relevancePendantBean.getTier();
                if (TextUtils.equals(tier, "A")) {
                    textView2.setBackgroundResource(R.drawable.shape_sel_tier_a);
                } else if (TextUtils.equals(tier, "B")) {
                    textView2.setBackgroundResource(R.drawable.shape_sel_tier_b);
                } else if (TextUtils.equals(tier, "C")) {
                    textView2.setBackgroundResource(R.drawable.shape_sel_tier_c);
                } else if (TextUtils.equals(tier, "U")) {
                    textView2.setBackgroundResource(R.drawable.shape_sel_tier_a);
                } else if (TextUtils.equals(tier, "V")) {
                    textView2.setBackgroundResource(R.drawable.shape_sel_tier_b);
                } else if (TextUtils.equals(tier, "W")) {
                    textView2.setBackgroundResource(R.drawable.shape_sel_tier_c);
                }
                textView2.setText("关联在" + d0.a(tier));
                textView2.setVisibility(0);
                return;
            }
        }
    }

    public void b(TemplateEntity templateEntity) {
        this.d = templateEntity;
    }

    public void c(List<BgBean.RelevancePendantBean> list) {
        this.c = list;
    }

    public void d(String str) {
        this.b = str;
    }
}
