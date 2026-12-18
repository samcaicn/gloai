package com.luxin.yichuang.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import glide.r_.a.n.d;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantClassifyAdapter extends BaseQuickAdapter<PendantClassifyEntity, BaseViewHolder> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<Long>> {
        public a(PendantClassifyAdapter pendantClassifyAdapter) {
        }
    }

    public PendantClassifyAdapter(List<PendantClassifyEntity> list) {
        super(R.layout.item_pendant_classify, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantClassifyEntity pendantClassifyEntity) {
        baseViewHolder.setText(2131365057, pendantClassifyEntity.getPendantClassifyName());
        List list = (List) glide.c().fromJson(pendantClassifyEntity.getPendantClassifyListIdsJson(), new a(this).getType());
        if (list == null) {
            list = new ArrayList();
        }
        if (list.size() == 0) {
            if (d.e) {
                baseViewHolder.setText(R.id.tv_pendent_counts, "0个图层贴纸");
            } else {
                baseViewHolder.setText(R.id.tv_pendent_counts, "0个图层挂件");
            }
        } else if (d.e) {
            baseViewHolder.setText(R.id.tv_pendent_counts, list.size() + "个图层贴纸");
        } else {
            baseViewHolder.setText(R.id.tv_pendent_counts, list.size() + "个图层挂件");
        }
        if (baseViewHolder.getAdapterPosition() == getData().size() - 1) {
            baseViewHolder.getView(R.id.v_line).setVisibility(8);
        } else {
            baseViewHolder.getView(R.id.v_line).setVisibility(0);
        }
        baseViewHolder.getView(R.id.iv_arrow).setVisibility(0);
    }
}
