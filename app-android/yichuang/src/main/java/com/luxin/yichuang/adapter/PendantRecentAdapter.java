package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.n.e;
import glide.r_.a.n.d;
import glide.r_.a.p.d0;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantRecentAdapter extends BaseRecyclerAdapter<PendantCustomEntity> {
    public PendantRecentAdapter(@Nullable List<PendantCustomEntity> list) {
        super(R.layout.item_pendant_recent, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantCustomEntity pendantCustomEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_cover);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sel);
        View view = baseViewHolder.getView(R.id.view_sel);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tier);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_edit_delete);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(2131362847);
        imageView2.setVisibility(8);
        view.setVisibility(8);
        textView3.setVisibility(8);
        textView2.setVisibility(8);
        textView4.setVisibility(0);
        imageView3.setVisibility(0);
        textView2.setText((baseViewHolder.getAdapterPosition() + 1) + "");
        b(pendantCustomEntity);
        if (pendantCustomEntity.isSel()) {
            imageView2.setVisibility(0);
            view.setVisibility(0);
            textView4.setVisibility(8);
            String tier = pendantCustomEntity.getTier();
            if (TextUtils.equals(tier, "A")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_a);
            } else if (TextUtils.equals(tier, "B")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_b);
            } else if (TextUtils.equals(tier, "C")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_c);
            } else if (TextUtils.equals(tier, "U")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_a);
            } else if (TextUtils.equals(tier, "V")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_b);
            } else if (TextUtils.equals(tier, "W")) {
                textView3.setBackgroundResource(R.drawable.shape_sel_tier_c);
            }
            textView3.setText(d0.a(tier));
            textView3.setVisibility(0);
        }
        textView.setText(pendantCustomEntity.getPendantName());
        e i = new e().Z(2131232369).i(2131232369);
        String coverUrl = pendantCustomEntity.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = pendantCustomEntity.getPendantBgPath();
        }
        b.u(getContext()).t(coverUrl).q0(i).A0(imageView);
        if (pendantCustomEntity.getIsFullScreen()) {
            imageView3.setImageResource(R.drawable.icon_pendant_full_screen);
        } else if (pendantCustomEntity.getIsPickGreen()) {
            imageView3.setImageResource(R.drawable.icon_pendant_pick_green);
        } else {
            imageView3.setVisibility(8);
        }
    }

    public final void b(PendantCustomEntity pendantCustomEntity) {
        for (PendantCustomEntity pendantCustomEntity2 : d.g()) {
            if (pendantCustomEntity.equals(pendantCustomEntity2)) {
                pendantCustomEntity.setSel(true);
                pendantCustomEntity.setTier(pendantCustomEntity2.getTier());
                return;
            }
        }
        pendantCustomEntity.setSel(false);
    }
}
