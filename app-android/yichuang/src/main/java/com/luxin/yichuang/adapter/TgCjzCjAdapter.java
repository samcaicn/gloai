package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgCjzCjAdapter extends BaseRecyclerAdapter<MaterialHotListBean.HotListBean> {
    public TgCjzCjAdapter(@Nullable List<MaterialHotListBean.HotListBean> list) {
        super(R.layout.item_tg_cjz_cj, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, MaterialHotListBean.HotListBean hotListBean) {
        b.u(getContext()).t(hotListBean.getPicUrl()).Z(2131232369).i(2131232369).A0((ImageView) baseViewHolder.getView(R.id.iv_cjz_cj));
    }
}
