package com.luxin.yichuang.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantClassifyManagerAdapter extends BaseQuickAdapter<PendantClassifyEntity, BaseViewHolder> {
    public PendantClassifyManagerAdapter(List<PendantClassifyEntity> list) {
        super(R.layout.item_pendant_classify_manager, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantClassifyEntity pendantClassifyEntity) {
        baseViewHolder.setText(2131365057, pendantClassifyEntity.getPendantClassifyName());
        if (baseViewHolder.getAdapterPosition() == getData().size() - 1) {
            baseViewHolder.getView(R.id.v_line).setVisibility(8);
        } else {
            baseViewHolder.getView(R.id.v_line).setVisibility(0);
        }
    }
}
