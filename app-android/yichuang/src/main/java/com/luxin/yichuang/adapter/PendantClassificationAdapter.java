package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantClassificationAdapter extends BaseRecyclerAdapter<MaterialHotListBean.MaterialTypesBean> {
    public int a;

    public PendantClassificationAdapter(@Nullable List<MaterialHotListBean.MaterialTypesBean> list) {
        super(R.layout.item_pendant_classification, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, MaterialHotListBean.MaterialTypesBean materialTypesBean) {
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        View view = baseViewHolder.getView(2131365774);
        textView.setText(materialTypesBean.getName());
        textView.setTextColor(c.p(2131099976));
        view.setVisibility(8);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            textView.setTextColor(c.p(2131099969));
            view.setVisibility(0);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }
}
