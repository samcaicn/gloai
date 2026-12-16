package com.luxin.yichuang.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TzClassAdapter extends BaseRecyclerAdapter<PendantClassifyEntity> {
    public int a;

    public TzClassAdapter(@Nullable List<PendantClassifyEntity> list) {
        super(R.layout.item_tz_class, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantClassifyEntity pendantClassifyEntity) {
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        baseViewHolder.getView(2131365774);
        textView.setText(pendantClassifyEntity.getPendantClassifyName());
        textView.setBackgroundResource(R.drawable.shape_tz_class_title_sel_un);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            textView.setBackgroundResource(R.drawable.shape_tz_class_title_sel);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }
}
