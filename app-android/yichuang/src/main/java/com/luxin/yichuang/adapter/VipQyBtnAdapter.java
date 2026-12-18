package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.VipTopQy;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipQyBtnAdapter extends BaseRecyclerAdapter<VipTopQy> {
    public int a;

    public VipQyBtnAdapter(@Nullable List<VipTopQy> list) {
        super(R.layout.item_vip_qy_btn, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, VipTopQy vipTopQy) {
        View view = baseViewHolder.getView(R.id.view_sel_un);
        View view2 = baseViewHolder.getView(R.id.view_sel);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_qy_icon);
        if (!TextUtils.isEmpty(vipTopQy.getIconUrl())) {
            b.u(getContext()).t(vipTopQy.getIconUrl()).A0(imageView);
        }
        view.setVisibility(0);
        view2.setVisibility(8);
        if (baseViewHolder.getAdapterPosition() == this.a) {
            view.setVisibility(8);
            view2.setVisibility(0);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }
}
