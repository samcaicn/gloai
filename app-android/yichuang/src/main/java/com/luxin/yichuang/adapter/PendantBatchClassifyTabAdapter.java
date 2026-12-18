package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantBatchClassifyTabAdapter extends BaseQuickAdapter<PendantClassifyEntity, BaseViewHolder> {
    public boolean a;

    public PendantBatchClassifyTabAdapter(List<PendantClassifyEntity> list) {
        super(R.layout.item_pendant_classify_batch_tab, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantClassifyEntity pendantClassifyEntity) {
        View view = baseViewHolder.getView(R.id.view_sel);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_root_view);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        textView.setText(pendantClassifyEntity.getPendantClassifyName());
        if (this.a) {
            relativeLayout.setBackgroundColor(c.p(2131099969));
        } else {
            relativeLayout.setBackgroundColor(Color.parseColor("#373056"));
        }
        textView.setTextColor(Color.parseColor("#676A76"));
        view.setVisibility(8);
        if (pendantClassifyEntity.isSel()) {
            relativeLayout.setBackgroundColor(Color.parseColor("#33349EFD"));
            view.setVisibility(0);
            textView.setTextColor(Color.parseColor("#349EFD"));
        }
    }

    public void b(boolean z) {
        this.a = z;
    }
}
