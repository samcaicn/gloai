package com.luxin.yichuang.adapter;

import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PromotionalMaterialsBean;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.view.NiceImageView;
import f.g.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PromotionalMaterialsSonAdapter extends BaseRecyclerAdapter<PromotionalMaterialsBean.ListMain.ListSon> {
    public PromotionalMaterialsSonAdapter(@Nullable List<PromotionalMaterialsBean.ListMain.ListSon> list) {
        super(R.layout.item_promotional_materials_son, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PromotionalMaterialsBean.ListMain.ListSon listSon) {
        b.u(getContext()).t(listSon.getUrl()).A0((NiceImageView) baseViewHolder.findView(2131362642));
    }
}
