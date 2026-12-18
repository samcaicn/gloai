package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantClassificationAdapter2 extends BaseRecyclerAdapter<MaterialHotListBean.MaterialTypesBean> {
    public int a;

    public PendantClassificationAdapter2(@Nullable List<MaterialHotListBean.MaterialTypesBean> list) {
        super(R.layout.item_pendant_classification2, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, MaterialHotListBean.MaterialTypesBean materialTypesBean) {
        View view = baseViewHolder.getView(R.id.view_sel);
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_root_view);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        textView.setText(materialTypesBean.getName());
        textView.setTextColor(c.p(2131099976));
        relativeLayout.setBackgroundResource(0);
        view.setVisibility(8);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            relativeLayout.setBackgroundResource(2131099730);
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
