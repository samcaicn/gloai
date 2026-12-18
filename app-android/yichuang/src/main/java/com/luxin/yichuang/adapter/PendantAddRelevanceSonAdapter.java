package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.n.e;
import glide.r_.a.n.c;
import glide.r_.a.n.d;
import glide.r_.a.p.d0;
import glide.w_.a.m.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantAddRelevanceSonAdapter extends BaseRecyclerAdapter<PendantCustomEntity> {
    public String a;
    public boolean b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.f("只能选择" + d0.a(PendantAddRelevanceSonAdapter.this.a) + "关联的挂件，或者未关联过的挂件");
        }
    }

    public PendantAddRelevanceSonAdapter(@Nullable List<PendantCustomEntity> list) {
        super(R.layout.item_pendant_add_relevance_son, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantCustomEntity pendantCustomEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_cover);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_no_sel);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sel);
        View view = baseViewHolder.getView(R.id.view_sel);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tier);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_yet_add);
        imageView2.setVisibility(8);
        view.setVisibility(8);
        textView3.setVisibility(8);
        frameLayout.setVisibility(8);
        textView4.setVisibility(8);
        textView2.setText((baseViewHolder.getAdapterPosition() + 1) + "");
        textView.setText(pendantCustomEntity.getPendantName());
        e i = new e().Z(2131232369).i(2131232369);
        String coverUrl = pendantCustomEntity.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = pendantCustomEntity.getPendantBgPath();
        }
        glide.g_.a.b.u(getContext()).t(coverUrl).q0(i).A0(imageView);
        String tier = pendantCustomEntity.getTier();
        if (!this.b && !TextUtils.equals(this.a, tier)) {
            frameLayout.setVisibility(0);
            return;
        }
        if (this.b) {
            c(pendantCustomEntity, textView4);
        }
        d(pendantCustomEntity);
        if (pendantCustomEntity.isSel()) {
            imageView2.setVisibility(0);
            view.setVisibility(0);
            String tier2 = pendantCustomEntity.getTier();
            if (TextUtils.equals(tier2, "A")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_a);
            } else if (TextUtils.equals(tier2, "B")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_b);
            } else if (TextUtils.equals(tier2, "C")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_c);
            } else if (TextUtils.equals(tier2, "U")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_a);
            } else if (TextUtils.equals(tier2, "V")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_b);
            } else if (TextUtils.equals(tier2, "W")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_c);
            }
            textView3.setText("在" + d0.a(tier2));
            textView3.setVisibility(0);
        }
    }

    public final void c(PendantCustomEntity pendantCustomEntity, TextView textView) {
        for (BgBean.RelevancePendantBean relevancePendantBean : c.i) {
            if (pendantCustomEntity.getId().longValue() == relevancePendantBean.getId()) {
                pendantCustomEntity.setRelevance(true);
                pendantCustomEntity.setTier(relevancePendantBean.getTier());
                if (!TextUtils.equals(this.a, relevancePendantBean.getTier())) {
                    textView.setText("已关联到\n第" + d0.a(relevancePendantBean.getTier()));
                    textView.setVisibility(0);
                    textView.setOnClickListener(new a());
                    return;
                }
            }
        }
    }

    public final void d(PendantCustomEntity pendantCustomEntity) {
        for (PendantCustomEntity pendantCustomEntity2 : d.g()) {
            if (pendantCustomEntity.equals(pendantCustomEntity2)) {
                pendantCustomEntity.setSel(true);
                pendantCustomEntity.setTier(pendantCustomEntity2.getTier());
                return;
            }
        }
        pendantCustomEntity.setSel(false);
    }

    public void e(String str) {
        this.a = str;
    }
}
