package com.luxin.yichuang.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantClassifyBitchManagerAdapter extends BaseQuickAdapter<PendantCustomEntity, BaseViewHolder> {
    public Context a;

    public PendantClassifyBitchManagerAdapter(Context context, List<PendantCustomEntity> list) {
        super(R.layout.item_pendant_classify_batch_manager, list);
        this.a = context;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantCustomEntity pendantCustomEntity) {
        baseViewHolder.setText(R.id.tv_order_counts, (baseViewHolder.getAdapterPosition() + 1) + "");
        baseViewHolder.setText(R.id.tv_pendent_name, pendantCustomEntity.getPendantName());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        String coverUrl = pendantCustomEntity.getCoverUrl();
        if (TextUtils.isEmpty(coverUrl)) {
            coverUrl = pendantCustomEntity.getPendantBgPath();
        }
        if (!pendantCustomEntity.isSvga()) {
            b.u(this.a).t(coverUrl).A0(imageView);
        } else if (TextUtils.isEmpty(pendantCustomEntity.getThumbnailUrl())) {
            imageView.setImageResource(R.drawable.icon_svga_cover);
        } else {
            b.u(this.a).t(pendantCustomEntity.getThumbnailUrl()).A0(imageView);
        }
        ImageView imageView2 = (ImageView) baseViewHolder.getView(2131362730);
        if (pendantCustomEntity.isSel()) {
            imageView2.setImageResource(R.drawable.ic_classify_selector);
        } else {
            imageView2.setImageResource(R.drawable.ic_classify_unselector);
        }
    }
}
