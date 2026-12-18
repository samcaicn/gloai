package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.LocusEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.g.k;
import glide.w_.a.b.b;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusAllAdapter extends BaseRecyclerAdapter<LocusEntity> {
    public LocusEntity a;
    public boolean b;
    public boolean c;

    public LocusAllAdapter(@Nullable List<LocusEntity> list) {
        super(R.layout.item_locus_all, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, LocusEntity locusEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sel_no_use_locus);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_locus_type);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_add_locus);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_use);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_ty);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_edit_change);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_locus_name);
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        imageView4.setVisibility(8);
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
        imageView5.setVisibility(0);
        textView2.setTextColor(c.p(2131099969));
        textView2.setText(locusEntity.getLocusAnimName());
        imageView5.setImageResource(2131232048);
        if (locusEntity.getId() == null) {
            if (TextUtils.equals(k.c().b(), locusEntity.getLocusAnimName())) {
                imageView3.setVisibility(0);
                if (!b.a) {
                    imageView5.setVisibility(0);
                }
            }
            if (TextUtils.equals(k.c().d(), locusEntity.getLocusAnimName())) {
                imageView.setVisibility(0);
                imageView5.setVisibility(8);
            }
        } else {
            imageView2.setVisibility(0);
            if (locusEntity.getIsCustom()) {
                imageView4.setVisibility(0);
                if (this.b) {
                    imageView4.setImageResource(R.drawable.icon_locus_ykq_use);
                } else {
                    imageView4.setImageResource(R.drawable.icon_locus_set);
                }
            }
            if (!b.a) {
                imageView5.setVisibility(0);
            }
        }
        if (this.c) {
            imageView4.setVisibility(8);
        }
        if (this.a == null) {
            if (TextUtils.equals(k.c().d(), locusEntity.getLocusAnimName())) {
                textView2.setTextColor(c.p(2131099838));
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        if (locusEntity.getId() == null || this.a.getId() == null || locusEntity.getLocusAnimCreateTime() != this.a.getLocusAnimCreateTime() || !locusEntity.getId().equals(this.a.getId())) {
            return;
        }
        textView2.setTextColor(c.p(2131099838));
        frameLayout.setVisibility(0);
    }

    public LocusEntity b() {
        return this.a;
    }

    public void c(LocusEntity locusEntity) {
        this.a = locusEntity;
        notifyDataSetChanged();
    }

    public void d(boolean z) {
        this.c = z;
    }

    public void e(boolean z) {
        this.b = z;
    }
}
